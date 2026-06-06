package com.zeeyeh.aletheia.auth.strategy.impl;

import com.zeeyeh.aletheia.auth.api.UserApi;
import com.zeeyeh.aletheia.auth.config.SecurityConfigurationProperties;
import com.zeeyeh.aletheia.auth.model.enums.LoginType;
import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;
import com.zeeyeh.aletheia.auth.service.UserRoleService;
import com.zeeyeh.aletheia.auth.service.VerificationCodeService;
import com.zeeyeh.aletheia.auth.strategy.LoginStrategy;
import com.zeeyeh.aletheia.auth.strategy.VerificationCodeLoginStrategy;
import com.zeeyeh.aletheia.common.core.generator.TokenGenerator;
import io.github.linpeilie.Converter;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

/**
 * 短信登录策略
 */
@Service
public class SmsLoginStrategy extends VerificationCodeLoginStrategy {
    public SmsLoginStrategy(UserRoleService userRoleService, RedisTemplate<String, Object> redisTemplate, SecurityConfigurationProperties securityConfigurationProperties, Converter converter, VerificationCodeService verificationCodeService, UserApi userApi, TokenGenerator tokenGenerator) {
        super(userRoleService, redisTemplate, securityConfigurationProperties, converter, verificationCodeService, userApi, tokenGenerator);
    }

    @Override
    protected String channel() {
        return "sms";
    }

    @Override
    public LoginType supportType() {
        return LoginType.SMS;
    }
}
