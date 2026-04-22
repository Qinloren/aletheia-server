package com.zeeyeh.aletheia.config.service;


import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.model.dto.ConfigCreateDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigPageQueryDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigUpdateDto;
import com.zeeyeh.aletheia.config.model.entity.Config;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import com.zeeyeh.aletheia.config.model.vo.ConfigVo;

import java.util.Collection;
import java.util.Map;

/**
 * 配置项表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface ConfigService extends IService<Config> {

    /**
     * 创建配置
     * @param createDto 配置创建参数
     * @return 配置Id
     */
    Long createConfig(ConfigCreateDto createDto);

    /**
     * 更新配置信息
     * @param updateDto 配置更改数据
     */
    void updateConfig(ConfigUpdateDto updateDto);

    /**
     * 更新配置状态
     * @param configId 配置Id
     * @param flag 状态标签
     */
    void updateConfigStatus(Long configId, FlagEnums flag);

    /**
     * 删除配置
     * @param configId 配置Id
     */
    void deleteGroup(Long configId);

    /**
     * 查询配置详情
     * @param configId 配置Id
     * @return 配置详情
     */
    ConfigVo detailById(Long configId);

    /**
     * 查询配置详情
     * @param key 配置 key
     * @return 配置详情
     */
    ConfigVo detailByKey(String key);

    /**
     * 批量查询配置key分组详情
     * @param keys key列表
     * @return 查询结果
     */
    Map<String, ConfigVo> batchGetByKeys(Collection<String> keys);

    /**
     * 分页查询配置
     * @param queryDto 分页查询参数
     * @return 查询结果
     */
    PageResult<ConfigVo> pages(ConfigPageQueryDto queryDto);
}
