package com.zeeyeh.aletheia.notice.listener;

import cn.hutool.extra.template.Template;
import cn.hutool.extra.template.TemplateUtil;
import com.alibaba.fastjson2.JSON;
import com.zeeyeh.aletheia.notice.api.ConfigApi;
import com.zeeyeh.aletheia.notice.api.vo.ConfigVo;
import com.zeeyeh.aletheia.notice.dispatcher.NoticeDispatcher;
import com.zeeyeh.aletheia.notice.model.dto.NoticeContext;
import com.zeeyeh.aletheia.notice.model.dto.NoticeCreateDto;
import com.zeeyeh.aletheia.notice.model.event.NoticeMessageEvent;
import com.zeeyeh.aletheia.notice.model.vo.NoticeResult;
import com.zeeyeh.aletheia.notice.model.vo.NoticeTemplateVo;
import com.zeeyeh.aletheia.notice.service.NoticeService;
import com.zeeyeh.aletheia.notice.service.NoticeTemplateService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;

import java.util.Map;
import java.util.function.Consumer;

@Configuration
public class NoticeListener {
    private final ConfigApi configApi;
    private final NoticeService noticeService;
    private final NoticeTemplateService noticeTemplateService;
    private final NoticeDispatcher noticeDispatcher;

    public NoticeListener(ConfigApi configApi, NoticeService noticeService, NoticeTemplateService noticeTemplateService, NoticeDispatcher noticeDispatcher) {
        this.configApi = configApi;
        this.noticeService = noticeService;
        this.noticeTemplateService = noticeTemplateService;
        this.noticeDispatcher = noticeDispatcher;
    }

    /**
     * 通知消息监听处理
     */
    @Bean
    public Consumer<Message<NoticeMessageEvent>> noticeMessageListener() {
        return message -> {
//            MessageHeaders headers = message.getHeaders();
            NoticeMessageEvent event = message.getPayload();
//            boolean siteMessageEnabled = Boolean.parseBoolean(String.valueOf(headers.get("siteMessageEnabled")));
//            boolean emailEnabled = Boolean.parseBoolean(String.valueOf(headers.get("emailEnabled")));
//            boolean smsEnabled = Boolean.parseBoolean(String.valueOf(headers.get("smsEnabled")));
            String channel = event.getChannel();
            NoticeResult dispatch = noticeDispatcher.dispatch(channel.toUpperCase(), NoticeContext.builder()
                    .event(event)
                    .build());
            persistenceNotice(
                    event.getBusinessType(),
                    event.getChannel(),
                    event.getReceiver(),
                    event.getParams(),
                    dispatch.provider()
            );
        };
    }

    /**
     * 持久化存储通知消息
     * @param businessType 业务类型
     * @param channel 渠道
     * @param receiver 接收者
     * @param params 参数
     */
    public void persistenceNotice(
            String businessType,
            String channel,
            String receiver,
            Map<String, Object> params,
            String provider
    ) {
        ConfigVo configVo = configApi.detailByKey("notify.template_id");
        long templateId = Long.parseLong(configVo.getValue());
        NoticeTemplateVo templateVo = noticeTemplateService.detailById(templateId);
        String content = templateVo.getContent();
        Template template = TemplateUtil.createEngine().getTemplate(content);
        String render = template.render(params);
        noticeService.createNotice(NoticeCreateDto.builder()
                        .businessType(businessType)
                        .channel(channel)
                        .receiver(receiver)
                        .title(templateVo.getTitle())
                        .content(render)
                        .templateCode(templateVo.getCode())
                        .paramsJson(JSON.toJSONString(params))
                        .provider(provider)
                .build());
    }
}
