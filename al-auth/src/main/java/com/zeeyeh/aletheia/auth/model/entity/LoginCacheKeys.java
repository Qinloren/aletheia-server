package com.zeeyeh.aletheia.auth.model.entity;

public interface LoginCacheKeys {
    String ACCESS_TOKEN = "token:access:";
    String REFRESH_TOKEN = "token:refresh:";
    String USER_TOKEN = "token:user:";
    String CODE_TOKEN = "code:";
    String CODE_RATE_TOKEN = "code:rate:";
    String EMAIL_CONFIRM_TOKEN = "email:verify:confirm:";

    static String accessTokenKey(String accessToken) {
        return ACCESS_TOKEN + accessToken;
    }

    static String refreshTokenKey(String refreshToken) {
        return REFRESH_TOKEN + refreshToken;
    }

    static String userTokenKey(Long userId) {
        return USER_TOKEN + userId;
    }

    static String codeTokenKey(String channel, String receiver) {
        return CODE_TOKEN + channel + ":" + receiver;
    }

    static String codeRateTokenKey(String channel, String receiver) {
        return CODE_RATE_TOKEN + channel + ":" + receiver;
    }

    static String emailConfirmTokenKey(String token) {
        return EMAIL_CONFIRM_TOKEN + token;
    }
}
