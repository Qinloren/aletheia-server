package com.zeeyeh.aletheia.common.web.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;


/**
 * 统一响应包装自动配置器
 */
@AutoConfiguration
@ConditionalOnClass(ResponseBodyAdvice.class)
@EnableConfigurationProperties(WrapResponseProperties.class)
public class WrapResponseAutoConfiguration implements WebMvcConfigurer {

}
