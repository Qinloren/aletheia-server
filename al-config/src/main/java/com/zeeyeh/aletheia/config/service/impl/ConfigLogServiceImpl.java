package com.zeeyeh.aletheia.config.service.impl;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.mapper.ConfigLogMapper;
import com.zeeyeh.aletheia.config.model.dto.ConfigLogCreateDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigLogPageQueryDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigPageQueryDto;
import com.zeeyeh.aletheia.config.model.entity.ConfigLog;
import com.zeeyeh.aletheia.config.model.vo.ConfigLogVo;
import com.zeeyeh.aletheia.config.service.ConfigLogService;
import com.zeeyeh.aletheia.config.service.ConfigVersionService;
import io.github.linpeilie.Converter;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 配置变更记录表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class ConfigLogServiceImpl extends ServiceImpl<ConfigLogMapper, ConfigLog> implements ConfigLogService {

    private final Converter converter;
    private final ConfigLogMapper configLogMapper;
    private final ConfigVersionService configVersionService;

    public ConfigLogServiceImpl(Converter converter, ConfigLogMapper configLogMapper, ConfigVersionService configVersionService) {
        this.converter = converter;
        this.configLogMapper = configLogMapper;
        this.configVersionService = configVersionService;
    }

    @Override
    public Long createConfigLog(ConfigLogCreateDto createDto, Long changedBy, String clientIp) {
        ConfigLog configLog = converter.convert(createDto, ConfigLog.class);
        configLog.setChangedBy(changedBy);
        configLog.setChangedAt(LocalDateTime.now());
        configLog.setClientIp(clientIp);
        this.save(configLog);
        Integer version = configVersionService.allocateNextVersion(createDto.getConfigId());
        configLog.setVersion(version);
        return configLog.getId();
    }

    @Override
    public void deleteById(Long id) {
        if (!this.queryChain()
                .eq(ConfigLog::getId, id)
                .exists()) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "记录不存在");
        }
        configLogMapper.deleteById(id);
    }

    @Override
    public ConfigLogVo detailById(Long id) {
        ConfigLog configLog = this.getById(id);
        if (configLog == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "记录不存在");
        }
        return converter.convert(configLog, ConfigLogVo.class);
    }

    @Override
    public PageResult<ConfigLogVo> pages(ConfigLogPageQueryDto queryDto) {
        Page<ConfigLog> configLogPage = new Page<>(queryDto.getPage(), queryDto.getPageSize());
        Page<ConfigLog> page = this.page(configLogPage, QueryWrapper.create()
                .eq(ConfigLog::getId, queryDto.getId(), ObjUtil.isNotNull(queryDto.getId()))
                .eq(ConfigLog::getConfigId, queryDto.getConfigId(), ObjUtil.isNotNull(queryDto.getConfigId()))
                .eq(ConfigLog::getConfigKey, queryDto.getConfigKey(), StrUtil.isNotEmpty(queryDto.getConfigKey()))
                .like(ConfigLog::getReason, queryDto.getReason(), StrUtil.isNotEmpty(queryDto.getReason()))
        );
        List<ConfigLog> records = page.getRecords();
        List<ConfigLogVo> list = records.stream()
                .map(configLog -> converter.convert(configLog, ConfigLogVo.class))
                .toList();
        return new PageResult<>(
                page.getPageNumber(),
                page.getPageSize(),
                page.getTotalPage(),
                records.size(),
                list
        );
    }
}
