package com.zeeyeh.aletheia.config.model.entity;

/**
 * 配置分组缓存key构建器
 */
public interface ConfigGroupCacheKeys {
    String CONFIG_GROUP_ID = "config:group:id:";
    String CONFIG_GROUP_KEY = "config:group:key:";

    static String groupIdKey(Long groupId) {
        return CONFIG_GROUP_ID + groupId;
    }

    static String groupKeyKey(String key) {
        return CONFIG_GROUP_KEY + key;
    }
}
