package com.zeeyeh.aletheia.config.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.context.holder.RequestInfoHolder;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import com.zeeyeh.aletheia.common.db.enums.FlagEnums;
import com.zeeyeh.aletheia.common.web.entity.PageResult;
import com.zeeyeh.aletheia.config.event.ConfigChangedEvent;
import com.zeeyeh.aletheia.config.mapper.ConfigMapper;
import com.zeeyeh.aletheia.config.model.dto.ConfigCreateDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigPageQueryDto;
import com.zeeyeh.aletheia.config.model.dto.ConfigUpdateDto;
import com.zeeyeh.aletheia.config.model.entity.Config;
import com.zeeyeh.aletheia.config.model.entity.ConfigCacheKeys;
import com.zeeyeh.aletheia.config.model.vo.ConfigVo;
import com.zeeyeh.aletheia.config.service.ConfigService;
import io.github.linpeilie.Converter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 配置项表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class ConfigServiceImpl extends ServiceImpl<ConfigMapper, Config> implements ConfigService {

    private final ApplicationEventPublisher applicationEventPublisher;
    @Value("${aletheia.redis.ttl:30}")
    private Long cacheTtl;
    @Value("${aletheia.redis.null_ttl:30}")
    private Long cacheNullTtl;
    private final Converter converter;
    private final ConfigMapper configMapper;
    private final RedisTemplate<String, Object> redisTemplate;

    public ConfigServiceImpl(Converter converter, ConfigMapper configMapper, RedisTemplate<String, Object> redisTemplate, ApplicationEventPublisher applicationEventPublisher) {
        this.converter = converter;
        this.configMapper = configMapper;
        this.redisTemplate = redisTemplate;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    @Override
    public Long createConfig(ConfigCreateDto createDto) {
        Config config = converter.convert(createDto, Config.class);
        config.setCreatedAt(LocalDateTime.now());
        config.setUpdatedAt(LocalDateTime.now());
        config.setCreatedAt(LocalDateTime.now());
        config.setCreatedBy(RequestInfoHolder.getUserId());
        config.setStatus(FlagEnums.YES);
        this.save(config);
        applicationEventPublisher.publishEvent(ConfigChangedEvent.builder()
                .configId(config.getId())
                .eventKey(UUID.randomUUID().toString())
                .configKey(config.getKey())
                .oldValue(config.getValue())
                .reason("创建配置")
                .changedBy(RequestInfoHolder.getUserId())
                .clientIp(RequestInfoHolder.getClientIp())
                .publishAt(LocalDateTime.now())
                .build());
        return config.getId();
    }

    @Override
    public void updateConfig(ConfigUpdateDto updateDto) {
        this.updateConfig(updateDto, updateDto.getStatus() != null);
    }

    public void updateConfig(ConfigUpdateDto updateDto, boolean isStatus) {
        Config config = this.getById(updateDto.getId());
        if (config == null) {
            throw new BusinessException(ErrorCode.PARAM_ERROR, "配置不存在");
        }
        String oldValue = config.getValue();
        BeanUtil.copyProperties(updateDto, config, CopyOptions.create()
                .ignoreNullValue()
                .setIgnoreProperties("id", "createdAt", "createdBy", "deleted")
                .ignoreError());
        this.updateById(config);
        String reason = isStatus ? "更改配置状态" : "更改配置";
        applicationEventPublisher.publishEvent(ConfigChangedEvent.builder()
                .configId(config.getId())
                .eventKey(UUID.randomUUID().toString())
                .configKey(config.getKey())
                .oldValue(oldValue)
                .newValue(updateDto.getValue())
                .reason(reason)
                .changedBy(RequestInfoHolder.getUserId())
                .clientIp(RequestInfoHolder.getClientIp())
                .publishAt(LocalDateTime.now())
                .build());
    }

    @Override
    public void updateConfigStatus(Long configId, FlagEnums flag) {
        ConfigUpdateDto configUpdateDto = new ConfigUpdateDto();
        configUpdateDto.setId(configId);
        configUpdateDto.setStatus(flag);
        this.updateConfig(configUpdateDto);
    }

    @Override
    public void deleteGroup(Long configId) {
        Config config = this.getById(configId);
        if (config != null) {
            configMapper.deleteById(configId);
            deleteCache(configId, config.getKey());
        }
    }

    private void deleteCache(Long id, String key) {
        String configIdKey = ConfigCacheKeys.configIdKey(id);
        redisTemplate.delete(configIdKey);
        if (StrUtil.isNotEmpty(key)) {
            String configKeyKey = ConfigCacheKeys.configKeyKey(key);
            redisTemplate.delete(configKeyKey);
        }
    }

    @Override
    public ConfigVo detailById(Long configId) {
        String configIdKey = ConfigCacheKeys.configIdKey(configId);
        Object value = redisTemplate.opsForValue().get(configIdKey);
        if (value != null) {
            if (Objects.equals(value, "__NULL__")) {
                throw new BusinessException(ErrorCode.PARAM_ERROR, "配置不存在");
            }
            return (ConfigVo) value;
        }
        Config config = this.getOne(QueryWrapper.create()
                .eq(Config::getId, configId));
        return getConfigVo(configIdKey,  config);
    }

    @Override
    public ConfigVo detailByKey(String key) {
        String configIdKey = ConfigCacheKeys.configKeyKey(key);
        Object value = redisTemplate.opsForValue().get(configIdKey);
        if (value != null) {
            if (Objects.equals(value, "__NULL__")) {
                throw new BusinessException(ErrorCode.PARAM_ERROR, "配置不存在");
            }
            return (ConfigVo) value;
        }
        Config config = this.getOne(QueryWrapper.create()
                .eq(Config::getKey, key));
        return getConfigVo(configIdKey, config);
    }

    private ConfigVo getConfigVo(String cacheKey, Config config) {
        if (config == null) {
            redisTemplate.opsForValue().set(cacheKey, "__NULL__", cacheNullTtl);
            throw new BusinessException(ErrorCode.PARAM_ERROR, "配置不存在");
        }
        ConfigVo configVo = converter.convert(config, ConfigVo.class);
        redisTemplate.opsForValue().set(cacheKey, configVo, cacheTtl, TimeUnit.SECONDS);
        return configVo;
    }

    @Override
    public Map<String, ConfigVo> batchGetByKeys(Collection<String> keys) {
        if (keys == null || keys.isEmpty()) {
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
                .map(ConfigCacheKeys::configKeyKey)
                .toList();
        List<Object> cacheList = redisTemplate.opsForValue()
                .multiGet(redisKeys);
        Map<String, ConfigVo> resultMap = new LinkedHashMap<>();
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
                resultMap.put(bizKey, (ConfigVo) cacheValue);
            }
        } else {
            missKeys.addAll(distinctKeys);
        }

        if (!missKeys.isEmpty()) {
            List<Config> list = this.list(QueryWrapper.create()
                    .in(Config::getKey, missKeys));
            LinkedHashMap<String, Config> dbMap = list.stream()
                    .collect(Collectors.toMap(
                            Config::getKey,
                            item -> item,
                            (a, b) -> a,
                            LinkedHashMap::new
                    ));
            for (String missKey : missKeys) {
                Config config = dbMap.get(missKey);
                String redisKey = ConfigCacheKeys.configKeyKey(missKey);
                if (config == null) {
                    redisTemplate.opsForValue().set(redisKey, "__NULL__", cacheNullTtl);
                    continue;
                }
                ConfigVo configVo = converter.convert(config, ConfigVo.class);
                resultMap.put(missKey, configVo);
                redisTemplate.opsForValue().set(redisKey, configVo, cacheTtl);
                redisTemplate.opsForValue().set(ConfigCacheKeys.configIdKey(config.getId()), configVo, cacheTtl);
            }
        }
        return resultMap;
    }

    @Override
    public PageResult<ConfigVo> pages(ConfigPageQueryDto queryDto) {
        Page<Config> page = new Page<>(queryDto.getPage(), queryDto.getPageSize());
        Page<Config> configPage = this.page(page, new QueryWrapper()
                .eq(Config::getId, queryDto.getId(), ObjUtil.isNotNull(queryDto.getId()))
                .eq(Config::getKey, queryDto.getKey(), StrUtil.isNotEmpty(queryDto.getKey()))
                .like(Config::getName, queryDto.getName(), StrUtil.isNotEmpty(queryDto.getName()))
        );
        List<Config> records = configPage.getRecords();
        List<ConfigVo> list = records.stream()
                .map(config -> converter.convert(config, ConfigVo.class))
                .toList();
        return new PageResult<>(
                configPage.getPageNumber(),
                configPage.getPageSize(),
                configPage.getTotalPage(),
                records.size(),
                list
        );
    }
}
