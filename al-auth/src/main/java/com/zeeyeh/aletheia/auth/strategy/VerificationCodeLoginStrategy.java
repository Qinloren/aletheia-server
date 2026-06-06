package com.zeeyeh.aletheia.auth.strategy;

import com.zeeyeh.aletheia.auth.api.UserApi;
import com.zeeyeh.aletheia.auth.api.model.entity.UserInfo;
import com.zeeyeh.aletheia.auth.api.model.enums.UserStatus;
import com.zeeyeh.aletheia.auth.config.SecurityConfigurationProperties;
import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.enums.LoginType;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;
import com.zeeyeh.aletheia.auth.service.UserRoleService;
import com.zeeyeh.aletheia.auth.service.VerificationCodeService;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.core.generator.TokenGenerator;
import io.github.linpeilie.Converter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;

public abstract class VerificationCodeLoginStrategy extends LoginStrategy {

    private final VerificationCodeService verificationCodeService;
    private final UserApi userApi;
    private final TokenGenerator tokenGenerator;

    public VerificationCodeLoginStrategy(UserRoleService userRoleService, RedisTemplate<String, Object> redisTemplate, SecurityConfigurationProperties securityConfigurationProperties, Converter converter, VerificationCodeService verificationCodeService, UserApi userApi, TokenGenerator tokenGenerator) {
        super(userRoleService, redisTemplate, securityConfigurationProperties, converter);
        this.verificationCodeService = verificationCodeService;
        this.userApi = userApi;
        this.tokenGenerator = tokenGenerator;
    }

    /**
     * 通知渠道
     * @return 渠道
     */
    protected abstract String channel();

    @Override
    public LoginResultVo doLogin(LoginRequestDto requestDto) {
        verificationCodeService.validate(channel(), requestDto.getAccount(), requestDto.getCode());
        UserInfo userInfo = userApi.getByEmail(requestDto.getAccount());
        UserStatus status = userInfo.getUser().getStatus();
        if (status != UserStatus.ENABLE) {
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "账号已被" + status.getMessage());
        }
        return buildLoginResultVo(tokenGenerator.generateTokenPair(), userInfo);
    }
}
