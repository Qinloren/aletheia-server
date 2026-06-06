package com.zeeyeh.aletheia.common.notice.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * 通知自动配置类
 */
@AutoConfiguration
@ConditionalOnProperty(
        prefix = "aletheia.notice",
        name = "enabled",
        havingValue = "true"
)
@EnableConfigurationProperties(NoticeConfigurationProperties.class)
public class NoticeAutoConfiguration {
}
