package com.zeeyeh.aletheia.config.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.mapper.ConfigGroupMapper;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupCreateDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupPageQueryDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigGroupUpdateDto;
import com.zeeyeh.aletheia.config.model.entity.ConfigGroup;
import com.zeeyeh.aletheia.config.model.entity.ConfigGroupCacheKeys;
import com.zeeyeh.aletheia.config.model.enums.FlagEnums;
import com.zeeyeh.aletheia.config.model.vo.ConfigGroupVo;
import com.zeeyeh.aletheia.config.service.ConfigGroupService;
import io.github.linpeilie.Converter;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 配置分组表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class ConfigGroupServiceImpl extends ServiceImpl<ConfigGroupMapper, ConfigGroup> implements ConfigGroupService {

    @Value("${app.redis.ttl:30}")
    private Long cacheTtl;
    @Value("${app.redis.null_ttl:30}")
    private Long cacheNullTtl;
    private final Converter converter;
    private final ConfigGroupMapper configGroupMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    public ConfigGroupServiceImpl(Converter converter, ConfigGroupMapper configGroupMapper, RedisTemplate<String, Object> redisTemplate) {
        this.converter = converter;
        this.configGroupMapper = configGroupMapper;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public Long createGroup(ConfigGroupCreateDto createDto) {
        ConfigGroup configGroup = converter.convert(createDto, ConfigGroup.class);
        configGroup.setStatus(FlagEnums.YES);
        configGroup.setCreatedAt(LocalDateTime.now());
        configGroup.setUpdatedAt(LocalDateTime.now());
        this.save(configGroup);
        return configGroup.getId();
    }

    @Override
    public void updateGroup(ConfigGroupUpdateDto updateDto) {
        ConfigGroup configGroup = this.getById(updateDto.getId());
        if (configGroup == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "配置分组不存在");
        }
        BeanUtil.copyProperties(updateDto,configGroup, CopyOptions.create()
                .ignoreNullValue()
                        .setIgnoreProperties("id", "createdAt", "createdBy", "deleted")
                .ignoreError());
        this.updateById(configGroup);
    }

    @Override
    public void updateGroupStatus(Long groupId, FlagEnums flag) {
        ConfigGroupUpdateDto updateDto = new ConfigGroupUpdateDto();
        updateDto.setId(groupId);
        updateDto.setStatus(flag);
        this.updateGroup(updateDto);
    }

    @Override
    public void deleteGroup(Long groupId) {
        ConfigGroup configGroup = this.getById(groupId);
        if (configGroup != null) {
            configGroupMapper.deleteById(groupId);
            deleteGroupCache(groupId, configGroup.getKey());
        }
    }

    private void deleteGroupCache(Long id, String key) {
        String groupIdKey = ConfigGroupCacheKeys.groupIdKey(id);
        redisTemplate.delete(groupIdKey);
        if (StrUtil.isNotEmpty(key)) {
            String groupKeyKey = ConfigGroupCacheKeys.groupKeyKey(key);
            redisTemplate.delete(groupKeyKey);
        }
    }

    @Override
    public ConfigGroupVo detailById(Long groupId) {
        String cacheKey = ConfigGroupCacheKeys.groupIdKey(groupId);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            if (Objects.equals(value, "__NULL__")) {
                throw new BusinessException(ErrorCode.PARAM_ERROR, "配置分组不存在");
            }
            return (ConfigGroupVo) value;
        }
        ConfigGroup configGroup = this.getById(groupId);
//        ConfigGroup configGroup = configGroupMapper.selectOneById(groupId);
//        ConfigGroup configGroup = this.getOne(QueryWrapper.create().eq(ConfigGroup::getId, groupId));
        return getConfigGroupVo(cacheKey, configGroup);
    }

    @Override
    public ConfigGroupVo detailByKey(String key) {
        String cacheKey = ConfigGroupCacheKeys.groupKeyKey(key);
        Object value = redisTemplate.opsForValue().get(cacheKey);
        if (value != null) {
            if (Objects.equals(value, "__NULL__")) {
                throw new BusinessException(ErrorCode.PARAM_ERROR, "配置分组不存在");
            }
            return (ConfigGroupVo) value;
        }
        ConfigGroup configGroup = this.getOne(QueryWrapper.create()
                .eq(ConfigGroup::getKey, key));
        return getConfigGroupVo(cacheKey, configGroup);
    }

    @Override
    public Map<String, ConfigGroupVo> batchGetByKeys(Collection<String> keys) {
        if (keys == null  || keys.isEmpty()) {
            return Collections.emptyMap();
        }
        List<String> distinctKeys = keys.stream()
                .filter(StrUtil::isNotBlank)
                .distinct()
                .toList();
        if (distinctKeys.isEmpty()) {
            return Collections.emptyMap();
        }
        List<String> redisKeys = distinctKeys.stream()
                .map(ConfigGroupCacheKeys::groupKeyKey)
                .toList();
        List<Object> cacheList = redisTemplate.opsForValue()
                .multiGet(redisKeys);
        Map<String, ConfigGroupVo> resultMap = new LinkedHashMap<>();
        List<String> missKeys = new ArrayList<>();
        if (cacheList != null) {
            for (int i = 0; i < redisKeys.size(); i++) {
                String bizKey = distinctKeys.get(i);
                Object cacheValue = cacheList.get(i);
                if (cacheValue == null) {
                    missKeys.add(bizKey);
                    continue;
                }
                if (Objects.equals(cacheValue, "__NULL__")) {
                    continue;
                }
                resultMap.put(bizKey, (ConfigGroupVo) cacheValue);
            }
        } else {
            missKeys.addAll(distinctKeys);
        }

        if (!missKeys.isEmpty()) {
            // 查询数据库
            List<ConfigGroup> list = this.list(QueryWrapper.create()
                    .in(ConfigGroup::getKey, missKeys));
            LinkedHashMap<String, ConfigGroup> dbMap = list.stream()
                    .collect(Collectors.toMap(
                            ConfigGroup::getKey,
                            item -> item,
                            (a, b) -> a,
                            LinkedHashMap::new));
            for (String missKey : missKeys) {
                ConfigGroup configGroup = dbMap.get(missKey);
                String redisKey = ConfigGroupCacheKeys.groupKeyKey(missKey);
                if (configGroup == null) {
                    redisTemplate.opsForValue().set(redisKey, "__NULL__", cacheNullTtl, TimeUnit.MINUTES);
                    continue;
                }
                ConfigGroupVo groupVo = converter.convert(configGroup, ConfigGroupVo.class);
                resultMap.put(missKey, groupVo);
                redisTemplate.opsForValue().set(redisKey, groupVo, cacheTtl, TimeUnit.MINUTES);
                redisTemplate.opsForValue().set(ConfigGroupCacheKeys.groupIdKey(configGroup.getId()), groupVo, cacheTtl, TimeUnit.MINUTES);
            }
        }
        return resultMap;
    }

    @NonNull
    private ConfigGroupVo getConfigGroupVo(String cacheKey, ConfigGroup configGroup) {
        if (configGroup == null) {
            redisTemplate.opsForValue().set(cacheKey, "__NULL__", cacheNullTtl, TimeUnit.MINUTES);
            throw new BusinessException(ErrorCode.PARAM_ERROR, "配置分组不存在");
        }
        ConfigGroupVo groupVo = converter.convert(configGroup, ConfigGroupVo.class);
        redisTemplate.opsForValue().set(cacheKey, groupVo, cacheTtl, TimeUnit.MINUTES);
        return groupVo;
    }

    @Override
    public PageResult<ConfigGroupVo> pages(ConfigGroupPageQueryDto queryDto) {
        Page<ConfigGroup> page = new Page<>(queryDto.getPage(), queryDto.getPageSize());
        Page<ConfigGroup> configGroupPage = this.page(page, new QueryWrapper()
                .eq(ConfigGroup::getId, queryDto.getId(), ObjUtil.isNotNull(queryDto.getId()))
                .eq(ConfigGroup::getKey, queryDto.getKey(), StrUtil.isNotEmpty(queryDto.getKey()))
                .like(ConfigGroup::getName, queryDto.getName(), StrUtil.isNotEmpty(queryDto.getName()))
        );
        List<ConfigGroup> records = configGroupPage.getRecords();
        List<ConfigGroupVo> list = records.stream()
                .map(configGroup -> converter.convert(configGroup, ConfigGroupVo.class))
                .toList();
        return new PageResult<>(
                configGroupPage.getPageNumber(),
                configGroupPage.getPageSize(),
                configGroupPage.getTotalPage(),
                records.size(),
                list
        );
    }
}
