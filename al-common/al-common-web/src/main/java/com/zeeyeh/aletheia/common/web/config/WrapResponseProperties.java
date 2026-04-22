package com.zeeyeh.aletheia.common.web.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 统一响应包装配置属性
 */
@ConfigurationProperties(prefix = "aletheia.web.wrap-response")
@Data
public class WrapResponseProperties {

    /**
     * 是否启用包装
     */
    private boolean enabled = true;
}
