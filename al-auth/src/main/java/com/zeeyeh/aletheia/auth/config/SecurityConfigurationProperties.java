package com.zeeyeh.aletheia.auth.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;


/**
 * 安全配置属性
 */
@Data
@Component
@RefreshScope
@ConfigurationProperties(prefix = "aletheia.security")
public class SecurityConfigurationProperties {

    /**
     * 登录保留时间。单位：秒
     */
    private long loginTtl;

    /**
     * 记住我登录保留时间。单位：秒
     */
    private long remMeTtl;
}
