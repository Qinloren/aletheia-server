package com.zeeyeh.aletheia.config.controller;

import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupCreateDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupPageQueryDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupUpdateDto;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import com.zeeyeh.aletheia.config.model.vo.ConfigGroupVo;
import com.zeeyeh.aletheia.config.service.ConfigGroupService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.Map;

/**
 * 配置分组接口控制器
 */
@RestController
@RequestMapping("config/group")
public class ConfigGroupController {

    private final ConfigGroupService configGroupService;

    public ConfigGroupController(ConfigGroupService configGroupService) {
        this.configGroupService = configGroupService;
    }

    /**
     * 创建配置分组
     * @param createDto 创建参数
     * @return 配置分组Id
     */
    @PostMapping("create")
    public Long create(@RequestBody ConfigGroupCreateDto createDto) {
        return configGroupService.createGroup(createDto);
    }

    /**
     * 更新配置分组
     * @param updateDto 配置分组信息
     */
    @PostMapping("update")
    public void update(@RequestBody ConfigGroupUpdateDto updateDto) {
        configGroupService.updateGroup(updateDto);
    }

    /**
     * 更新配置分组状态
     * @param groupId 配置分组Id
     * @param flag 状态标记
     */
    @PostMapping("update/status")
    public void updateStatus(@RequestParam("groupId") Long groupId, @RequestParam("flag") FlagEnums flag) {
        configGroupService.updateGroupStatus(groupId, flag);
    }

    /**
     * 删除配置分组
     * @param groupId 配置分组Id
     */
    @PostMapping("delete/{groupId}")
    public void delete(@PathVariable Long groupId) {
        configGroupService.deleteGroup(groupId);
    }

    /**
     * 获取配置分组详情
     * @param id 配置分组Id
     * @return 分组详情
     */
    @GetMapping("detailById")
    public ConfigGroupVo detailById(@RequestParam("id") Long id) {
        return configGroupService.detailById(id);
    }

    /**
     * 获取配置分组详情
     * @param key 配置分组key
     * @return 分组详情
     */
    @GetMapping("detailByKey")
    public ConfigGroupVo detailByKey(@RequestParam("key") String key) {
        return configGroupService.detailByKey(key);
    }

    /**
     * 批量获取配置分组详情
     * @param keys 分组key列表
     * @return 分组详情列表
     */
    @GetMapping("listByKeys")
    public Map<String, ConfigGroupVo> listKeys(@RequestParam("keys") Collection<String> keys) {
        return configGroupService.batchGetByKeys(keys);
    }

    /**
     * 分页获取配置分组详情
     * @param queryDto 查询参数
     * @return 分页分组详情
     */
    @GetMapping("page")
    public PageResult<ConfigGroupVo> page(ConfigGroupPageQueryDto queryDto) {
        return configGroupService.pages(queryDto);
    }
}
