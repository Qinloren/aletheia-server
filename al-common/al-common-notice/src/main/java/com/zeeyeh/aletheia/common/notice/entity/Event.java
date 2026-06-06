package com.zeeyeh.aletheia.common.notice.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 消息事件体基础类
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Event {

    /**
     * 事件Id
     */
    private String eventId;

    /**
     * 发布时间
     */
    private LocalDateTime publishAt;
}
