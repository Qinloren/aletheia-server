package com.zeeyeh.aletheia.notice.service;

/**
 * 通知发送者服务接口
 */
public interface NoticeSenderService {

    /**
     * 发送通知
     * @param type 业务类型
     * @param channel 通知渠道
     * @param receiver 接收者
     */
    void sendNotice(String type, String channel, String receiver);
}
