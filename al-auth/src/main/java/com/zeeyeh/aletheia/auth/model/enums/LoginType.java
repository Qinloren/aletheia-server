package com.zeeyeh.aletheia.auth.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 登录类型
 */
@Getter
@RequiredArgsConstructor
public enum LoginType {
    PASSWORD(0, "密码登录"),
    SMS(1, "手机号登录"),
    EMAIL(2, "邮箱登录"),
    ;
    private final int code;
    private final String description;
}
