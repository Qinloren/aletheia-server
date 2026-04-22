package com.zeeyeh.aletheia.config.mapper;

import com.mybatisflex.core.BaseMapper;
import com.zeeyeh.aletheia.config.model.entity.ConfigLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 配置变更记录表 映射层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Mapper
public interface ConfigLogMapper extends BaseMapper<ConfigLog> {

}
