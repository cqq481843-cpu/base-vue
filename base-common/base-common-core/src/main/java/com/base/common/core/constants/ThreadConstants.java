package com.base.common.core.constants;

public class ThreadConstants {

     //-----------------通用线程池配置-----------------------//

    /**
     * 核心线程数：基于当前可用处理器数量加1，确保至少有一个核心线程处理任务。
     */
    public static final int UNIVERSAL_CORE_POOL_SIZE = Runtime.getRuntime().availableProcessors() + 1;
    
    /**
     * 最大线程数：为核心线程数的两倍，用于在高负载情况下扩展线程池容量。
     */
    public static final int UNIVERSAL_MAX_POOL_SIZE = UNIVERSAL_CORE_POOL_SIZE * 2;
    
    /**
     * 队列容量：设置为1000，用于缓存等待执行的任务，防止任务丢失。
     */
    public static final int UNIVERSAL_QUEUE_CAPACITY = 1000;
    
    /**
     * 线程存活时间：单位为秒，设置为60秒，表示空闲线程在终止前的最长存活时间。
     */
    public static final int UNIVERSAL_KEEP_ALIVE_SECONDS = 60;
    
    /**
     * 线程名称前缀：用于标识线程池中的线程，便于调试和监控。
     */
    public static final String UNIVERSAL_THREAD_NAME_PREFIX = "universalExecutor-";

    // --------------------------------------------------- //
    
    
}
