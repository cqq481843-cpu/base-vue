package com.base.admin;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

// 社交应用主启动类
@SpringBootApplication(scanBasePackages = "com.base")
// 启用 Spring 缓存支持
@EnableCaching
@MapperScan(basePackages = "com.base.modules.system.mapper")
@Slf4j
public class BaseApplication {
    public static void main(String[] args) {
        SpringApplication.run(BaseApplication.class,args);
    }
}
