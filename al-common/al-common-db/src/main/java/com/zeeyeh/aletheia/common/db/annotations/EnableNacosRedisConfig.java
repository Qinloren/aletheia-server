package com.zeeyeh.aletheia.common.db.annotations;

import com.zeeyeh.aletheia.common.db.config.RedisFromNacosAutoConfiguration;
import org.springframework.context.annotation.Import;

import java.lang.annotation.*;

/**
 * 启用从nacos中加载redis配置
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Import(RedisFromNacosAutoConfiguration.class)
public @interface EnableNacosRedisConfig {
}
