package com.zeeyeh.aletheia.user.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.user.mapper.UserProfileMapper;
import com.zeeyeh.aletheia.user.model.dto.UserProfileUpdateDto;
import com.zeeyeh.aletheia.user.model.entity.UserCacheKeys;
import com.zeeyeh.aletheia.user.model.entity.UserProfile;
import com.zeeyeh.aletheia.user.model.enums.UserGender;
import com.zeeyeh.aletheia.user.model.vo.UserProfileVo;
import com.zeeyeh.aletheia.user.service.UserProfileService;
import io.github.linpeilie.Converter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 用户资料表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class UserProfileServiceImpl extends ServiceImpl<UserProfileMapper, UserProfile> implements UserProfileService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final Converter converter;
    @Value("${user.cache.ttl:30}")
    private long cacheTtl;

    public UserProfileServiceImpl(RedisTemplate<String, Object> redisTemplate, Converter converter) {
        this.redisTemplate = redisTemplate;
        this.converter = converter;
    }

    @Override
    public void initProfile(Long userId, String nickname, String avatar) {
        LocalDateTime now = LocalDateTime.now();
        UserProfile profile = UserProfile.builder()
                .userId(userId)
                .nickname(nickname)
                .avatar(avatar)
                .gender(UserGender.UNKNOWN)
                .createdAt(now)
                .updatedAt(now)
                .build();
        this.save(profile);
        this.deleteProfileCache(userId);
    }

    @Override
    public UserProfileVo getProfileById(Long userId) {
        String cacheKey = UserCacheKeys.userProfileKey(userId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (UserProfileVo) value;
        }
        UserProfile profile = this.queryChain()
                .eq(UserProfile::getUserId, userId)
                .one();
        UserProfileVo profileVo = converter.convert(profile, UserProfileVo.class);
        if (profileVo != null) {
            redisTemplate.opsForValue().set(cacheKey, profileVo, cacheTtl, TimeUnit.SECONDS);
        }
        return profileVo;
    }

    @Override
    public List<UserProfileVo> batchGetProfileByUserIds(Collection<Long> userIds) {
        return new ArrayList<>(mapProfileByUserIds(userIds).values());
    }

    public Map<Long, UserProfileVo> mapProfileByUserIds(Collection<Long> userIds) {
        if (CollUtil.isEmpty(userIds)) {
            return Map.of();
        }
        List<Long> distinctIds = userIds.stream()
                .filter(Objects::nonNull)
                .distinct()
                .toList();
        Map<Long, UserProfileVo> result = new LinkedHashMap<>();
        List<Long> missIds = new ArrayList<>();
        for (Long userId : distinctIds) {
            String cacheKey = UserCacheKeys.userProfileKey(userId);
            Object value = redisTemplate.opsForValue().get(cacheKey);
            if (value == null) {
                missIds.add(userId);
            } else {
                result.put(userId, (UserProfileVo) value);
            }
        }

        if (CollUtil.isNotEmpty(missIds)) {
            List<UserProfile> profiles = this.listByIds(missIds);
            profiles.forEach(profile -> {
                UserProfileVo profileVo = converter.convert(profile, UserProfileVo.class);
                result.put(profile.getUserId(), profileVo);
                String cacheKey = UserCacheKeys.userProfileKey(profile.getUserId());
                redisTemplate.opsForValue().set(cacheKey, profileVo, cacheTtl, TimeUnit.SECONDS);
            });
        }
        return distinctIds.stream()
                .filter(result::containsKey)
                .collect(Collectors.toMap(
                        Function.identity(),
                        result::get,
                        (a, b) -> a,
                        LinkedHashMap::new
                ));
    }

    @Override
    public void updateProfile(Long userId, UserProfileUpdateDto updateDto) {
        if (!this.queryChain()
                .eq(UserProfile::getUserId, userId)
                .exists()) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "用户不存在");
        }
        this.updateChain()
                .set(UserProfile::getGender, updateDto.getGender(), ObjUtil.isNotNull(updateDto.getGender()))
                .set(UserProfile::getBirthday, updateDto.getBirthday(), ObjUtil.isNotNull(updateDto.getBirthday()))
                .set(UserProfile::getLocation, updateDto.getLocation(), StrUtil.isNotEmpty(updateDto.getLocation()))
                .set(UserProfile::getWebsite, updateDto.getWebsite(), StrUtil.isNotEmpty(updateDto.getWebsite()))
                .set(UserProfile::getCompany, updateDto.getCompany(), StrUtil.isNotEmpty(updateDto.getCompany()))
                .set(UserProfile::getPosition, updateDto.getPosition(), StrUtil.isNotEmpty(updateDto.getPosition()))
                .set(UserProfile::getEducation, updateDto.getEducation(), StrUtil.isNotEmpty(updateDto.getEducation()))
                .set(UserProfile::getInterests, updateDto.getInterests(), StrUtil.isNotEmpty(updateDto.getInterests()))
                .eq(UserProfile::getUserId, userId)
                .update();
        this.deleteProfileCache(userId);
    }

    @Override
    public void updateAvatar(Long userId, String avatar) {
        this.updateChain()
                .set(UserProfile::getAvatar, avatar)
                .eq(UserProfile::getUserId, userId)
                .update();
        this.deleteProfileCache(userId);
    }

    @Override
    public void updateNickname(Long userId, String nickname) {
        this.updateChain()
                .set(UserProfile::getNickname, nickname)
                .eq(UserProfile::getUserId, userId)
                .update();
        this.deleteProfileCache(userId);
    }

    @Override
    public void updateSignature(Long userId, String signature) {
        this.updateChain()
                .set(UserProfile::getSignature, signature)
                .eq(UserProfile::getUserId, userId)
                .update();
        this.deleteProfileCache(userId);

    }

    private void deleteProfileCache(Long userId) {
        if (userId == null) {
            return;
        }
        redisTemplate.delete(List.of(
                UserCacheKeys.userProfileKey(userId),
                UserCacheKeys.userInteractiveKey(userId)
        ));
    }
}
