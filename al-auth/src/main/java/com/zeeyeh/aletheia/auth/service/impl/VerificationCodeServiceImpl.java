package com.zeeyeh.aletheia.auth.service.impl;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import com.zeeyeh.aletheia.auth.api.NoticeApi;
import com.zeeyeh.aletheia.auth.api.model.entity.NoticeMessageEvent;
import com.zeeyeh.aletheia.auth.model.entity.LoginCacheKeys;
import com.zeeyeh.aletheia.auth.service.VerificationCodeService;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.context.holder.RequestInfoHolder;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 验证码服务接口实现类
 */
@Service
@RefreshScope
@RequiredArgsConstructor
public class VerificationCodeServiceImpl implements VerificationCodeService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final NoticeApi noticeApi;
    @Value("${app.redis.lock_ttl:60}")
    private long lockTtl;
    @Value("${aletheia.security.code-ttl:30}")
    private long codeTtl;

    @Override
    public void send(String businessType, String channel, String receiver, String templateCode, Long userId) {
        String rateTokenKey = LoginCacheKeys.codeRateTokenKey(channel, receiver);
        Boolean canSend = redisTemplate.opsForValue().setIfAbsent(rateTokenKey, "1", lockTtl, TimeUnit.SECONDS);
        if (Boolean.FALSE.equals(canSend)) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "发送过于频繁，请稍后再试");
        }
        String code = RandomUtil.randomNumbers(6);
        String codeTokenKey = LoginCacheKeys.codeTokenKey(channel, receiver);
        redisTemplate.opsForValue().set(codeTokenKey, code, codeTtl, TimeUnit.SECONDS);
        noticeApi.sendNotice(NoticeMessageEvent.builder()
                        .businessType(businessType)
                        .channel(channel)
                        .receiver(receiver)
                        .params(Map.of(
                                "code",
                                code,
                                "expire",
                                codeTtl / 60
                        ))
                        .traceId(RequestInfoHolder.getRequestInfo().getTraceId())
                        .userId(userId)
                        .templateCode(templateCode)
                .build());
    }

    @Override
    public void validate(String channel, String receiver, String code) {
        String codeTokenKey = LoginCacheKeys.codeTokenKey(channel, receiver);
        Object value = redisTemplate.opsForValue().get(codeTokenKey);
        if (value == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "验证码已过期");
        }
        if (!StrUtil.equals(value.toString(), code)) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "验证码错误");
        }
        redisTemplate.delete(codeTokenKey);
    }
}
