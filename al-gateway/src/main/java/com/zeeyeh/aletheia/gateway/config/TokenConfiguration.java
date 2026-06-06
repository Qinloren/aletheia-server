package com.zeeyeh.aletheia.gateway.config;

import com.zeeyeh.aletheia.common.core.generator.TokenGenerator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RefreshScope
public class TokenConfiguration {

    @Value("${aletheia.token.secret}")
    private String secret;

    @Bean
    public TokenGenerator tokenGenerator() {
        return new TokenGenerator(secret);
    }
}
