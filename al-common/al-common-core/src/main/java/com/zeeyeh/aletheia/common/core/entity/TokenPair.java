package com.zeeyeh.aletheia.common.core.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * token 对
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenPair {

    /**
     * 访问 token
     */
    private String accessToken;
    /**
     * 刷新 token
     */
    private String refreshToken;
}
