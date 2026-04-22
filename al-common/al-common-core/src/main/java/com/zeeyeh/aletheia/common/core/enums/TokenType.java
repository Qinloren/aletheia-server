package com.zeeyeh.aletheia.common.core.enums;

import com.zeeyeh.aletheia.common.core.generator.TokenGenerator;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Token类型
 */
@Getter
@AllArgsConstructor
public enum TokenType {
    ACCESS(TokenGenerator.ACCESS_TOKEN_PREFIX, TokenGenerator.ACCESS_TOKEN_BODY_LENGTH),
    REFRESH(TokenGenerator.REFRESH_TOKEN_PREFIX, TokenGenerator.REFRESH_TOKEN_BODY_LENGTH);
    private final String prefix;
    private final int bodyLength;
}
