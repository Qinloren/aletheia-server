package com.zeeyeh.aletheia.common.web.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 设备指纹
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeviceFingerprint {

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
     * CPU核心数
     */
    private Integer cpuCoreNum;

    /**
     * 设备内存
     */
    private Integer deviceMemory;
}
