package com.zeeyeh.aletheia.common.core.constants;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 错误枚举
 */
@Getter
@AllArgsConstructor
public enum ErrorCode {
    UNKNOWN(-1, "未知错误"),
    PARAM_ERROR(1400, "参数错误"),
    SERVICE_ERROR(1500, "系统错误"),
    PERMISSION_ERROR(1600, "权限错误"),
    RESOURCE_ERROR(1700, "资源错误"),
    ;

    private final int code;
    private final String message;
}
