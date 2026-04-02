package com.base.common.security.auth;

import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpUtil;
import com.base.common.core.constants.CacheConstants;
import com.base.common.core.constants.CommonConstants;
import com.base.common.core.utils.StringUtils;
import com.base.common.redis.annotation.DistributedLock;
import com.base.common.security.provider.IAuthDataProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/**
 * Sa-Token 权限接口企业级实现类 (灵活缓存架构版)
 * <p>
 * 核心特性：
 * 1. 动态自适应架构：自动侦测 Spring 容器中是否存在 Redis 环境。
 * - 若存在：走 高性能缓存 + 双重检查锁（DCL）+ 分布式锁 防击穿机制。
 * - 若缺失：平滑降级为直连数据库查询模式。
 * 2. 高可用防雪崩：对 Redis 异常进行捕捉，缓存异常时不阻断认证流程，自动回退到 DB。
 * 3. AOP 规范修正：确保 @DistributedLock 标注在 public 方法上以生效 Spring 切面。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class StpInterfaceImpl implements StpInterface, InitializingBean {

    /**
     * Redis 操作模板（使用 ObjectProvider 实现可选注入，避免未配置 Redis 时应用启动报错）
     */
    private final ObjectProvider<StringRedisTemplate> redisTemplateProvider;

    /**
     * 认证数据提供者（由业务系统模块实现，提供底层的 DB 查询逻辑）
     */
    private final ObjectProvider<IAuthDataProvider> authDataProviders;

    /**
     * 获取用户的权限标识列表
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        long id = Long.parseLong(loginId.toString());
        String cacheKeyPrefix = CacheConstants.PERMISSION_CACHE_KEY;

        // 1. 尝试缓存路径（如果启用了 Redis）
        if (isRedisEnabled()) {
            List<String> data = tryGetFromCache(id, cacheKeyPrefix);
            if (!data.isEmpty()) {
                log.debug("权限列表 [缓存命中]: userId={}", id);
                return data;
            }
            log.info("权限列表 [缓存未命中] 准备重建: userId={}", id);
            // 缓存未命中，触发带分布式锁的重建逻辑
            return reBuildCacheWithLock(id, cacheKeyPrefix + id, true);
        }

        // 2. 降级路径：Redis 未启用，直接穿透查库
        log.debug("Redis 未启用，[直连DB] 获取权限: userId={}", id);
        return fetchFromDatabase(id, true);
    }

    /**
     * 获取用户的角色列表
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        long id = Long.parseLong(loginId.toString());
        String cacheKeyPrefix = CacheConstants.ROLE_CACHE_KEY;

        // 1. 尝试缓存路径
        if (isRedisEnabled()) {
            List<String> data = tryGetFromCache(id, cacheKeyPrefix);
            if (!data.isEmpty()) {
                log.debug("角色列表 [缓存命中]: userId={}", id);
                return data;
            }
            log.info("角色列表 [缓存未命中] 准备重建: userId={}", id);
            return reBuildCacheWithLock(id, cacheKeyPrefix + id, false);
        }

        // 2. 降级路径
        log.debug("Redis 未启用，[直连DB] 获取角色: userId={}", id);
        return fetchFromDatabase(id, false);
    }

    /**
     * 尝试从 Redis 缓存中获取数据（自带异常隔离机制）
     *
     * @param loginId   用户 ID
     * @param keyPrefix 缓存键前缀
     * @return 缓存数据集合，若为空或发生异常则返回空集合
     */
    private List<String> tryGetFromCache(Long loginId, String keyPrefix) {
        if (loginId == null || StringUtils.isBlank(keyPrefix)) {
            return Collections.emptyList();
        }

        try {
            StringRedisTemplate redisTemplate = redisTemplateProvider.getIfAvailable();
            if (redisTemplate != null) {
                String cacheValue = redisTemplate.opsForValue().get(keyPrefix + loginId);
                if (StringUtils.isNotBlank(cacheValue)) {
                    return StringUtils.split(cacheValue, CommonConstants.COMMA);
                }
            }
        } catch (Exception e) {
            // 缓存异常不阻断主流程，打印错误后返回空，交由后续的数据库兜底
            log.error("读取 Redis 权限缓存异常, userId={}, keyPrefix={}: {}", loginId, keyPrefix, e.getMessage());
        }
        return Collections.emptyList();
    }

    /**
     * 重建缓存数据（严格的双重检查锁定 + 分布式锁保护）
     * <p>
     * 注意：必须为 public 方法，否则基于 Spring AOP 的 @DistributedLock 切面无法拦截生效。
     *
     * @param loginId      用户 ID
     * @param fullCacheKey 完整的 Redis Key
     * @param isPermission true 表示重建权限，false 表示重建角色
     * @return 最新数据列表
     */
    @DistributedLock(
            prefix = CacheConstants.REBUILD_PERMISSION_KEY,
            key = "#loginId",
            waitTime = 0 // 获取锁失败不等待（取决于切面具体实现，通常意味着立即执行或抛异常快速失败）
    )
    public List<String> reBuildCacheWithLock(Long loginId, String fullCacheKey, boolean isPermission) {
        StringRedisTemplate redisTemplate = redisTemplateProvider.getIfAvailable();

        // 1. 双重检查锁定（DCL）：拿到锁后再次确认是否已被其他线程刚刚重建完毕
        if (redisTemplate != null) {
            try {
                String cacheValue = redisTemplate.opsForValue().get(fullCacheKey);
                if (StringUtils.isNotBlank(cacheValue)) {
                    log.info("触发双重检查 (DCL) 拦截，缓存已由其他线程就绪: loginId={}", loginId);
                    return StringUtils.split(cacheValue, CommonConstants.COMMA);
                }
            } catch (Exception e) {
                log.warn("双重检查时 Redis 访问异常，继续执行穿透查库: {}", e.getMessage());
            }
        }

        log.info("正在执行数据库查询并重建缓存：loginId={}, 操作类型={}", loginId, isPermission ? "权限" : "角色");

        // 2. 从数据库获取最新数据
        List<String> latestData = fetchFromDatabase(loginId, isPermission);

        // 3. 写入缓存
        if (!latestData.isEmpty() && redisTemplate != null) {
            String csvData = String.join(CommonConstants.COMMA, latestData);

            // 计算过期时间：与 Sa-Token 会话保持同步，若无则默认 30 天
            long timeout = StpUtil.getTokenTimeout();
            timeout = timeout > 0 ? timeout : TimeUnit.DAYS.toSeconds(30);

            try {
                redisTemplate.opsForValue().set(fullCacheKey, csvData, timeout, TimeUnit.SECONDS);
                log.debug("成功写入 Redis 缓存: key={}, ttl={}s", fullCacheKey, timeout);
            } catch (Exception e) {
                log.error("设置 Redis 缓存失败, 但不影响鉴权返回: key={}, error={}", fullCacheKey, e.getMessage());
            }
        }

        return latestData;
    }

    /**
     * 底层数据库拉取逻辑
     *
     * @param loginId      用户 ID
     * @param isPermission true 查权限，false 查角色
     * @return 业务层返回的权限/角色列表
     */
    private List<String> fetchFromDatabase(Long loginId, boolean isPermission) {
        IAuthDataProvider provider = authDataProviders.getIfAvailable();
        if (provider == null) {
            log.error("【严重故障】系统未找到 IAuthDataProvider 的实现类，无法进行鉴权！userId={}", loginId);
            return Collections.emptyList();
        }

        Set<String> dataSet = isPermission ? provider.getPermissionList(loginId) : provider.getRoleList(loginId);
        return dataSet != null && !dataSet.isEmpty() ? new ArrayList<>(dataSet) : Collections.emptyList();
    }

    /**
     * 辅助方法：判断当前容器是否成功启用了 Redis
     */
    private boolean isRedisEnabled() {
        return redisTemplateProvider.getIfAvailable() != null;
    }

    /**
     * Spring Bean 初始化完成后的生命周期回调
     */
    @Override
    public void afterPropertiesSet() {
        String mode = isRedisEnabled() ? "Redis 缓存模式 (启用高并发防击穿)" : "数据库直连模式 (降级状态)";
        log.info("✅ Sa-Token 权限/角色桥接组件注册成功。当前运行策略: [{}]", mode);
    }
}