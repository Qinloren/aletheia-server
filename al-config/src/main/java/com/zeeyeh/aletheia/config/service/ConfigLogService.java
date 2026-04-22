package com.zeeyeh.aletheia.config.service;


import com.mybatisflex.core.service.IService;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.model.dto.ConfigLogCreateDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigLogPageQueryDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigPageQueryDto;
import com.zeeyeh.aletheia.config.model.entity.ConfigLog;
import com.zeeyeh.aletheia.config.model.vo.ConfigLogVo;

import java.util.List;

/**
 * 配置变更记录表 服务层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
public interface ConfigLogService extends IService<ConfigLog> {

    /**
     * 创建配置变更记录
     * @param createDto 创建参数
     * @return 记录Id
     */
    Long createConfigLog(ConfigLogCreateDto createDto, Long changedBy, String clientIp);

    /**
     * 根据Id删除配置变更记录
     * @param id 记录Id
     */
    void deleteById(Long id);

    /**
     * 根据Id查询配置变更记录
     * @return 配置变更记录
     */
    ConfigLogVo detailById(Long id);

    /**
     * 分页查询配置变更记录
     * @param queryDto 分页查询参数
     * @return 配置变更记录分页结果
     */
    PageResult<ConfigLogVo> pages(ConfigLogPageQueryDto queryDto);
}
