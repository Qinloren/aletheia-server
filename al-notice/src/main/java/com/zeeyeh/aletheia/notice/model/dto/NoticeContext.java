package com.zeeyeh.aletheia.notice.model.dto;

import com.zeeyeh.aletheia.notice.model.event.NoticeMessageEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通知请求上下文
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoticeContext {

    /**
     * 通知消息事件体
     */
    NoticeMessageEvent event;
}
