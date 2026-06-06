package com.zeeyeh.aletheia.notice.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.mybatisflex.annotation.EnumValue;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 通知状态枚举
 */
@Getter
@AllArgsConstructor
public enum NoticeStatus {
    PENDING(0, "待发送"),
    SENT(1, "发送成功"),
    FAILED(2, "发送失败"),
    ;
    @EnumValue
    @JsonValue
    private final int code;
    private final String message;

    @JsonCreator
    public static NoticeStatus of(int code) {
        for (NoticeStatus status : NoticeStatus.values()) {
            if (status.getCode() == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid NoticeStatus code: " + code);
    }
}
