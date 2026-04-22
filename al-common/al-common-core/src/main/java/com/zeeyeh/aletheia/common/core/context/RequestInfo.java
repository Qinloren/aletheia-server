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
     * 客户端ip
     */
    private String ip;

    /**
     * 客户端平台
     */
    private String platform;
}
