package com.zeeyeh.aletheia.config.event;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 配置变更事件
 */
@Data
public class ConfigChangedEvent {
    /**
     * 事件唯一标识
     */
    private String eventKey;

    /**
     * 配置Id
     */
    private Long configId;

    /**
     * 配置键
     */
    private String configKey;

    /**
     * 旧值
     */
    private String oldValue;

    /**
     * 新值
     */
    private String newValue;

    /**
     * 修改原因
     */
    private String reason;

    /**
     * 版本
     */
    private Long version;

    /**
     * 发布时间
     */
    private LocalDateTime publishAt;
}
