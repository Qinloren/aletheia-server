package com.zeeyeh.aletheia.common.core.generator;


import cn.hutool.core.util.StrUtil;
import com.zeeyeh.aletheia.common.core.entity.TokenPair;
import com.zeeyeh.aletheia.common.core.enums.TokenType;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.regex.Pattern;

/**
 * Token生成器
 * @author qinloren
 */
public class TokenGenerator {
    public static final String ACCESS_TOKEN_PREFIX = "atk-";
    public static final String REFRESH_TOKEN_PREFIX = "rtk-";

    private static final int ACCESS_TOKEN_RANDOM_BYTES = 32;
    private static final int REFRESH_TOKEN_RANDOM_BYTES = 64;

    public static final int ACCESS_TOKEN_BODY_LENGTH = encodedLengthWithoutPadding(ACCESS_TOKEN_RANDOM_BYTES);
    public static final int REFRESH_TOKEN_BODY_LENGTH = encodedLengthWithoutPadding(REFRESH_TOKEN_RANDOM_BYTES);

    private static final Pattern BASE64_URL_PATTERN = Pattern.compile("^[A-Za-z0-9_-]+$");
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final Base64.Encoder BASE_URL_ENCODER = Base64.getUrlEncoder().withoutPadding();
    private static final Base64.Decoder BASE_URL_DECODER = Base64.getUrlDecoder();
    private static final String HMAC_ALGORITHM = "HmacSHA256";
    private final byte[] hmacSecretBytes;


    public TokenGenerator(String secret) {
        this.hmacSecretBytes = secret.getBytes();
    }

    /**
     * 生成访问令牌
     * @return 访问令牌
     */
    public String generateAccessToken() {
        return ACCESS_TOKEN_PREFIX + randomTokenBody(ACCESS_TOKEN_RANDOM_BYTES);
    }

    /**
     * 生成刷新令牌
     * @return 刷新令牌
     */
    public String generateRefreshToken() {
        return REFRESH_TOKEN_PREFIX + randomTokenBody(REFRESH_TOKEN_RANDOM_BYTES);
    }

    /**
     * 生成令牌对
     * @return 令牌对
     */
    public TokenPair generateTokenPair() {
        byte[] seed = new byte[REFRESH_TOKEN_RANDOM_BYTES];
        SECURE_RANDOM.nextBytes(seed);
        byte[] derived = hmacSha256(seed, hmacSecretBytes);
        byte[] accessBytes = new byte[ACCESS_TOKEN_RANDOM_BYTES];
        System.arraycopy(derived, 0, accessBytes, 0, ACCESS_TOKEN_RANDOM_BYTES);
        String accessToken = ACCESS_TOKEN_PREFIX + BASE_URL_ENCODER.encodeToString(accessBytes);
        String refreshToken = REFRESH_TOKEN_PREFIX + BASE_URL_ENCODER.encodeToString(seed);
        return new TokenPair(accessToken, refreshToken);
    }

    /**
     * 判断令牌对是否匹配
     * @param accessToken 访问令牌
     * @param refreshToken 刷新令牌
     * @return 是否匹配
     */
    public boolean isTokenPairMatched(String accessToken, String refreshToken) {
        if (StrUtil.isBlank(accessToken) || StrUtil.isBlank(refreshToken)) {
            return false;
        }
        if (!isAccessTokenFormatValid(accessToken) || !isRefreshTokenFormatValid(refreshToken)) {
            return false;
        }
        try {
            byte[] seed = BASE_URL_DECODER.decode(refreshToken.substring(REFRESH_TOKEN_PREFIX.length()));
            byte[] expectedAccessBody = BASE_URL_DECODER.decode(accessToken.substring(ACCESS_TOKEN_PREFIX.length()));
            byte[] computed = hmacSha256(seed, hmacSecretBytes);
            for (int i = 0; i < ACCESS_TOKEN_RANDOM_BYTES; i++) {
                if (computed[i] != expectedAccessBody[i]) {
                    return false;
                }
            }
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * 判断访问令牌格式是否有效
     * @param token 令牌
     * @return 是否有效
     */
    public boolean isAccessTokenFormatValid(String token) {
        return isTokenFormatValid(token, TokenType.ACCESS);
    }

    /**
     * 判断刷新令牌格式是否有效
     * @param token 令牌
     * @return 是否有效
     */
    public boolean isRefreshTokenFormatValid(String token) {
        return isTokenFormatValid(token, TokenType.REFRESH);
    }

    /**
     * 判断令牌格式是否有效
     * @param token 令牌
     * @param tokenType 令牌类型
     * @return 是否有效
     */
    public boolean isTokenFormatValid(String token, TokenType tokenType) {
        if (StrUtil.isBlank(token) || tokenType == null) {
            return false;
        }
        if (!token.startsWith(tokenType.getPrefix())) {
            return false;
        }
        String body = token.substring(tokenType.getPrefix().length());
        return body.length() == tokenType.getBodyLength() && BASE64_URL_PATTERN.matcher(body).matches();
    }

    /**
     * 解析令牌类型
     * @param token 令牌
     * @return 令牌类型
     */
    public TokenType resolveTokenType(String token) {
        if (StrUtil.isBlank(token)) {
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
     * 生成令牌体
     * @param byteLength 字节长度
     * @return 令牌体
     */
    private String randomTokenBody(int byteLength) {
        byte[] bytes = new byte[byteLength];
        SECURE_RANDOM.nextBytes(bytes);
        return BASE_URL_ENCODER.encodeToString(bytes);
    }

    /**
     * 计算Base64 URL编码的长度（无填充）
     * @param byteLength 字节长度
     * @return 编码长度
     */
    private static int encodedLengthWithoutPadding(int byteLength) {
        int fullGroups = byteLength / 3;
        int remainder = byteLength % 3;
        int length = fullGroups * 4;
        if (remainder == 1) {
            length += 2;
        } else if (remainder == 2) {
            length += 3;
        }
        return length;
    }

    /**
     * 计算HMAC-SHA256
     * @param data 数据
     * @param key 密钥
     * @return HMAC-SHA256结果
     */
    private static byte[] hmacSha256(byte[] data, byte[] key) {
        try {
            Mac mac = Mac.getInstance(HMAC_ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(key, HMAC_ALGORITHM);
            mac.init(keySpec);
            return mac.doFinal(data);
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            throw new RuntimeException("HMAC init failed", e);
        }
    }
}