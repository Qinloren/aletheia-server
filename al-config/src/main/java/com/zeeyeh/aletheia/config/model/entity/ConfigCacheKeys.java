package com.zeeyeh.aletheia.config.model.entity;

/**
 * 配置缓存key构建器
 */
public interface ConfigCacheKeys {
    String CONFIG_GROUP_ID = "config:id:";
    String CONFIG_GROUP_KEY = "config:key:";

    static String configIdKey(Long groupId) {
        return CONFIG_GROUP_ID + groupId;
    }

    static String configKeyKey(String key) {
        return CONFIG_GROUP_KEY + key;
    }
}
