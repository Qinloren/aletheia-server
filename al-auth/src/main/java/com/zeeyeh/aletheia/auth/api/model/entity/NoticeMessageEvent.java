package com.zeeyeh.aletheia.auth.api.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoticeMessageEvent {

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 通道
     */
    private String channel;

    /**
     * 接收者
     */
    private String receiver;

    /**
     * 参数
     */
    private Map<String, Object> params;

    /**
     * 跟踪Id
     */
    private String traceId;

    /**
     * 用户Id
     */
    private Long userId;

    /**
     * 模板代码
     */
    private String templateCode;

    /**
     * 事件Id
     */
    private String eventId;

    /**
     * 发布时间
     */
    private LocalDateTime publishAt;
}
