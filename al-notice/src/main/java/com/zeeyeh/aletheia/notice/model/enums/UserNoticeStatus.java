package com.zeeyeh.aletheia.notice.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.mybatisflex.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 用户消息状态枚举
 */
@Getter
@AllArgsConstructor
public enum UserNoticeStatus {
    UNREAD(0, "未读"),
    READ(1, "已读"),
    ;
    @EnumValue
    @JsonValue
    private final int code;
    private final String message;

    @JsonCreator
    public static UserNoticeStatus of(int code) {
        for (UserNoticeStatus status : UserNoticeStatus.values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid NoticeStatus code: " + code);
    }
}
