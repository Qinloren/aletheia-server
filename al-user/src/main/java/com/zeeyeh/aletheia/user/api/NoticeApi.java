package com.zeeyeh.aletheia.user.api;

import com.zeeyeh.aletheia.user.api.event.NoticeMessageEvent;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 通知管理API
 */
@FeignClient(name = "aletheia-notice")
public interface NoticeApi {

    /**
     * 发送通知
     * @param event 通知事件体
     */
    @PostMapping("send")
    void sendNotice(@RequestBody NoticeMessageEvent event);
}
