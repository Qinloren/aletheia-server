package com.zeeyeh.aletheia.auth.model.entity;

/**
 * 角色缓存key构建器
 */
public interface UserRoleCacheKeys {
    String ROLE = "user:roles:";

    static String roleKey(Long userId) {
        return ROLE + userId;
    }
}
