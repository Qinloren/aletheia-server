package com.zeeyeh.aletheia.common.notice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 通知配置属性
 */
@ConfigurationProperties(prefix = "aletheia.notice")
@Data
public class NoticeConfigurationProperties {

    /**
     * 是否启用通知
     */
    private boolean enabled = true;
}
