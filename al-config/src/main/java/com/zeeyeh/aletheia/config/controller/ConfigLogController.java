package com.zeeyeh.aletheia.config.controller;

import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.model.dto.ConfigLogPageQueryDto;
import com.zeeyeh.aletheia.config.model.vo.ConfigLogVo;
import com.zeeyeh.aletheia.config.service.ConfigLogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 配置变更记录接口控制器
 */
@RestController
@RequestMapping("config/records")
public class ConfigLogController {

    private final ConfigLogService configLogService;

    public ConfigLogController(ConfigLogService configLogService) {
        this.configLogService = configLogService;
    }

    /**
     * 根据id查询配置变更记录
     * @param id 配置变更记录id
     * @return 配置变更记录
     */
    @GetMapping("detailById")
    private ConfigLogVo detailById(@RequestParam("id") Long id) {
        return configLogService.detailById(id);
    }

    /**
     * 分页查询配置变更记录
      * @param queryDto 分页查询参数
     * @return 配置变更记录分页结果
     */
    @GetMapping("search")
    private PageResult<ConfigLogVo> search(ConfigLogPageQueryDto queryDto) {
        return configLogService.pages(queryDto);
    }
}
