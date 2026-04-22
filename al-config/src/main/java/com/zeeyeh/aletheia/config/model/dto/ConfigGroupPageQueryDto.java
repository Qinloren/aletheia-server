package com.zeeyeh.aletheia.config.model.dto;

import com.zeeyeh.aletheia.config.model.entity.ConfigGroup;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 配置组分页查询请求实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = ConfigGroup.class)
public class ConfigGroupPageQueryDto {

    /**
     * 配置组Id
     */
    private Long id;

    /**
     * 分组唯一标识
     */
    private String key;

    /**
     * 分组名称
     */
    private String name;

    /**
     * 页码
     */
    @Builder.Default
    private Integer page = 1;

    /**
     * 每页数量
     */
    @Builder.Default
    private Integer pageSize = 10;
}
