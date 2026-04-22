package com.zeeyeh.aletheia.config.controller;

import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.model.dto.ConfigCreateDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigPageQueryDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigUpdateDto;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import com.zeeyeh.aletheia.config.model.vo.ConfigVo;
import com.zeeyeh.aletheia.config.service.ConfigService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 配置接口控制器
 */
@RestController
@RequestMapping("config")
public class ConfigController {

    private final ConfigService configService;

    public ConfigController(ConfigService configService) {
        this.configService = configService;
    }

    /**
     * 创建配置
     * @param createDto 创建参数
     * @return 配置Id
     */
    @PostMapping("create")
    public Long create(@RequestBody ConfigCreateDto createDto) {
        return configService.createConfig(createDto);
    }

    /**
     * 更新配置
     * @param updateDto 配置信息
     */
    @PostMapping("update")
    public void update(@RequestBody ConfigUpdateDto updateDto) {
        configService.updateConfig(updateDto);
    }

    /**
     * 更新配置状态
     * @param configId 配置Id
     * @param flag 状态标记
     */
    @PostMapping("update/status")
    public void updateStatus(@RequestParam("configId") Long configId, @RequestParam("flag")FlagEnums flag) {
        configService.updateConfigStatus(configId, flag);
    }

    /**
     * 删除配置
     * @param configId 配置Id
     */
    @PostMapping("delete/{configId}")
    public void delete(@PathVariable("configId") Long configId) {
        configService.deleteGroup(configId);
    }

    /**
     * 获取配置详情
     * @param id 配置Id
     * @return 配置详情
     */
    @GetMapping("detailById")
    public ConfigVo detailById(@RequestParam("id") Long id) {
        return configService.detailById(id);
    }

    /**
     * 获取配置详情
     * @param key 配置key
     * @return 配置详情
     */
    @GetMapping("detailByKey")
    public ConfigVo detailByKey(@RequestParam("key") String key) {
        return configService.detailByKey(key);
    }

    /**
     * 批量获取配置详情
     * @param keys 配置key列表
     * @return 配置详情列表
     */
    @GetMapping("listByKeys")
    public Map<String, ConfigVo> listKeys(@RequestParam("keys") List<String> keys) {
        return configService.batchGetByKeys(keys);
    }

    /**
     * 分页获取配置详情
     * @param queryDto 查询参数
     * @return 分页配置详情
     */
    @GetMapping("page")
    public PageResult<ConfigVo> page(ConfigPageQueryDto queryDto) {
        return configService.pages(queryDto);
    }
}
