package com.zeeyeh.aletheia.auth.service;

import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.dto.RegisterRequestDto;
import com.zeeyeh.aletheia.auth.model.dto.SendCodeDto;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;

/**
 * 认证服务接口
 */
public interface AuthService {

    /**
     * 发送验证码
     * @param codeDto 验证码发送请求模型
     */
    void sendCode(SendCodeDto codeDto);

    /**
     * 登录
     * @param requestDto 登录请求模型
     * @return 登录结果
     */
    LoginResultVo login(LoginRequestDto requestDto);

    /**
     * 注册
     * @param requestDto 注册请求模型
     */
    void register(RegisterRequestDto requestDto);
}
