package com.zeeyeh.aletheia.notice;

import com.alibaba.druid.spring.boot4.autoconfigure.DruidDataSourceAutoConfigure;
import com.zeeyeh.aletheia.common.db.annotations.EnableNacosRedisConfig;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication(scanBasePackages = {
        "com.zeeyeh.aletheia.notice",
        "com.zeeyeh.aletheia.common",
}, exclude = {
        DruidDataSourceAutoConfigure.class,
})
@EnableFeignClients
@EnableDiscoveryClient
@EnableNacosRedisConfig
@MapperScan("com.zeeyeh.aletheia.notice.mapper")
public class NoticeApplication {
    public static void main(String[] args) {
        SpringApplication.run(NoticeApplication.class, args);
    }
}
