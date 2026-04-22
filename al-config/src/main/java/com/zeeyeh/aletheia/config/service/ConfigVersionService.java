package com.zeeyeh.aletheia.config.service;

import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.config.model.entity.ConfigVersion;

/**
 * 配置版本表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface ConfigVersionService extends IService<ConfigVersion> {

    /**
     * 分配下一个版本号
     * @param configId 配置Id
     * @return 分配的版本号
     */
    Integer allocateNextVersion(Long configId);

    /**
     * 获取最新版本号，不存在返回null
     * @param configId 配置Id
     * @return 最新版本号
     */
    Integer getLatestVersion(Long configId);
}
