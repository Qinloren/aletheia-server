package com.zeeyeh.aletheia.config.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.mybatisflex.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 标记枚举
 */
@Getter
@AllArgsConstructor
public enum FlagEnums {
    NO(0, "否"),
    YES(1, "是"),
    ;

    @EnumValue
    @JsonValue
    private final int value;
    private final String message;

    @JsonCreator
    public static FlagEnums fromValue(int value) {
        for (FlagEnums flagEnums : values()) {
            if (flagEnums.value == value) {
                return flagEnums;
            }
        }
        throw new IllegalArgumentException("Invalid value: " + value);
    }
}
