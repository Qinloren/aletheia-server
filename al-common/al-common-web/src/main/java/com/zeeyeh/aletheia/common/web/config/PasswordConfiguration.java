package com.zeeyeh.aletheia.common.web.config;

import com.zeeyeh.aletheia.common.core.utils.PasswordUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 密码配置类
 */
@Configuration
public class PasswordConfiguration {

    @Value("${aletheia.security.length.sate:16}")
    private int saltLength;

    @Value("${aletheia.security.length.buffer:32}")
    private int bufferLength;

    @Value("${aletheia.security.parallelism:1}")
    private int parallelism;

    @Value("${aletheia.security.memory:16}")
    private int memory;

    @Value("${aletheia.security.iterations:3}")
    private int iterations;

    /**
     * 密码工具类定义为bean
     * @return 密码工具类
     */
    @Bean
    public PasswordUtil passwordUtil() {
        return new PasswordUtil(
                saltLength,
                bufferLength,
                parallelism,
                memory,
                iterations
        );
    }
}
