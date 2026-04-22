package com.zeeyeh.aletheia.config.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.update.UpdateWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.config.mapper.ConfigVersionMapper;
import com.zeeyeh.aletheia.config.model.entity.ConfigVersion;
import com.zeeyeh.aletheia.config.service.ConfigVersionService;
import org.apache.seata.spring.annotation.GlobalTransactional;
import org.springframework.stereotype.Service;

/**
 * 配置版本表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class ConfigVersionServiceImpl extends ServiceImpl<ConfigVersionMapper, ConfigVersion> implements ConfigVersionService {

    @Override
    @GlobalTransactional(name = "allocate-next-version", rollbackFor = Exception.class)
    public Integer allocateNextVersion(Long configId) {
        ConfigVersion version = this.queryChain()
                .eq(ConfigVersion::getConfigId, configId)
                .forUpdate()
                .one();
        if (version == null) {
            this.save(new ConfigVersion(configId, 1));
            return 1;
        }
        int nextVersion = version.getVersion() + 1;
        version.setVersion(nextVersion);
        this.update(version, QueryWrapper.create()
                .eq(ConfigVersion::getConfigId, configId));
        return nextVersion;
    }

    @Override
    public Integer getLatestVersion(Long configId) {
        ConfigVersion version = this.getById(configId);
        return version == null ? null : version.getVersion();
    }
}
