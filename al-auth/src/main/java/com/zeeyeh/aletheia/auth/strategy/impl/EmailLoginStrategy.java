package com.zeeyeh.aletheia.auth.strategy.impl;

import com.zeeyeh.aletheia.auth.api.UserApi;
import com.zeeyeh.aletheia.auth.api.model.entity.UserInfo;
import com.zeeyeh.aletheia.auth.api.model.enums.UserStatus;
import com.zeeyeh.aletheia.auth.config.SecurityConfigurationProperties;
import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.enums.LoginType;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;
import com.zeeyeh.aletheia.auth.service.UserRoleService;
import com.zeeyeh.aletheia.auth.service.VerificationCodeService;
import com.zeeyeh.aletheia.auth.strategy.LoginStrategy;
import com.zeeyeh.aletheia.auth.strategy.VerificationCodeLoginStrategy;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.core.generator.TokenGenerator;
import io.github.linpeilie.Converter;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmailLoginStrategy extends VerificationCodeLoginStrategy {


    public EmailLoginStrategy(UserRoleService userRoleService, RedisTemplate<String, Object> redisTemplate, SecurityConfigurationProperties securityConfigurationProperties, Converter converter, VerificationCodeService verificationCodeService, UserApi userApi, TokenGenerator tokenGenerator) {
        super(userRoleService, redisTemplate, securityConfigurationProperties, converter, verificationCodeService, userApi, tokenGenerator);
    }

    @Override
    public LoginType supportType() {
        return LoginType.EMAIL;
    }

    @Override
    protected String channel() {
        return "email";
    }
}
