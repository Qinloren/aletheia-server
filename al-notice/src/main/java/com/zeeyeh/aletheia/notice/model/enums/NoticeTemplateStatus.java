package com.zeeyeh.aletheia.notice.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.mybatisflex.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 通知模版状态枚举
 */
@Getter
@AllArgsConstructor
public enum NoticeTemplateStatus {
    PENDING(0, "禁用"),
    SENT(1, "启用"),
    ;
    @EnumValue
    @JsonValue
    private final int code;
    private final String message;

    @JsonCreator
    public static NoticeTemplateStatus of(int code) {
        for (NoticeTemplateStatus status : NoticeTemplateStatus.values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid NoticeStatus code: " + code);
    }
}
