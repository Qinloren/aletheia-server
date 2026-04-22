package com.zeeyeh.aletheia.config.service;


import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupCreateDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupPageQueryDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupUpdateDto;
import com.zeeyeh.aletheia.config.model.entity.ConfigGroup;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import com.zeeyeh.aletheia.config.model.vo.ConfigGroupVo;

import java.util.Collection;
import java.util.Map;

/**
 * 配置分组表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface ConfigGroupService extends IService<ConfigGroup> {

    /**
     * 创建分组
     * @param createDto 分组创建数据
     * @return 分组Id
     */
    Long createGroup(ConfigGroupCreateDto createDto);

    /**
     * 更新分组信息
     * @param updateDto 分组更改数据
     */
    void updateGroup(ConfigGroupUpdateDto updateDto);

    /**
     * 更新分组状态
     * @param groupId 分组Id
     * @param flag 状态标签
     */
    void updateGroupStatus(Long groupId, FlagEnums flag);

    /**
     * 删除分组
     * @param groupId 分组Id
     */
    void deleteGroup(Long groupId);

    /**
     * 查询配置分组详情
     * @param groupId 分组Id
     * @return 分组详情
     */
    ConfigGroupVo detailById(Long groupId);

    /**
     * 查询配置分组详情
     * @param key 配置分组 key
     * @return 配置分组详情
     */
    ConfigGroupVo detailByKey(String key);

    /**
     * 批量查询配置key分组详情
     * @param keys key列表
     * @return 查询结果
     */
    Map<String, ConfigGroupVo> batchGetByKeys(Collection<String> keys);

    /**
     * 分页查询
     * @param queryDto 分页查询参数
     * @return 查询结果
     */
    PageResult<ConfigGroupVo> pages(ConfigGroupPageQueryDto queryDto);
}
