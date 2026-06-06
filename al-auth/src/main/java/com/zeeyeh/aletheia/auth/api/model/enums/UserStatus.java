package com.zeeyeh.aletheia.auth.api.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.mybatisflex.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户性别枚举
 */
@Getter
@AllArgsConstructor
public enum UserStatus {
    DISABLE(0, "禁用"),
    ENABLE(1, "正常"),
    FROZEN(2, "冻结"),
    CANCEL(3, "注销")
    ;

    @EnumValue
    @JsonValue
    private final int code;
    private final String message;

    @JsonCreator
    public static UserStatus of(int code) {
        for (UserStatus userGender : UserStatus.values()) {
            if (userGender.code == code) {
                return userGender;
            }
        }
        throw new IllegalArgumentException("Invalid UserGender code: " + code);
    }
}
