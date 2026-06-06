package com.zeeyeh.aletheia.notice.strategy.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.mail.MailException;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.notice.api.ConfigApi;
import com.zeeyeh.aletheia.notice.api.vo.ConfigVo;
import com.zeeyeh.aletheia.notice.model.dto.EmailSendDto;
import com.zeeyeh.aletheia.notice.model.dto.NoticeContext;
import com.zeeyeh.aletheia.notice.model.event.NoticeMessageEvent;
import com.zeeyeh.aletheia.notice.model.vo.NoticeChannelValidateResult;
import com.zeeyeh.aletheia.notice.model.vo.NoticeResult;
import com.zeeyeh.aletheia.notice.service.EmailService;
import com.zeeyeh.aletheia.notice.strategy.NoticeStrategy;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 邮箱通知发送渠道
 */
@Component
public class EmailNoticeStrategy implements NoticeStrategy {
    private final EmailService emailService;
    private final ConfigApi configApi;

    public EmailNoticeStrategy(EmailService emailService, ConfigApi configApi) {
        this.emailService = emailService;
        this.configApi = configApi;
    }

    @Override
    public String getType() {
        return "EMAIL";
    }

    @Override
    public String getName() {
        return "邮箱通知";
    }

    @Override
    public NoticeResult send(NoticeContext ctx) {
        long start = System.currentTimeMillis();
        String messageId = null;
        long costMs;
        boolean isSuccess = false;
        NoticeMessageEvent event = ctx.getEvent();
        String provider = "";
        try {
            List<String> keys = List.of(
                    "email.smtp.host",
                    "email.smtp.port",
                    "email.smtp.username",
                    "email.smtp.password",
                    "email.sender",
                    "email.auth",
                    "email.html",
                    "notify.template_id",
                    "email.provider"
            );
            Map<String, ConfigVo> values = configApi.listKeys(keys);
            provider = values.get("email.provider").getValue();
            List<String> missKey = ListUtil.list(false, keys);
            missKey.removeAll(values.keySet());
            if (CollUtil.isNotEmpty(missKey)) {
                throw new BusinessException(ErrorCode.SERVICE_ERROR, "缺少必要配置");
            }
            EmailSendDto emailSendDto = EmailSendDto.builder()
                    .templateId(Long.parseLong(values.get("notify.template_id").getValue()))
                    .receiver(event.getReceiver())
                    .params(event.getParams())
                    .host(values.get("email.smtp.host").getValue())
                    .port(Integer.parseInt(values.get("email.smtp.port").getValue()))
                    .username(values.get("email.smtp.username").getValue())
                    .from(values.get("email.sender").getValue())
                    .password(values.get("email.smtp.password").getValue())
                    .isHtml(Boolean.parseBoolean(values.get("email.html").getValue()))
                    .ssl(Boolean.parseBoolean(values.get("email.auth").getValue()))
                    .build();
            if (StrUtil.isNotEmpty(event.getTemplateCode())) {
                emailSendDto.setTemplateCode(event.getTemplateCode());
            }
            messageId = emailService.sendEmail(emailSendDto);
            costMs = System.currentTimeMillis() - start;
            isSuccess = true;
        } catch (MailException e) {
            costMs = System.currentTimeMillis() - start;
        }
        return NoticeResult.builder()
                .success(isSuccess)
                .messageId(messageId)
                .costMs(costMs)
                .provider(provider)
                .build();
    }

    @Override
    public NoticeChannelValidateResult validate(NoticeContext ctx) {
        NoticeMessageEvent event = ctx.getEvent();
        String email = event.getReceiver();
        if (StrUtil.isBlank(email) || !StrUtil.contains(email, "@")) {
            return NoticeChannelValidateResult.error("邮箱格式不正确");
        }
        return NoticeChannelValidateResult.pass();
    }
}
