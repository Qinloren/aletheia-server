package com.zeeyeh.aletheia.auth.strategy.impl;

import com.alibaba.fastjson2.JSON;
import com.zeeyeh.aletheia.auth.api.UserApi;
import com.zeeyeh.aletheia.auth.api.model.entity.UserInfo;
import com.zeeyeh.aletheia.auth.api.model.vo.UserInfoVo;
import com.zeeyeh.aletheia.auth.config.SecurityConfigurationProperties;
import com.zeeyeh.aletheia.auth.model.entity.DeviceSession;
import com.zeeyeh.aletheia.auth.model.entity.LoginCacheKeys;
import com.zeeyeh.aletheia.auth.model.entity.LoginSession;
import com.zeeyeh.aletheia.auth.model.enums.LoginType;
import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;
import com.zeeyeh.aletheia.auth.service.UserRoleService;
import com.zeeyeh.aletheia.auth.strategy.LoginStrategy;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.context.RequestInfo;
import com.zeeyeh.aletheia.common.core.context.holder.RequestInfoHolder;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.core.generator.TokenGenerator;
import com.zeeyeh.aletheia.common.core.utils.PasswordUtil;
import io.github.linpeilie.Converter;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

/**
 * 密码登录策略
 */
@Service
public class PasswordLoginStrategy extends LoginStrategy {
    private final UserApi userApi;
    private final PasswordUtil passwordUtil;
    private final TokenGenerator tokenGenerator;

    public PasswordLoginStrategy(UserRoleService userRoleService, RedisTemplate<String, Object> redisTemplate, SecurityConfigurationProperties securityConfigurationProperties, Converter converter, UserApi userApi, PasswordUtil passwordUtil, TokenGenerator tokenGenerator) {
        super(userRoleService, redisTemplate, securityConfigurationProperties, converter);
        this.userApi = userApi;
        this.passwordUtil = passwordUtil;
        this.tokenGenerator = tokenGenerator;
    }


    @Override
    public LoginResultVo doLogin(LoginRequestDto requestDto) {
        String account = requestDto.getAccount();
        String password = requestDto.getPassword();
        UserInfo userInfo = userApi.getByAccount(account);
        String savePassword = userInfo.getSecurity().getPassword();
        if (!passwordUtil.matches(password, savePassword)) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "账号或密码错误");
        }
        return buildLoginResultVo(tokenGenerator.generateTokenPair(), userInfo);
    }

    @Override
    public LoginType supportType() {
        return LoginType.PASSWORD;
    }
}
