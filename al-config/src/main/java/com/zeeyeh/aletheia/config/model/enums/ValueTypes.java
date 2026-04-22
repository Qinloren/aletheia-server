package com.zeeyeh.aletheia.config.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.mybatisflex.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 值类型枚举
 */
@Getter
@AllArgsConstructor
public enum ValueTypes {
    STRING(0, "字符串"),
    NUMBER(1, "数字"),
    BOOL(2, "布尔"),
    JSON(3, "json"),
    RICH_TEXT(4, "富文本"),
    ;

    @EnumValue
    @JsonValue
    private final int value;
    private final String message;

    @JsonCreator
    public static ValueTypes fromValue(int value) {
        for (ValueTypes valueType : values()) {
            if (valueType.value == value) {
                return valueType;
            }
        }
        throw new IllegalArgumentException("Invalid value: " + value);
    }
}
