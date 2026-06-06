package com.zeeyeh.aletheia.config.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 配置变更事件
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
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
     * 更新人
     */
    private Long changedBy;

    /**
     * 客户端Ip
     */
    private String clientIp;

    /**
     * 发布时间
     */
    private LocalDateTime publishAt;
}
