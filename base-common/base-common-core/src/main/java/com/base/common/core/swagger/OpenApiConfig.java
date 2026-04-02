package com.base.common.core.swagger;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;


/**
 * OpenAPI 配置类（Knife4j）
 */
@AutoConfiguration
@ConditionalOnProperty(name = "knife4j.enable", havingValue = "true")
public class OpenApiConfig {

    /**
     * 安全认证方案名称
     */
    private static final String SECURITY_SCHEME_NAME = "BearerAuth";


    /**
     * 自定义 OpenAPI Bean
     *
     * @param appName 应用名称
     * @return OpenAPI 实例
     */
    @Bean
    public OpenAPI customOpenAPI(@Value("${spring.application.name:enterprise-app}") String appName) {
        return new OpenAPI()
                // 设置文档标题和版本号
                .info(new Info()
                .title(appName + " 核心业务系统 API 文档")
                .version("v1.0.0")
                .description("提供 RESTful 接口规范文档")
                .contact(new Contact()
                        .name("cjq")
                        .email("cqq481843@gmail.com")));
    }

}
