package com.zeeyeh.aletheia.auth.service;

/**
 * 验证码服务接口
 */
public interface VerificationCodeService {

    /**
     * 发送验证码
     * @param businessType 业务类型
     * @param channel 通知渠道
     * @param receiver 接收者
     * @param templateCode 模板代码
     * @param userId 用户Id
     */
    void send(String businessType, String channel, String receiver, String templateCode, Long userId);

    /**
     * 验证码验证
     * @param channel 发送渠道
     * @param receiver 接收者
     * @param code 验证码
     */
    void validate(String channel, String receiver, String code);
}
