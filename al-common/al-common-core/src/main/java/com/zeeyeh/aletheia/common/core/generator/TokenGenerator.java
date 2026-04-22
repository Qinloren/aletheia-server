package com.zeeyeh.aletheia.common.core.generator;


import com.zeeyeh.aletheia.common.core.entity.TokenPair;
import com.zeeyeh.aletheia.common.core.enums.TokenType;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.regex.Pattern;

/**
 * Token生成器
 * @author qinloren
 */
public class TokenGenerator {

    /**
     * Access Token 前缀
     */
    public static final String ACCESS_TOKEN_PREFIX = "atk-";

    /**
     * Refresh Token 前缀
     */
    public static final String REFRESH_TOKEN_PREFIX = "rtk-";

    /**
     * Access Token 随机字节数
     */
    private static final int ACCESS_TOKEN_RANDOM_BYTES = 32;

    /**
     * Refresh Token 随机字节数
     */
    private static final int REFRESH_TOKEN_RANDOM_BYTES = 48;

    /**
     * Access Token 无填充 Base64 URL 编码长度
     */
    public static final int ACCESS_TOKEN_BODY_LENGTH = encodedLengthWithoutPadding(ACCESS_TOKEN_RANDOM_BYTES);

    /**
     * Refresh Token 无填充 Base64 URL 编码长度
     */
    public static final int REFRESH_TOKEN_BODY_LENGTH = encodedLengthWithoutPadding(REFRESH_TOKEN_RANDOM_BYTES);

    /**
     * Base64 URL 匹配模式
     */
    private static final Pattern BASE64_URL_PATTERN = Pattern.compile("^[A-Za-z0-9_-]+$");

    /**
     * 安全随机数生成器
     */
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    /**
     * Base64 URL 编码器
     */
    private static final Base64.Encoder BASE_URL_ENCODER = Base64.getUrlEncoder().withoutPadding();

    /**
     * 私有构造函数，防止实例化
     */
    private TokenGenerator() {
    }

    /**
     * 生成 Access Token
     * @return Access Token
     */
    public static String generateAccessToken() {
        return ACCESS_TOKEN_PREFIX + randomTokenBody(ACCESS_TOKEN_RANDOM_BYTES);
    }

    /**
     * 生成 Refresh Token
     * @return Refresh Token
     */
    public static String generateRefreshToken() {
        return REFRESH_TOKEN_PREFIX + randomTokenBody(REFRESH_TOKEN_RANDOM_BYTES);
    }

    /**
     * 生成 Token 对
     * @return Token 对
     */
    public static TokenPair generateTokenPair() {
        return new TokenPair(generateAccessToken(), generateRefreshToken());
    }

    /**
     * 是否为合法的 Access Token 格式
     * @param token token 字符串
     * @return 是否合法
     */
    public static boolean isAccessTokenFormatValid(String token) {
        return isTokenFormatValid(token, TokenType.ACCESS);
    }

    /**
     * 是否为合法的 Refresh Token 格式
     * @param token token 字符串
     * @return 是否合法
     */
    public static boolean isRefreshTokenFormatValid(String token) {
        return isTokenFormatValid(token, TokenType.REFRESH);
    }

    /**
     * Token 格式校验
     * @param token token 字符串
     * @param tokenType token 类型
     * @return 是否合法
     */
    public static boolean isTokenFormatValid(String token, TokenType tokenType) {
        if (token == null || token.isBlank() || tokenType == null) {
            return false;
        }
        final String prefix = tokenType.getPrefix();
        final int expectedBodyLength = tokenType.getBodyLength();
        if (!token.startsWith(prefix)) {
            return false;
        }
        String body = token.substring(prefix.length());
        if (body.length() != expectedBodyLength) {
            return false;
        }
        return BASE64_URL_PATTERN.matcher(body).matches();
    }

    /**
     * 提取 Token 类型
     * @param token token字符串
     * @return Token 类型
     */
    public static TokenType resolveTokenType(String token) {
        if (token == null || token.isBlank()) {
            return null;
        }
        if (token.startsWith(ACCESS_TOKEN_PREFIX)) {
            return TokenType.ACCESS;
        }
        if (token.startsWith(REFRESH_TOKEN_PREFIX)) {
            return TokenType.REFRESH;
        }
        return null;
    }

    /**
     * 生成随机 Token 主体
     * @param randomBytesLength 随机字节长度
     * @return Token 主体
     */
    private static String randomTokenBody(int randomBytesLength) {
        byte[] radomBytes = new byte[randomBytesLength];
        SECURE_RANDOM.nextBytes(radomBytes);
        return BASE_URL_ENCODER.encodeToString(radomBytes);
    }

    /**
     * 计算 Base64 URL 无填充长度
     * @param byteLength 字节长度
     * @return Base64 URL 无填充长度
     */
    private static int encodedLengthWithoutPadding(int byteLength) {
        int fullGroups = byteLength /3;
        int remainder = byteLength % 3;
        int length = fullGroups * 4;
        if (remainder == 1) {
            length += 2;
        } else if (remainder == 2) {
            length += 3;
        }
        return length;
    }
}