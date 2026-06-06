package com.zeeyeh.aletheia.auth.service;

/**
 * 邮箱验证服务接口
 */
public interface EmailVerificationService {

    /**
     * 生成邮箱验证代码
     * @param userId 用户ID
     * @return 验证码
     */
    String generateVerificationCode(Long userId);

    /**
     * 邮箱验证
     * @param token 验证token
     */
    void confirmEmail(String token);
}
