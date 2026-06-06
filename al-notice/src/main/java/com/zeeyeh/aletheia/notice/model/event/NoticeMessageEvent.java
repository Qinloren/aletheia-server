package com.zeeyeh.aletheia.notice.model.event;

import com.zeeyeh.aletheia.common.notice.entity.Event;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Map;

/**
 * 通知消息事件
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoticeMessageEvent extends Event {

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
}
