package com.zeeyeh.aletheia.user.service;

/**
 * 用户验证服务接口
 */
public interface UserVerifyService {

    /**
     * 发送邮箱验证码
     * @param userId 用户ID
     * @param email 邮箱
     * @param businessType 业务类型
     */
    void sendEmailCode(Long userId, String email, String businessType);

    /**
     * 发送短信验证码
     * @param userId 用户ID
     * @param phone 手机号
     * @param businessType 业务类型
     */
    void sendSmsCode(Long userId, String phone, String businessType);

    /**
     * 验证邮箱验证码
     * @param userId 用户ID
     * @param email 邮箱
     * @param code 验证码
     */
    void verifyEmailCode(Long userId, String email, String code);

    /**
     * 验证短信验证码
     * @param userId 用户ID
     * @param phone 手机号
     * @param code 验证码
     */
    void verifySmsCode(Long userId, String phone, String code);
}
