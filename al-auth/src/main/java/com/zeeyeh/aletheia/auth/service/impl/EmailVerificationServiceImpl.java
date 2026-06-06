package com.zeeyeh.aletheia.auth.service.impl;

import com.zeeyeh.aletheia.auth.api.ConfigApi;
import com.zeeyeh.aletheia.auth.api.UserApi;
import com.zeeyeh.aletheia.auth.api.model.vo.ConfigVo;
import com.zeeyeh.aletheia.auth.model.entity.LoginCacheKeys;
import com.zeeyeh.aletheia.auth.service.EmailVerificationService;
import com.zeeyeh.aletheia.auth.service.VerificationCodeService;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 邮箱验证服务接口实现类
 */
@Service
public class EmailVerificationServiceImpl implements EmailVerificationService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final ConfigApi configApi;
    private final UserApi userApi;
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    @Value("${aletheia.security.email-confirm-ttl:86400}")
    private Long codeTtl;

    public EmailVerificationServiceImpl(RedisTemplate<String, Object> redisTemplate, @Qualifier("com.zeeyeh.aletheia.auth.api.ConfigApi") ConfigApi configApi, UserApi userApi) {
        this.redisTemplate = redisTemplate;
        this.configApi = configApi;
        this.userApi = userApi;
    }

    @Override
    public String generateVerificationCode(Long userId) {
        byte[] bytes = new byte[64];
        SECURE_RANDOM.nextBytes(bytes);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
        String tokenKey = LoginCacheKeys.emailConfirmTokenKey(token);
        redisTemplate.opsForValue().set(tokenKey, Map.of("userId", userId), codeTtl, TimeUnit.SECONDS);
        ConfigVo domainConfig = configApi.detailByKey("site.basic.pc_domain");
        return domainConfig.getValue() + "_k=" + token;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void confirmEmail(String token) {
        String tokenKey = LoginCacheKeys.emailConfirmTokenKey(token);
        Object value = redisTemplate.opsForValue().get(tokenKey);
        if (value == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "链接已失效");
        }
        Map<String, Object> map = (Map<String, Object>) value;
        Long userId = Long.valueOf(map.get("userId").toString());
        userApi.markEmailVerified(userId);
        redisTemplate.delete(tokenKey);
    }
}
