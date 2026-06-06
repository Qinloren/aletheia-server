package com.zeeyeh.aletheia.common.core.utils;

import cn.hutool.core.codec.Base64;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.bouncycastle.crypto.generators.Argon2BytesGenerator;
import org.bouncycastle.crypto.params.Argon2Parameters;

import java.security.MessageDigest;
import java.security.SecureRandom;

/**
 * 密码工具类
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PasswordUtil {
    private int saltLength;
    private int bufferLength;
    private int parallelism;
    private int memory;
    private int iterations;

    /**
     * 密码加密
     * @param password 明文密码
     * @return 加密后的密码
     */
    public String encode(String password) {
        byte[] salt = new byte[this.getSaltLength()];
        new SecureRandom().nextBytes(salt);
        byte[] buffer = new byte[this.getBufferLength()];
        Argon2Parameters parameters = new Argon2Parameters.Builder(Argon2Parameters.ARGON2_id)
                .withVersion(Argon2Parameters.ARGON2_VERSION_13)
                .withIterations(this.getIterations())
                .withMemoryPowOfTwo(this.getMemory())
                .withParallelism(this.getParallelism())
                .withSalt(salt)
                .build();
        Argon2BytesGenerator generator = new Argon2BytesGenerator();
        generator.init(parameters);
        generator.generateBytes(password.toCharArray(), buffer);
        return String.format("$1596$%d$%d,%d,%d$%s$%s",
                Argon2Parameters.ARGON2_VERSION_13,
                (1 << this.getMemory()),
                this.getIterations(),
                this.getParallelism(),
                Base64.encode(salt),
                Base64.encode(buffer));
    }

    /**
     * 验证密码
     * @param password 明文密码
     * @param encodedPassword 加密后的密码
     * @return 匹配结果
     */
    public boolean matches(String password, String encodedPassword) {
        String[] parts = encodedPassword.split("\\$");
        if (parts.length < 6) {
            return false;
        }
        int memory = Integer.parseInt(parts[1]);
        int iterations = Integer.parseInt(parts[2]);
        int parallelism = Integer.parseInt(parts[3]);
        byte[] salt = Base64.decode(parts[4]);
        byte[] originalBuffer = Base64.decode(parts[5]);
        Argon2Parameters parameters = new Argon2Parameters.Builder(Argon2Parameters.ARGON2_id)
                .withVersion(Argon2Parameters.ARGON2_VERSION_13)
                .withIterations(iterations)
                .withMemoryAsKB(memory)
                .withParallelism(parallelism)
                .withSalt(salt)
                .build();
        Argon2BytesGenerator generator = new Argon2BytesGenerator();
        generator.init(parameters);
        byte[] buffer = new byte[originalBuffer.length];
        generator.generateBytes(password.toCharArray(), buffer);
        return MessageDigest.isEqual(originalBuffer, buffer);
    }
}
