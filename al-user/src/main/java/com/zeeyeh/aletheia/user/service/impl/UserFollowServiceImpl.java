package com.zeeyeh.aletheia.user.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.db.factory.RedisLockFactory;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.user.coverter.UserInfoConverter;
import com.zeeyeh.aletheia.user.mapper.UserFollowMapper;
import com.zeeyeh.aletheia.user.model.dto.UserFollowPageDto;
import com.zeeyeh.aletheia.user.model.entity.UserCacheKeys;
import com.zeeyeh.aletheia.user.model.entity.UserFollow;
import com.zeeyeh.aletheia.user.model.enums.FlagEnums;
import com.zeeyeh.aletheia.user.model.event.FollowCountEvent;
import com.zeeyeh.aletheia.user.model.vo.UserInterActiveVo;
import com.zeeyeh.aletheia.user.model.vo.UserProfileVo;
import com.zeeyeh.aletheia.user.model.vo.UserVo;
import com.zeeyeh.aletheia.user.service.UserFollowService;
import com.zeeyeh.aletheia.user.service.UserProfileService;
import com.zeeyeh.aletheia.user.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 用户关注表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserFollowServiceImpl extends ServiceImpl<UserFollowMapper, UserFollow> implements UserFollowService {

    private final RedisLockFactory redisLockFactory;
    private final RedisTemplate<String, Object> redisTemplate;
    private final StreamBridge streamBridge;
    private final UserService userService;
    private final UserProfileService userProfileService;
    private final UserInfoConverter userInfoConverter;

    @Value("${app.redis.lock_ttl}")
    private long lockTtl;

    @Override
    public void followUser(Long userId, Long targetUserId) {
        if (userId.equals(targetUserId)) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "不能关注自己");
        }
        String lockKey = UserCacheKeys.followLockKey(userId, targetUserId);
        String lockValue = redisLockFactory.tryLock(lockKey, lockTtl, TimeUnit.SECONDS);
        if (lockValue == null) {
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "操作过于频繁，请稍后再试");
        }
        try {
            String followingKey = UserCacheKeys.followingKey(userId);
            String followersKey = UserCacheKeys.followersKey(targetUserId);
            Boolean isAlready = redisTemplate.opsForSet().isMember(followingKey, targetUserId.toString());
            if (Boolean.TRUE.equals(isAlready)) {
                return;
            }
            UserFollow existing = this.queryChain()
                    .eq(UserFollow::getFollowerId, userId)
                    .eq(UserFollow::getFolloweeId, targetUserId)
                    .one();
            if (existing != null) {
                this.updateChain()
                        .eq(UserFollow::getFollowerId, userId)
                        .set(UserFollow::getFolloweeId, targetUserId)
                        .set(UserFollow::getUpdatedAt, LocalDateTime.now())
                        .set(UserFollow::getStatus, FlagEnums.YES)
                        .update();
            } else {
                UserFollow follow = UserFollow.builder()
                        .followerId(userId)
                        .followeeId(targetUserId)
                        .createdAt(LocalDateTime.now())
                        .updatedAt(LocalDateTime.now())
                        .status(FlagEnums.YES)
                        .build();
                this.save(follow);
            }

            redisTemplate.opsForSet().add(followingKey, targetUserId.toString());
            redisTemplate.opsForSet().add(followersKey, userId.toString());
            streamBridge.send("follow-count-out-0", new FollowCountEvent(userId, targetUserId, FollowCountEvent.Action.FOLLOW));
        } finally {
            redisLockFactory.unlock(lockKey, lockValue);
        }
    }

    @Override
    public void unfollowUser(Long userId, Long targetUserId) {
        String lockKey = UserCacheKeys.followLockKey(userId, targetUserId);
        String lockValue = redisLockFactory.tryLock(lockKey, lockTtl, TimeUnit.SECONDS);
        if (lockValue == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "操作太频繁，请稍后再试");
        }
        try {
            this.updateChain()
                    .eq(UserFollow::getFollowerId, userId)
                    .eq(UserFollow::getFolloweeId, targetUserId)
                    .set(UserFollow::getStatus, FlagEnums.NO)
                    .update();
            String followingKey = UserCacheKeys.followingKey(userId);
            String followersKey = UserCacheKeys.followersKey(targetUserId);
            redisTemplate.opsForSet().remove(followingKey, targetUserId.toString());
            redisTemplate.opsForSet().remove(followersKey, userId.toString());
            streamBridge.send("follow-count-out-0", new FollowCountEvent(userId, targetUserId, FollowCountEvent.Action.UNFOLLOW));
        } finally {
            redisLockFactory.unlock(lockKey, lockValue);
        }
    }

    @Override
    public Boolean isFollowing(Long userId, Long targetUserId) {
        String followingKey = UserCacheKeys.followingKey(userId);
        Boolean isExists = redisTemplate.opsForSet().isMember(followingKey, targetUserId.toString());
        if (Boolean.TRUE.equals(isExists)) {
            return true;
        }
        UserFollow userFollow = this.queryChain()
                .eq(UserFollow::getFollowerId, userId)
                .eq(UserFollow::getFolloweeId, targetUserId)
                .eq(UserFollow::getStatus, FlagEnums.YES)
                .one();
        return userFollow != null;
    }

    @Override
    public PageResult<UserInterActiveVo> listFollowing(UserFollowPageDto pageDto) {
        Page<UserFollow> followPage = new Page<>(pageDto.getPage(), pageDto.getPageSize());
        Page<UserFollow> page = this.page(followPage, QueryWrapper.create()
                .eq(UserFollow::getFollowerId, pageDto.getUserId())
                .eq(UserFollow::getStatus, FlagEnums.YES)
                .orderBy(UserFollow::getUpdatedAt, false));
        List<Long> ids = page.getRecords().stream()
                .map(UserFollow::getFolloweeId)
                .toList();
        return batchGetUserInterActiveVo(ids, page);
    }

    @Override
    public PageResult<UserInterActiveVo> listFollowers(UserFollowPageDto pageDto) {
        Page<UserFollow> followPage = new Page<>(pageDto.getPage(), pageDto.getPageSize());
        Page<UserFollow> page = this.page(followPage, QueryWrapper.create()
                .eq(UserFollow::getFolloweeId, pageDto.getUserId())
                .eq(UserFollow::getStatus, FlagEnums.YES)
                .orderBy(UserFollow::getUpdatedAt, false));
        List<Long> ids = page.getRecords().stream()
                .map(UserFollow::getFolloweeId)
                .toList();
        return batchGetUserInterActiveVo(ids, page);
    }

    public PageResult<UserInterActiveVo> batchGetUserInterActiveVo(List<Long> ids, Page<UserFollow> page) {
        if (CollUtil.isEmpty(ids)) {
            return PageResult.<UserInterActiveVo>builder().build();
        }
        List<UserVo> userVos = userService.batchGetUserByIds(ids);
        List<UserProfileVo> userProfileVos = userProfileService.batchGetProfileByUserIds(ids);
        Map<Long, UserProfileVo> profileMap = userProfileVos.stream()
                .collect(Collectors.toMap(UserProfileVo::getUserId, Function.identity(), (a, b) -> a));
        List<UserInterActiveVo> activeVoList = userVos.stream()
                .map(user -> userInfoConverter.toUserInterActiveVo(user, profileMap.get(user.getId())))
                .toList();
        return PageResult.<UserInterActiveVo>builder()
                .page(page.getPageNumber())
                .pageSize(page.getPageSize())
                .totalPage(page.getTotalPage())
                .total(page.getTotalRow())
                .list(activeVoList)
                .build();
    }
}
