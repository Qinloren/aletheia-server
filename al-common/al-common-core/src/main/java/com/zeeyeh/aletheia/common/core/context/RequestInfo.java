package com.zeeyeh.aletheia.common.core.context;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 请求信息实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestInfo {

    /**
     * 链路Id
     */
    private String traceId;

    /**
     * 用户Id
     */
    private Long userId;

    /**
     * 请求Id
     */
    private String requestId;

    /**
     * 用户Token
     */
    private String token;

    /**
     * 请求IP
     */
    private String ip;

    /**
     * 设备Id
     */
    private String deviceId;

    /**
     * 客户端类型
     */
    private Integer clientType;

    /**
     * 客户端版本
     */
    private String clientVersion;

    /**
     * 浏览器名称
     */
    private String browserName;

    /**
     * 浏览器语言
     */
    private String browserLanguage;

    /**
     * 浏览器版本
     */
    private String browserVersion;

    /**
     * 浏览器平台
     */
    private String browserPlatform;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 设备版本
     */
    private String deviceVersion;

    /**
     * CPU核心数
     */
    private Integer cpuCoreNum;

    /**
     * 设备内存
     */
    private Integer deviceMemory;

    /**
     * 请求地理位置
     */
    private String location;
}
