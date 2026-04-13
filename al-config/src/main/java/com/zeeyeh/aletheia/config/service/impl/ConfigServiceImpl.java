package com.zeeyeh.aletheia.config.service.impl;


import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.zeeyeh.aletheia.config.mapper.ConfigMapper;
import com.zeeyeh.aletheia.config.model.entity.Config;
import org.springframework.stereotype.Service;

/**
 * 配置项表 服务层实现。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Service
public class ConfigServiceImpl extends ServiceImpl<ConfigMapper, Config> {

}
