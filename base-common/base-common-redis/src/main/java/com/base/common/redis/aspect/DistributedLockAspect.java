package com.base.common.redis.aspect;


import com.base.common.core.exception.ServiceException;
import com.base.common.core.exception.code.DefaultResultCode;
import com.base.common.core.utils.SpelUtils;
import com.base.common.redis.annotation.DistributedLock;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.redisson.client.RedisException;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;
/**
 * 分布式锁切面类，用于在方法执行前后自动加锁和解锁
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "spring.data.redis", name = "host")
public class DistributedLockAspect {

    private final RedissonClient redissonClient;

    /**
     * 环绕通知，处理带有 @DistributedLock 注解的方法
     *
     * @param joinPoint 切入点
     * @param distributedLock 分布式锁注解
     * @return 方法执行结果
     * @throws Throwable 异常
     */
    @Around("@annotation(distributedLock)")
    public Object around(ProceedingJoinPoint joinPoint, DistributedLock distributedLock) throws Throwable {

        // 获取方法签名和目标对象
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Object target = joinPoint.getTarget();

        // 如果方法来自接口，则尝试获取实现类的真实方法
        if (method.getDeclaringClass().isInterface()) {
            try {
                method = target.getClass().getDeclaredMethod(method.getName(), method.getParameterTypes());
            } catch (SecurityException | NoSuchMethodException e) {
                log.warn("无法获取目标类真实方法，降级使用接口方法: {}", method.getName());
            }
        }

        // 根据 SpEL 表达式生成动态锁键
        String dynamicKey = SpelUtils.generateKeyBySpEL(distributedLock.key(), method, joinPoint.getArgs(), target);

        // 检查锁键是否有效，避免全局锁风险
        if (StringUtils.hasText(distributedLock.key()) && !StringUtils.hasText(dynamicKey)) {
            log.error("分布式锁 Key 解析为空，存在全局锁风险！拦截执行。表达式: {}", distributedLock.key());
            throw new ServiceException(DefaultResultCode.ERROR);
        }

        // 构造最终的锁键
        String finalLockKey = distributedLock.prefix() + dynamicKey;
        RLock lock = redissonClient.getLock(finalLockKey);
        boolean isLocked = false;

        try {
            log.debug("尝试获取分布式锁, key: {}", finalLockKey);

            // 尝试获取锁
            try {
                isLocked = lock.tryLock(
                        distributedLock.waitTime(),
                        distributedLock.leaseTime(),
                        distributedLock.timeUnit()
                );
            } catch (RedisException redisException) {
                log.error("Redis 集群异常，获取分布式锁失败, key: {}", finalLockKey, redisException);
                throw new ServiceException(distributedLock.errorMsg());
            }

            // 如果未获取到锁，则抛出异常
            if (!isLocked) {
                log.warn("获取分布式锁失败（未抢到锁）, key: {}, 拦截并快速失败", finalLockKey);
                throw new ServiceException(distributedLock.errorMsg());
            }

            // 执行目标方法
            return joinPoint.proceed();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("获取分布式锁时线程被中断, key: {}", finalLockKey, e);
            throw new ServiceException(distributedLock.errorMsg());
        } finally {
            // 释放锁
            if (isLocked) {
                try {
                    if (lock.isHeldByCurrentThread()) {
                        lock.unlock();
                        log.debug("成功释放分布式锁, key: {}", finalLockKey);
                    }
                } catch (Exception e) {
                    log.error("释放分布式锁发生异常，可能因网络抖动或锁已自动过期。key: {}", finalLockKey, e);
                }
            }
        }
    }
}