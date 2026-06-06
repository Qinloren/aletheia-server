package com.zeeyeh.aletheia.notice.model.dto;

import com.zeeyeh.aletheia.notice.model.entity.Notice;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通知创建参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = Notice.class)
public class NoticeCreateDto {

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
     * 提供商
     */
    private String provider;
}
