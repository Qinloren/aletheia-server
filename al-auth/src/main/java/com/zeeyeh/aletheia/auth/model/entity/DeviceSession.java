package com.zeeyeh.aletheia.auth.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户设备信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceSession {

    /**
     * 访问令牌
     */
    private String accessToken;

    /**
     * 刷新令牌
     */
    private String refreshToken;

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
     * 登录IP
     */
    private String loginIp;

    /**
     * 登录位置
     */
    private String loginLocation;

    /**
     * 登录时间
     */
    private Long loginTime;

    /**
     * 设备Id
     */
    private String deviceId;
}
