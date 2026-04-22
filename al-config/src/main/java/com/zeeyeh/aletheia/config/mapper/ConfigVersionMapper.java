package com.zeeyeh.aletheia.config.mapper;

import com.mybatisflex.core.BaseMapper;
import com.zeeyeh.aletheia.config.model.entity.ConfigVersion;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 配置版本表 映射层。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Mapper
public interface ConfigVersionMapper extends BaseMapper<ConfigVersion> {

    @Select("SELECT config_id, version FROM al_config_version WHERE config_id = #{configId} FOR UPDATE")
    ConfigVersion selectByConfigIdForUpdate(@Param("configId") Long configId);
}
