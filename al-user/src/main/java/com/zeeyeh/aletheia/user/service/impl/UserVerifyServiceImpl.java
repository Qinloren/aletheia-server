package com.zeeyeh.aletheia.user.service.impl;

import cn.hutool.core.util.RandomUtil;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.user.api.NoticeApi;
import com.zeeyeh.aletheia.user.api.event.NoticeMessageEvent;
import com.zeeyeh.aletheia.user.model.entity.UserCacheKeys;
import com.zeeyeh.aletheia.user.service.UserVerifyService;
import org.apache.skywalking.apm.toolkit.trace.TraceContext;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class UserVerifyServiceImpl implements UserVerifyService {
//    public static final String EMAIL_VERIFY_CODE_KEY = "user:verify:";
//    public static final String SMS_VERIFY_CODE_KEY = "user:verify:";
    private final RedisTemplate<String, Object> redisTemplate;
    private final NoticeApi noticeApi;

    @Value("${app.redis.ttl:30}")
    private long cacheTtl;
    @Value("${app.redis.lock_ttl:60}")
    private long lockTtl;

    public UserVerifyServiceImpl(RedisTemplate<String, Object> redisTemplate, NoticeApi noticeApi) {
        this.redisTemplate = redisTemplate;
        this.noticeApi = noticeApi;
    }

    @Override
    public void sendEmailCode(Long userId, String email, String businessType) {
        String code = RandomUtil.randomNumbers(6);
//        String key = EMAIL_VERIFY_CODE_KEY + userId + ":" + email;
        String key = UserCacheKeys.userVerifyCodeKey(userId);
        if (Boolean.TRUE.equals(redisTemplate.hasKey(key  + ":lock"))) {
            throw new BusinessException(ErrorCode.PERMISSION_ERROR, "验证码发送过于频繁，请稍后再试");
        }
        redisTemplate.opsForValue().set(key, code, cacheTtl, TimeUnit.SECONDS);
        redisTemplate.opsForValue().set(key + ":lock", 1, lockTtl, TimeUnit.SECONDS);
        noticeApi.sendNotice(NoticeMessageEvent.builder()
                .channel("email")
                .traceId(TraceContext.traceId())
                .businessType(businessType)
                .userId(userId)
                .receiver(email)
                .params(Map.of("code", code))
                .build());
    }

    @Override
    public void sendSmsCode(Long userId, String phone, String businessType) {
        String code = RandomUtil.randomNumbers(6);
//        String key = SMS_VERIFY_CODE_KEY + userId + ":" + phone;
        String key = UserCacheKeys.userVerifyCodeKey(userId);
        if (Boolean.TRUE.equals(redisTemplate.hasKey(key + ":lock"))) {
            throw new BusinessException(ErrorCode.PERMISSION_ERROR, "验证码发送过于频繁，请稍后再试");
        }
        redisTemplate.opsForValue().set(key, code, cacheTtl, TimeUnit.SECONDS);
        redisTemplate.opsForValue().set(key + ":lock", 1, lockTtl, TimeUnit.SECONDS);
        noticeApi.sendNotice(NoticeMessageEvent.builder()
                .channel("sms")
                .traceId(TraceContext.traceId())
                .businessType(businessType)
                .userId(userId)
                .receiver(phone)
                .params(Map.of("code", code))
                .build());
    }

    @Override
    public void verifyEmailCode(Long userId, String email, String code) {
//        String key = EMAIL_VERIFY_CODE_KEY + userId + ":" + email;
        String key = UserCacheKeys.userVerifyCodeKey(userId);
        Object value = redisTemplate.opsForValue().get(key);
        if (value == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "验证码已过期");
        }
        String saveCode = String.valueOf(value);
        if (!saveCode.equals(code)) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "验证码错误");
        }
        redisTemplate.delete(key);
    }

    @Override
    public void verifySmsCode(Long userId, String phone, String code) {
//        String key = SMS_VERIFY_CODE_KEY + userId + ":" + phone;
        String key = UserCacheKeys.userVerifyCodeKey(userId);
        Object value = redisTemplate.opsForValue().get(key);
        if (value == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "验证码已过期");
        }
        String saveCode = String.valueOf(value);
        if (!saveCode.equals(code)) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "验证码错误");
        }
        redisTemplate.delete(key);
    }
}
