package com.zeeyeh.aletheia.notice.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.File;
import java.util.Map;

/**
 * 邮件发送参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailSendDto {

    /**
     * 模板ID
     */
    private Long templateId;

    /**
     * 模板代码，若传入该值则优先匹配该值指定的模版
     */
    private String templateCode;

    /**
     * 接收着者
     */
    private String receiver;

    /**
     * 邮件变量映射
     */
    private Map<String, Object> params;

    /**
     * 邮件服务器地址
     */
    private String host;

    /**
     * 邮件端口
     */
    private int port;

    /**
     * 是否启用SSL
     */
    private boolean ssl;

    /**
     * 邮件用户名
     */
    private String username;

    /**
     * 邮件发送者
     */
    private String from;

    /**
     * 邮件发送者认证密码
     */
    private String password;

    /**
     * 是否是HTML格式邮件
     */
    private boolean isHtml;

    /**
     * 附件
     */
    private File[] attachments;
}
