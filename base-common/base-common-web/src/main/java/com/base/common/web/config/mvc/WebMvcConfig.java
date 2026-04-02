package com.base.common.web.config.mvc;

import com.base.common.core.constants.PatternConstants;
import com.base.common.web.config.context.TtlContextInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.convert.converter.Converter;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 全局 Web 配置
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册 TTL 桥接器，拦截所有进入应用的请求
        // 赋予最高优先级，确保它在任何鉴权、日志、业务拦截器之前执行
        registry.addInterceptor(new TtlContextInterceptor())
                .addPathPatterns("/**")
                .order(Ordered.HIGHEST_PRECEDENCE);
    }

    /**
     * 解决 GET 请求参数 (@RequestParam) 中 String 转 LocalDateTime 的问题
     */
    @Bean
    public Converter<String, LocalDateTime> localDateTimeConverter() {
        return new Converter<String, LocalDateTime>() {
            @Override
            public LocalDateTime convert(String source) {
                if (source.trim().isEmpty()) {
                    return null;
                }
                return LocalDateTime.parse(source, DateTimeFormatter.ofPattern(PatternConstants.DATE_TIME_PATTERN));
            }
        };
    }

    @Bean
    public Converter<String, LocalDate> localDateConverter() {
        return new Converter<String, LocalDate>() {
            @Override
            public LocalDate convert(String source) {
                if (source.trim().isEmpty()) {
                    return null;
                }
                return LocalDate.parse(source, DateTimeFormatter.ofPattern(PatternConstants.DATE_PATTERN));
            }
        };
    }
}
