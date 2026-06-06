package com.zeeyeh.aletheia.notice.sender;

import com.zeeyeh.aletheia.notice.api.ConfigApi;
import com.zeeyeh.aletheia.notice.api.vo.ConfigVo;
import com.zeeyeh.aletheia.notice.model.event.NoticeMessageEvent;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

/**
 * 通知发送者
 */
@Component
public class NoticeSender {

    private final StreamBridge streamBridge;
    private final ConfigApi configApi;

    public NoticeSender(StreamBridge streamBridge, ConfigApi configApi) {
        this.streamBridge = streamBridge;
        this.configApi = configApi;
    }

    /**
     * 发送通知
     * @param event 通知事件体
     */
    public void sendNotice(NoticeMessageEvent event) {
        List<String> keys = List.of(
                "notify.site_message.enabled",
                "notify.email.enabled",
                "notify.sms.enabled"
        );
        Map<String, ConfigVo> values = configApi.listKeys(keys);
        boolean siteMessageEnabled = Boolean.parseBoolean(values.get("notify.site_message.enabled").getValue());
        boolean emailEnabled = Boolean.parseBoolean(values.get("notify.email.enabled").getValue());
        boolean smsEnabled = Boolean.parseBoolean(values.get("notify.sms.enabled").getValue());
        MessageBuilder.withPayload(event)
                .setHeader("siteMessageEnabled", siteMessageEnabled)
                .setHeader("emailEnabled", emailEnabled)
                .setHeader("smsEnabled", smsEnabled)
                .build();
        streamBridge.send(
                "aletheia-notice-topic",
                event
        );
    }
}
