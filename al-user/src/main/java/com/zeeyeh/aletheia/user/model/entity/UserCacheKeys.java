package com.zeeyeh.aletheia.user.model.entity;

/**
 * 用户缓存key构建器
 */
public interface UserCacheKeys {
    String USER_INFO = "user:info:";
    String USER_PROFILE = "user:profile:";
    String USER_SECURITY = "user:security:";
    String USER_INTERACTIVE = "user:interactive";
    String USER_LOCKED = "user:locked:";

    String EXISTS_USERNAME = "user:exists:email:";
    String EXISTS_EMAIL = "user:exists:email:";
    String EXISTS_MOBILE = "user:exists:mobile:";
    String LOGIN_FAIL = "user:login:fail:";

    String VERIFY_CODE_KEY = "user:verify:code:";

    String FOLLOWING_KEY = "user:following:";
    String FOLLOWERS_KEY = "user:followers:";

    String FOLLOW_LOCK_KEY = "user:follow:lock:";

    static String userInfoKey(Long userId) {
        return USER_INFO + "id:" + userId;
    }

    static String userInfoKey(String key) {
        return USER_INFO + "key:" + key;
    }

    static String userProfileKey(Long userId) {
        return USER_PROFILE + userId;
    }

    static String userSecurityKey(Long userId) {
        return USER_SECURITY + userId;
    }

    static String userInteractiveKey(Long userId) {
        return USER_INTERACTIVE + userId;
    }

    static String userLockedKey(Long userId) {
        return USER_LOCKED + userId;
    }

    static String existsUsernameKey(String username) {
        return EXISTS_USERNAME + username;
    }

    static String existsEmailKey(String email) {
        return EXISTS_EMAIL + email;
    }

    static String existsMobileKey(String mobile) {
        return EXISTS_MOBILE + mobile;
    }

    static String loginFailKey(Long userId) {
        return LOGIN_FAIL + userId;
    }

    static String loginFailAllKey() {
        return LOGIN_FAIL + "*";
    }

    static String userVerifyCodeKey(Long userId) {
        return VERIFY_CODE_KEY + userId;
    }

    static String followingKey(Long userId) {
        return FOLLOWING_KEY + userId;
    }

    static String followersKey(Long userId) {
        return FOLLOWERS_KEY + userId;
    }

    static String followLockKey(Long userId, Long targetUserId) {
        return FOLLOW_LOCK_KEY + userId + ":" + targetUserId;
    }
}
