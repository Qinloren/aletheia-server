package com.zeeyeh.aletheia.auth.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.auth.mapper.UserRoleMapper;
import com.zeeyeh.aletheia.auth.model.entity.UserRole;
import com.zeeyeh.aletheia.auth.model.entity.UserRoleCacheKeys;
import com.zeeyeh.aletheia.auth.service.UserRoleService;
import org.apache.seata.spring.annotation.GlobalTransactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements UserRoleService {


    private final RedisTemplate<String, Object> redisTemplate;
    private final UserRoleMapper userRoleMapper;

    @Value("${aletheia.redis.ttl:30}")
    private Long cacheTtl;

    public UserRoleServiceImpl(RedisTemplate<String, Object> redisTemplate, UserRoleMapper userRoleMapper) {
        this.redisTemplate = redisTemplate;
        this.userRoleMapper = userRoleMapper;
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void bindRole(Long userId, Long roleId) {
        UserRole userRole = UserRole.builder()
                .roleId(roleId)
                .userId(userId)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        this.save(userRole);
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                redisTemplate.delete(UserRoleCacheKeys.roleKey(userId));
            }
        });
    }

    @Override
    @GlobalTransactional(rollbackFor = Exception.class)
    public void unbindRole(Long userId, Long roleId) {
        userRoleMapper.deleteByQuery(this.query()
                .eq(UserRole::getUserId, userId)
                .eq(UserRole::getRoleId, roleId));
        TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
            @Override
            public void afterCommit() {
                redisTemplate.delete(UserRoleCacheKeys.roleKey(userId));
            }
        });
    }

    @Override
    public Set<Long> getRoles(Long userId) {
        String cacheKey = UserRoleCacheKeys.roleKey(userId);
        Set<Object> roles = redisTemplate.opsForSet().members(cacheKey);
        if (roles != null && !roles.isEmpty()) {
            return roles.stream()
                    .map(value -> Long.valueOf(value.toString()))
                    .collect(Collectors.toSet());
        }
        List<UserRole> list = this.queryChain()
                .eq(UserRole::getUserId, userId)
                .list();
        Set<Long> roleIds = list.stream()
                .map(UserRole::getRoleId)
                .collect(Collectors.toSet());
        if (!roleIds.isEmpty()) {
            redisTemplate.opsForSet()
                    .add(cacheKey, roleIds.toArray());
            redisTemplate.expire(cacheKey, cacheTtl, TimeUnit.SECONDS);
        }
        return roleIds;
    }

    @Override
    public boolean hasRole(Long userId, Long roleId) {
        String cacheKey = UserRoleCacheKeys.roleKey(userId);
        Boolean member = redisTemplate.opsForSet().isMember(cacheKey, roleId);
        if (Boolean.TRUE.equals(member)) {
            return true;
        }

        return getRoles(userId).contains(roleId);
    }
}
