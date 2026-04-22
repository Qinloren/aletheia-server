package com.zeeyeh.aletheia.config;

import com.alibaba.druid.spring.boot4.autoconfigure.DruidDataSourceAutoConfigure;
import com.zeeyeh.aletheia.common.db.annotations.EnableNacosRedisConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication(scanBasePackages = {
        "com.zeeyeh.aletheia.config",
        "com.zeeyeh.aletheia.common",
}, exclude = {
        DruidDataSourceAutoConfigure.class,
})
@EnableDiscoveryClient
@EnableNacosRedisConfig
@MapperScan("com.zeeyeh.aletheia.config.mapper")
public class ConfigApplication {
    public static void main(String[] args) {
        SpringApplication.run(ConfigApplication.class, args);
    }
}
