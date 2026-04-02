package com.base.common.web.config.async;

import com.alibaba.ttl.threadpool.TtlExecutors;
import com.base.common.core.constants.ThreadConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 企业级统一线程池配置
 */
@Slf4j
@EnableAsync
@AutoConfiguration
public class ThreadPoolConfig {

    /**
     * 创建并配置一个通用的线程池执行器（Executor），用于处理异步任务。
     *
     * 该方法通过ThreadPoolTaskExecutor构建线程池，并设置核心参数如核心线程数、最大线程数、队列容量等，
     * 同时配置了线程装饰器、拒绝策略以及关闭行为。最终将线程池注册为Spring Bean，名称为"universalExecutor"。
     *
     * @return 配置完成的ThreadPoolTaskExecutor实例，作为Spring管理的Bean返回。
     */
    @Bean("universalExecutor")
    public Executor taskExecutor() {
        // 初始化线程池执行器
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();

        // 设置核心线程数：线程池中保持的最小线程数量
        executor.setCorePoolSize(ThreadConstants.UNIVERSAL_CORE_POOL_SIZE);

        // 设置最大线程数：线程池中允许的最大线程数量
        executor.setMaxPoolSize(ThreadConstants.UNIVERSAL_MAX_POOL_SIZE);

        // 设置队列容量：用于缓存等待执行的任务的队列大小
        executor.setQueueCapacity(ThreadConstants.UNIVERSAL_QUEUE_CAPACITY);

        // 设置线程空闲时间：当线程数超过核心线程数时，多余空闲线程的存活时间（秒）
        executor.setKeepAliveSeconds(ThreadConstants.UNIVERSAL_KEEP_ALIVE_SECONDS);

        // 设置线程名称前缀：便于识别线程池中的线程
        executor.setThreadNamePrefix(ThreadConstants.UNIVERSAL_THREAD_NAME_PREFIX);
        // 设置拒绝策略：当线程池和队列都满时，采用调用者运行策略处理新任务
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());

        // 设置关闭行为：在关闭线程池时等待所有任务完成
        executor.setWaitForTasksToCompleteOnShutdown(true);

        // 设置等待终止时间：最多等待60秒以确保任务完成
        executor.setAwaitTerminationSeconds(60);

        // 初始化线程池
        executor.initialize();

        // 记录日志：输出线程池的核心配置信息
        log.info(">>> 通用异步线程池初始化完毕，核心线程数：{}，最大线程数：{}",
                 ThreadConstants.UNIVERSAL_CORE_POOL_SIZE, ThreadConstants.UNIVERSAL_MAX_POOL_SIZE);

        // 返回配置好的线程池执行器
        return TtlExecutors.getTtlExecutor(executor);
    }

}