package com.zeeyeh.aletheia.user.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.user.mapper.UserMapper;
import com.zeeyeh.aletheia.user.model.dto.UserCreateDto;
import com.zeeyeh.aletheia.user.model.dto.UserPageQueryDto;
import com.zeeyeh.aletheia.user.model.entity.User;
import com.zeeyeh.aletheia.user.model.entity.UserCacheKeys;
import com.zeeyeh.aletheia.user.model.enums.UserStatus;
import com.zeeyeh.aletheia.user.model.vo.UserVo;
import com.zeeyeh.aletheia.user.service.UserProfileService;
import com.zeeyeh.aletheia.user.service.UserSecurityService;
import com.zeeyeh.aletheia.user.service.UserService;
import io.github.linpeilie.Converter;
import org.apache.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 用户表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final Converter converter;
    private final UserProfileService userProfileService;
    private final UserSecurityService userSecurityService;
    private final RedisTemplate<String, Object> redisTemplate;
    @Value("${user.cache.ttl:30}")
    private long cacheTtl;

    public UserServiceImpl(Converter converter, UserProfileService userProfileService, UserSecurityService userSecurityService, RedisTemplate<String, Object> redisTemplate) {
        this.converter = converter;
        this.userProfileService = userProfileService;
        this.userSecurityService = userSecurityService;
        this.redisTemplate = redisTemplate;
    }

    @Override
    @GlobalTransactional(name = "createUser", rollbackFor = Exception.class)
    public Long createUser(UserCreateDto createDto) {
        if (existsByUsername(createDto.getUsername())) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "用户名已存在");
        }
        if (existsByEmail(createDto.getEmail())) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "邮箱已被使用");
        }
        if (existsByMobile(createDto.getMobile())) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "手机号已被使用");
        }
        LocalDateTime now = LocalDateTime.now();
        User user = converter.convert(createDto, User.class);
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        this.save(user);
        // 初始化用户资料
        userProfileService.initProfile(
                user.getId(),
                createDto.getNickname(),
                createDto.getAvatar()
        );
        userSecurityService.initSecurity(
                user.getId(),
                createDto.getPassword()
        );
        resetUserCache(user);
        return user.getId();
    }

    @Override
    public UserVo getUserById(Long userId) {
        String cacheKey = UserCacheKeys.userInfoKey(userId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (UserVo) value;
        }
        User user = this.getById(userId);
        UserVo userVo = converter.convert(user, UserVo.class);
        redisTemplate.opsForValue().set(cacheKey, userVo, cacheTtl, TimeUnit.SECONDS);
        return userVo;
    }

    @Override
    public UserVo getUserByUsername(String username) {
        String cacheKey = UserCacheKeys.userInfoKey(username);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (UserVo) value;
        }
        User user = this.queryChain().eq(User::getUsername, username).one();
        return converter.convert(user, UserVo.class);
    }

    @Override
    public UserVo getUserByEmail(String email) {
        String cacheKey = UserCacheKeys.userInfoKey(email);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (UserVo) value;
        }
        User user = this.queryChain().eq(User::getEmail, email).one();
        return converter.convert(user, UserVo.class);
    }

    @Override
    public UserVo getUserByMobile(String phone) {
        String cacheKey = UserCacheKeys.userInfoKey(phone);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return (UserVo) value;
        }
        User user = this.queryChain().eq(User::getMobile, phone).one();
        return converter.convert(user, UserVo.class);
    }

    @Override
    public List<UserVo> batchGetUserByIds(List<Long> userIds) {
        if (CollUtil.isEmpty(userIds)) {
            return List.of();
        }
        return new ArrayList<>(mapUserByIds(userIds).values());
    }

    public Map<Long, UserVo> mapUserByIds(Collection<Long> userIds) {
        if (CollUtil.isEmpty(userIds)) {
            return Collections.emptyMap();
        }

        List<Long> distinctIds = userIds.stream()
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        if (CollUtil.isEmpty(distinctIds)) {
            return Collections.emptyMap();
        }
        Map<Long, UserVo> result = new LinkedHashMap<>();
        List<Long> missIds = new ArrayList<>();

        for (Long userId : distinctIds) {
            String cacheKey = UserCacheKeys.userInfoKey(userId);
            Object value = redisTemplate.opsForValue().get(cacheKey);
            if (value == null) {
                missIds.add(userId);
            } else {
                result.put(userId, (UserVo) value);
            }
        }

        if (CollUtil.isNotEmpty(missIds)) {
            List<User> users = this.listByIds(missIds);
            users.forEach(user -> {
                UserVo userVo = converter.convert(user, UserVo.class);
                result.put(user.getId(), userVo);
                String cacheKey = UserCacheKeys.userInfoKey(user.getId());
                redisTemplate.opsForValue().set(cacheKey, userVo, cacheTtl, TimeUnit.SECONDS);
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
    public PageResult<UserVo> pageUsers(UserPageQueryDto queryDto) {
        Page<User> userPage = new Page<>(queryDto.getPage(), queryDto.getPageSize());
        QueryWrapper queryWrapper = QueryWrapper.create()
                .eq(User::getId, queryDto.getUserId(), queryDto.getUserId() != null)
                .eq(User::getUsername, queryDto.getUsername(), StrUtil.isNotEmpty(queryDto.getUsername()))
                .eq(User::getEmail, queryDto.getEmail(), StrUtil.isNotEmpty(queryDto.getEmail()))
                .eq(User::getMobile, queryDto.getMobile(), StrUtil.isNotEmpty(queryDto.getMobile()))
                .eq(User::getStatus, queryDto.getStatus(), queryDto.getStatus() != null)
                .eq(User::getRegisterSource, queryDto.getRegisterSource(), StrUtil.isNotEmpty(queryDto.getRegisterSource()));
        if (queryDto.getCreatedAtStart() != null && queryDto.getCreatedAtEnd() != null) {
            queryWrapper.between(User::getCreatedAt, queryDto.getCreatedAtStart(), queryDto.getCreatedAtEnd());
        } else if (queryDto.getCreatedAtStart() != null) {
            queryWrapper.ge(User::getCreatedAt, queryDto.getCreatedAtStart());
        } else if (queryDto.getCreatedAtEnd() != null) {
            queryWrapper.le(User::getCreatedAt, queryDto.getCreatedAtEnd());
        }
        Page<User> page = this.page(userPage, queryWrapper);
        List<UserVo> list = page.getRecords().stream()
                .map(user -> converter.convert(user, UserVo.class))
                .toList();
        return PageResult.<UserVo>builder()
                .page(page.getPageNumber())
                .pageSize(page.getPageSize())
                .total(page.getTotalRow())
                .totalPage(page.getTotalPage())
                .list(list)
                .build();
    }

    @Override
    public Boolean existsByUsername(String username) {
        String cacheKey = UserCacheKeys.existsUsernameKey(username);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return Boolean.parseBoolean(value.toString());
        }
        boolean exists = this.queryChain()
                .eq(User::getUsername, username)
                .exists();
        redisTemplate.opsForValue().set(cacheKey, exists, cacheTtl, TimeUnit.SECONDS);
        return exists;
    }

    @Override
    public Boolean existsByEmail(String email) {
        String cacheKey = UserCacheKeys.existsEmailKey(email);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return Boolean.parseBoolean(value.toString());
        }
        boolean exists = this.queryChain()
                .eq(User::getEmail, email)
                .exists();
        redisTemplate.opsForValue().set(cacheKey, exists, cacheTtl, TimeUnit.SECONDS);
        return exists;
    }

    @Override
    public Boolean existsByMobile(String mobile) {
        String cacheKey = UserCacheKeys.existsMobileKey(mobile);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            return Boolean.parseBoolean(value.toString());
        }
        boolean exists = this.queryChain()
                .eq(User::getMobile, mobile)
                .exists();
        redisTemplate.opsForValue().set(cacheKey, exists, cacheTtl, TimeUnit.SECONDS);
        return exists;
    }

    @Override
    public Boolean checkUserNormal(Long userId) {
        return getUserById(userId) == null;
    }

    @Override
    public void updateLastLoginInfo(Long userId, String loginIp) {
        LocalDateTime now = LocalDateTime.now();
        this.updateChain()
                .set(User::getLastLoginIp, loginIp)
                .set(User::getLastLoginAt, now)
                .set(User::getUpdatedAt, now)
                .eq(User::getId, userId)
                .update();
        this.deleteUserCache(userId);
    }

    @Override
    public void updateUserStatus(Long userId, UserStatus status) {
        this.updateChain()
                .set(User::getStatus, status)
                .set(User::getUpdatedAt, LocalDateTime.now())
                .eq(User::getId, userId)
                .update();
        this.deleteUserCache(userId);
    }

    private void deleteUserCache(Long userId) {
        redisTemplate.delete(List.of(
                UserCacheKeys.userInfoKey(userId),
                UserCacheKeys.userInteractiveKey(userId)
        ));
    }

    private void resetUserCache(User user) {
        List<String> keys = new ArrayList<>();
        Optional.ofNullable(user.getUsername())
                .filter(StrUtil::isNotEmpty)
                .ifPresent(username -> keys.add(UserCacheKeys.existsUsernameKey(username)));
        Optional.ofNullable(user.getEmail())
                .filter(StrUtil::isNotEmpty)
                .ifPresent(email -> keys.add(UserCacheKeys.existsUsernameKey(email)));
        Optional.ofNullable(user.getMobile())
                .filter(StrUtil::isNotEmpty)
                .ifPresent(mobile -> keys.add(UserCacheKeys.existsUsernameKey(mobile)));
        redisTemplate.delete(keys);
    }

    @Override
    public void updateUserEmail(Long userId, String email) {
        this.updateChain()
                .set(User::getEmail, email)
                .set(User::getUpdatedAt, LocalDateTime.now())
                .eq(User::getId, userId)
                .update();
        this.deleteUserCache(userId);
    }

    @Override
    public void updateUserMobile(Long userId, String mobile) {
        this.updateChain()
                .set(User::getMobile, mobile)
                .set(User::getUpdatedAt, LocalDateTime.now())
                .eq(User::getId, userId)
                .update();
        this.deleteUserCache(userId);
    }

    @Override
    public void bindEmail(Long userId, String email) {

    }

    @Override
    public void unbindEmail(Long userId) {

    }

    @Override
    public void bindMobile(Long userId, String mobile) {

    }

    @Override
    public void unbindMobile(Long userId) {

    }
}
