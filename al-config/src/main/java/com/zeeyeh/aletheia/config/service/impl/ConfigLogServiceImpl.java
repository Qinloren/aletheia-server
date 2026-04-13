package com.zeeyeh.aletheia.config.service.impl;


import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.config.mapper.ConfigLogMapper;
import com.zeeyeh.aletheia.config.model.entity.ConfigLog;
import org.springframework.stereotype.Service;

/**
 * 配置变更记录表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class ConfigLogServiceImpl extends ServiceImpl<ConfigLogMapper, ConfigLog> {

}
