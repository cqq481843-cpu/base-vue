package com.base.common.datasource.handler;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;

import com.base.common.core.utils.StringUtils;
import com.base.common.security.utils.ContextUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;


/**
 * MyBatis Plus 自动填充处理器
 * 用于在插入和更新操作时自动填充创建时间、更新时间及操作人信息
 */
@Slf4j
@Component
public class MyMetaObjectHandler implements MetaObjectHandler {

    /**
     * 默认系统操作人标识
     */
    private static final String SYSTEM_OPERATOR = "admin";

    /**
     * 插入数据时自动填充创建时间和更新人信息
     *
     * @param metaObject MyBatis Plus 提供的元对象，用于反射操作
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        if (metaObject == null) {
            log.warn("元对象 为空，跳过插入填充。");
            return;
        }

        LocalDateTime now = LocalDateTime.now();

        // 填充时间字段（createTime, updateTime）
        fillTimeFields(metaObject, now, true);

        // 填充操作人字段（createBy, updateBy）
        fillOperatorFields(metaObject, true);
    }

    /**
     * 更新数据时自动填充更新时间及更新人信息
     *
     * @param metaObject MyBatis Plus 提供的元对象，用于反射操作
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        if (metaObject == null) {
            log.warn("元对象 为空，跳过更新填充。");
            return;
        }

        LocalDateTime now = LocalDateTime.now();

        // 填充时间字段（仅 updateTime）
        fillTimeFields(metaObject, now, false);

        // 填充操作人字段（仅 updateBy）
        fillOperatorFields(metaObject, false);
    }

    /**
     * 填充时间相关字段（createTime / updateTime）
     *
     * @param metaObject 元对象
     * @param now        当前时间
     * @param isInsert   是否为插入操作
     */
    private void fillTimeFields(MetaObject metaObject, LocalDateTime now, boolean isInsert) {
        try {
            if (isInsert) {
                this.strictInsertFill(metaObject, "createTime", LocalDateTime.class, now);
            }
            this.strictUpdateFill(metaObject, "updateTime", LocalDateTime.class, now);
        } catch (Exception e) {
            log.error("填充时间字段失败：{}", e.getMessage(), e);
        }
    }

    /**
     * 填充操作人相关字段（createBy / updateBy）
     *
     * @param metaObject 元对象
     * @param isInsert   是否为插入操作
     */
    private void fillOperatorFields(MetaObject metaObject, boolean isInsert) {
        try {
            String username = getSafeUserName();

            if (StringUtils.isNotBlank(username)) {
                if (isInsert) {
                    this.strictInsertFill(metaObject, "createBy", String.class, username);
                }
                this.strictUpdateFill(metaObject, "updateBy", String.class, username);
            }
        } catch (Exception e) {
            log.error("无法填写更新操作员字段：{}", e.getMessage(), e);
        }
    }

    /**
     * 安全获取当前登录用户名，若获取失败则返回默认系统用户
     *
     * @return 当前用户名或默认系统用户标识
     */
    private String getSafeUserName() {
        try {
            String userName = ContextUtils.getUserName();
            return StringUtils.isNotBlank(userName) ? userName : SYSTEM_OPERATOR;
        } catch (Exception e) {
            log.trace("非 Web 上下文环境执行 DB 操作，操作人降级为 [{}], 异常原因：{}", SYSTEM_OPERATOR, e.getMessage());
            return SYSTEM_OPERATOR;
        }
    }
}