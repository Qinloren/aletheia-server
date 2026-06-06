package com.zeeyeh.aletheia.common.web.config;

import com.zeeyeh.aletheia.common.web.interceptors.RequestInfoInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@RefreshScope
public class InterceptorConfiguration implements WebMvcConfigurer {

    @Value("${aletheia.web.secure.hash-key}")
    private String secret;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new RequestInfoInterceptor(secret))
                .addPathPatterns("/**");
    }
}
