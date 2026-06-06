package com.zeeyeh.aletheia.user.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.utils.PasswordUtil;
import com.zeeyeh.aletheia.user.api.ConfigApi;
import com.zeeyeh.aletheia.user.api.vo.ConfigVo;
import com.zeeyeh.aletheia.user.mapper.UserSecurityMapper;
import com.zeeyeh.aletheia.user.model.entity.UserCacheKeys;
import com.zeeyeh.aletheia.user.model.entity.UserSecurity;
import com.zeeyeh.aletheia.user.model.vo.UserSecurityVo;
import com.zeeyeh.aletheia.user.model.vo.UserVo;
import com.zeeyeh.aletheia.user.service.UserSecurityService;
import com.zeeyeh.aletheia.user.service.UserService;
import com.zeeyeh.aletheia.user.service.UserVerifyService;
import io.github.linpeilie.Converter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

/**
 * 用户安全表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class UserSecurityServiceImpl extends ServiceImpl<UserSecurityMapper, UserSecurity> implements UserSecurityService {
    private final PasswordUtil passwordUtil;
    private final RedisTemplate<String, Object> redisTemplate;
    private final Converter converter;
    private final ConfigApi configApi;
    private final com.zeeyeh.aletheia.common.db.factory.ConfigValueFactory configValueFactory;
    @Value("${user.cache.ttl:30}")
    private long cacheTtl;

    public UserSecurityServiceImpl(PasswordUtil passwordUtil, RedisTemplate<String, Object> redisTemplate, Converter converter, ConfigApi configApi, com.zeeyeh.aletheia.common.db.factory.ConfigValueFactory configValueFactory) {
        this.passwordUtil = passwordUtil;
        this.redisTemplate = redisTemplate;
        this.converter = converter;
        this.configApi = configApi;
        this.configValueFactory = configValueFactory;
    }

    @Override
    public void initSecurity(Long userId, String password) {
        LocalDateTime now = LocalDateTime.now();
        String encodedPassword = passwordUtil.encode(password);
        UserSecurity security = UserSecurity.builder()
                .userId(userId)
                .password(encodedPassword)
                .passwordUpdatedAt(now)
                .createdAt(now)
                .updatedAt(now)
                .build();
        this.save(security);
        this.deleteSecurityCache(userId);
    }

    @Override
    public UserSecurityVo getSecurityByUserId(Long userId) {
        String cacheKey = UserCacheKeys.userSecurityKey(userId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (UserSecurityVo) value;
        }
        UserSecurity security = this.queryChain()
                .eq(UserSecurity::getUserId, userId)
                .one();
        UserSecurityVo securityVo = converter.convert(security, UserSecurityVo.class);
        if (securityVo != null) {
            redisTemplate.opsForValue().set(cacheKey, securityVo, cacheTtl, TimeUnit.SECONDS);
        }
        return securityVo;
    }

    @Override
    public void changePassword(Long userId, String oldPassword, String password, String code) {
        UserSecurity security = this.queryChain().eq(UserSecurity::getUserId, userId).one();
        String securityPassword = security.getPassword();
        String encoded = passwordUtil.encode(oldPassword);
        if (!encoded.equals(securityPassword)) {
            throw new RuntimeException("旧密码错误");
        }
        String encodedPassword = passwordUtil.encode(password);
        this.updateChain()
                .set(UserSecurity::getPassword, encodedPassword)
                .eq(UserSecurity::getUserId, userId)
                .update();
        this.deleteSecurityCache(userId);
    }

    @Override
    public void markEmailVerified(Long userId) {
        this.updateChain()
                .set(UserSecurity::getEmailVerified, true)
                .eq(UserSecurity::getUserId, userId)
                .update();
    }

    @Override
    public void markMobileVerified(Long userId) {
        this.updateChain()
                .set(UserSecurity::getMobileVerified, true)
                .eq(UserSecurity::getUserId, userId)
                .update();
    }

    @Override
    public void updateLoginFailCount(long userId, int loginFailCount) {
        this.updateChain()
                .set(UserSecurity::getLoginFailCount, loginFailCount)
                .eq(UserSecurity::getUserId, userId)
                .update();
    }

    @Override
    public void increaseLoginFailCount(Long userId, int delta) {
        String cacheKey = UserCacheKeys.loginFailKey(userId);
        Long count = redisTemplate.opsForValue().increment(cacheKey, delta);
        if (count == 1) {
            redisTemplate.expire(cacheKey, cacheTtl, TimeUnit.SECONDS);
        }
    }

    @Override
    public void clearLoginFailCount(Long userId) {
        String cacheKey = UserCacheKeys.loginFailKey(userId);
        redisTemplate.delete(cacheKey);
        this.updateChain()
                .set(UserSecurity::getLoginFailCount, 0)
                .eq(UserSecurity::getUserId, userId)
                .update();
    }

    @Override
    public void unlockUser(Long userId) {
        clearLoginFailCount(userId);
    }

    @Override
    public Boolean isLocked(Long userId) {
        String cacheKey = UserCacheKeys.loginFailKey(userId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        int failCount = value != null ? Integer.parseInt(value.toString()) : 0;
        if (failCount == 0) {
            UserSecurityVo securityByUserId = this.getSecurityByUserId(userId);
            if (securityByUserId != null && securityByUserId.getLoginFailCount() != null) {
                failCount = securityByUserId.getLoginFailCount();
            }
        }
        ConfigVo configVo = configApi.detailByKey("auth.control.login.max_retry");
        Integer maxRetry = configValueFactory.getConfigValueAsInteger(configVo.getValue());
        return failCount >= maxRetry;
    }

    private void deleteSecurityCache(Long userId) {
        if (userId == null) {
            return;
        }
        redisTemplate.delete(UserCacheKeys.userSecurityKey(userId));
    }
}
