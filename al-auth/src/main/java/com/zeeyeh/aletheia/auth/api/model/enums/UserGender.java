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
public enum UserGender {
    UNKNOWN(0, "未知"),
    MALE(1, "男"),
    FEMALE(2, "女"),
    ;

    @EnumValue
    @JsonValue
    private final int code;
    private final String message;

    @JsonCreator
    public static UserGender of(int code) {
        for (UserGender userGender : UserGender.values()) {
            if (userGender.code == code) {
                return userGender;
            }
        }
        throw new IllegalArgumentException("Invalid UserGender code: " + code);
    }
}
