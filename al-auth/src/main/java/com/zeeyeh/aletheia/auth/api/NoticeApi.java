package com.zeeyeh.aletheia.auth.api;

import com.zeeyeh.aletheia.auth.api.model.entity.NoticeMessageEvent;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient("aletheia-notice")
public interface NoticeApi {
    /**
     * 发送通知
     * @param event 通知事件体
     */
    @PostMapping("/notice/send")
    void sendNotice(@RequestBody NoticeMessageEvent event);
}
