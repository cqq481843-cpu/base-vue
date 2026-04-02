package com.base.common.redis.annotation;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

import java.lang.annotation.*;
import java.util.concurrent.TimeUnit;

/**
 * 分布式锁注解，用于方法级别的分布式锁控制
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@SuppressWarnings("ALL")
@ConditionalOnProperty(prefix = "spring.data.redis", name = "host")
public @interface DistributedLock {

    /**
     * 锁的前缀，默认为"lock:app:"
     * @return 锁前缀字符串
     */
    String prefix() default "lock:app:";

    /**
     * 锁的键值，默认为空字符串
     * @return 锁键值字符串
     */
    String key() default "";

    /**
     * 获取锁的最大等待时间，默认为3秒
     * @return 等待时间
     */
    long waitTime() default 3;

    /**
     * 锁的持有时间，默认为-1（表示使用默认超时时间）
     * @return 持有时间
     */
    long leaseTime() default -1;

    /**
     * 时间单位，默认为秒
     * @return 时间单位枚举
     */
    TimeUnit timeUnit() default TimeUnit.SECONDS;
    
    /**
     * 获取锁失败时的错误提示信息，默认为"系统繁忙，请稍后再试"
     * @return 错误提示信息
     */
    String errorMsg() default "系统繁忙，请稍后再试";
}