package com.zeeyeh.aletheia.notice.service.impl;

import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.mail.MailAccount;
import cn.hutool.extra.mail.MailUtil;
import cn.hutool.extra.template.Template;
import cn.hutool.extra.template.TemplateEngine;
import cn.hutool.extra.template.TemplateUtil;
import com.zeeyeh.aletheia.notice.model.dto.EmailSendDto;
import com.zeeyeh.aletheia.notice.model.vo.NoticeTemplateVo;
import com.zeeyeh.aletheia.notice.service.EmailService;
import com.zeeyeh.aletheia.notice.service.NoticeTemplateService;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    private final NoticeTemplateService noticeTemplateService;

    public EmailServiceImpl(NoticeTemplateService noticeTemplateService) {
        this.noticeTemplateService = noticeTemplateService;
    }

    @Override
    public String sendEmail(EmailSendDto sendDto) {
        NoticeTemplateVo templateVo = StrUtil.isNotEmpty(sendDto.getTemplateCode())
                ? noticeTemplateService.detailByCode(sendDto.getTemplateCode())
                : noticeTemplateService.detailById(sendDto.getTemplateId());
        TemplateEngine engine = TemplateUtil.createEngine();
        Template template = engine.getTemplate(templateVo.getContent());
        String content = template.render(sendDto.getParams());
        MailAccount account = new MailAccount();
        account.setHost(sendDto.getHost());
        account.setPort(sendDto.getPort());
        account.setAuth(sendDto.isSsl());
        account.setFrom(sendDto.getFrom());
        account.setUser(sendDto.getUsername());
        account.setPass(sendDto.getPassword());
        return MailUtil.send(
                account,
                sendDto.getReceiver(),
                templateVo.getTitle(),
                content,
                sendDto.isHtml(),
                sendDto.getAttachments()
        );
    }
}
