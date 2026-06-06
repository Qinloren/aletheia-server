package com.zeeyeh.aletheia.notice.controller;

import com.zeeyeh.aletheia.notice.model.event.NoticeMessageEvent;
import com.zeeyeh.aletheia.notice.sender.NoticeSender;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("notice")
public class NoticeController {

    private final NoticeSender noticeSender;

    public NoticeController(NoticeSender noticeSender) {
        this.noticeSender = noticeSender;
    }

    /**
     * 发送通知
     * @param event 通知事件体
     */
    @PostMapping("send")
    public void sendNotice(@RequestBody NoticeMessageEvent event) {
        noticeSender.sendNotice(event);
    }
}
