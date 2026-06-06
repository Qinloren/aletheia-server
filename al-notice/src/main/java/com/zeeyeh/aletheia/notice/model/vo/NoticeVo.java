package com.zeeyeh.aletheia.notice.model.vo;

import com.zeeyeh.aletheia.notice.model.entity.Notice;
import com.zeeyeh.aletheia.notice.model.enums.NoticeStatus;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 通知信息响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = Notice.class)
public class NoticeVo {

    /**
     * 通知
     */
    private Long id;

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 渠道
     */
    private String channel;

    /**
     * 接收用户
     */
    private String receiver;

    /**
     * 模版编码
     */
    private String templateCode;

    /**
     * 标题（邮件）
     */
    private String title;

    /**
     * 发送内容
     */
    private String content;

    /**
     * 模版参数 Json
     */
    private String paramsJson;

    /**
     * 状态：0-待发送，1-发送成功，2-发送失败
     */
    private NoticeStatus status;

    /**
     * 响应消息
     */
    private String responseMessage;

    /**
     * 发送时间
     */
    private LocalDateTime sendAt;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
