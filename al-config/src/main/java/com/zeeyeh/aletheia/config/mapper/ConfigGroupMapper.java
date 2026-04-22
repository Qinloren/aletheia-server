package com.zeeyeh.aletheia.config.mapper;


import com.mybatisflex.core.BaseMapper;
import com.zeeyeh.aletheia.config.model.entity.ConfigGroup;
import org.apache.ibatis.annotations.Mapper;

/**
 * 配置分组表 映射层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Mapper
public interface ConfigGroupMapper extends BaseMapper<ConfigGroup> {

}
