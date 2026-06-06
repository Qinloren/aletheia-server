package com.zeeyeh.aletheia.notice.service;

import com.zeeyeh.aletheia.notice.model.dto.EmailSendDto;

/**
 * 邮件发送服务接口
 */
public interface EmailService {

    /**
     * 发送邮件
     * @param sendDto 邮件发送参数
     */
    String sendEmail(EmailSendDto sendDto);
}
