package com.zeeyeh.aletheia.auth.controller;

import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.dto.RegisterRequestDto;
import com.zeeyeh.aletheia.auth.model.dto.SendCodeDto;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;
import com.zeeyeh.aletheia.auth.service.AuthService;
import com.zeeyeh.aletheia.auth.service.EmailVerificationService;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 */
@RestController
@RequestMapping("auth")
public class AuthController {

    private final AuthService authService;
    private final EmailVerificationService emailVerificationService;

    public AuthController(AuthService authService, EmailVerificationService emailVerificationService) {
        this.authService = authService;
        this.emailVerificationService = emailVerificationService;
    }

    /**
     * 发送验证码
     * @param codeDto 发送参数
     */
    @PostMapping("push/captcha")
    public void sendCode(SendCodeDto codeDto) {
        authService.sendCode(codeDto);
    }

    /**
     * 用户登录
     * @param requestDto 登录请求参数
     * @return 登录结果
     */
    @PostMapping("login")
    public LoginResultVo login(@RequestBody LoginRequestDto requestDto) {
        return authService.login(requestDto);
    }

    /**
     * 邮箱验证
     * @param token 验证令牌
     */
    @GetMapping("email/validate")
    public void validateEmail(@RequestParam("_k") String token) {
        emailVerificationService.confirmEmail(token);
    }

    /**
     * 用户注册
     * @param requestDto 注册请求参数
     */
    @PostMapping("register")
    public void register(@RequestBody RegisterRequestDto requestDto) {
        authService.register(requestDto);
    }
}
