package com.base.common.redis.config;


import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.client.codec.StringCodec;
import org.redisson.config.Config;
import org.redisson.config.SingleServerConfig;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.data.redis.RedisProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

import java.time.Duration;
@Configuration
@ConditionalOnProperty(prefix = "spring.data.redis", name = "host")
public class RedissonClientConfig {

    /**
     * 创建并配置 Redisson 客户端实例
     *
     * @param redisProperties Spring Boot 自动配置的 Redis 属性
     * @return 配置好的 RedissonClient 实例
     */
    @Bean
    public RedissonClient redissonClient(RedisProperties redisProperties) {
        // 创建 Redisson 配置对象
        Config config = new Config();

        // 根据是否启用 SSL 来确定连接协议前缀
        String prefix = (redisProperties.getSsl() != null && redisProperties.getSsl().isEnabled()) ? "rediss://" : "redis://";
        // 构建完整的 Redis 服务器地址
        String address = prefix + redisProperties.getHost() + ":" + redisProperties.getPort();

        // 配置单节点 Redis 服务器
        SingleServerConfig serverConfig = config.useSingleServer()
                .setAddress(address)
                .setDatabase(redisProperties.getDatabase());

        // 如果设置了密码，则配置认证信息
        if (StringUtils.hasText(redisProperties.getPassword())) {
            serverConfig.setPassword(redisProperties.getPassword());
        }

        // 设置连接超时时间
        Duration timeout = redisProperties.getTimeout();
        if (timeout != null) {
            serverConfig.setTimeout((int) timeout.toMillis());
        }

        // 配置连接池和网络相关参数
        serverConfig
                .setConnectionMinimumIdleSize(10)           // 最小空闲连接数
                .setConnectionPoolSize(64)                  // 连接池大小
                .setSubscriptionConnectionMinimumIdleSize(5) // 订阅最小空闲连接数
                .setSubscriptionConnectionPoolSize(50)      // 订阅连接池大小
                .setRetryAttempts(3)                        // 重试次数
                .setRetryInterval(1500)                     // 重试间隔（毫秒）
                .setPingConnectionInterval(30000)          // 心跳检测间隔（毫秒）
                .setKeepAlive(true);                        // 启用 TCP keepalive

        // 设置 Netty 线程数和编解码器
        config.setNettyThreads(16);
        // 纯字符串编解码器
        config.setCodec(StringCodec.INSTANCE);
        // 创建并返回 Redisson 客户端实例
        return Redisson.create(config);
    }
}