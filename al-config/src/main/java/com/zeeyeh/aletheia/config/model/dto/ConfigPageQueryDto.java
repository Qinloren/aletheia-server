package com.zeeyeh.aletheia.config.model.dto;


import com.zeeyeh.aletheia.config.model.entity.Config;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 配置分页查询请求参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = Config.class)
public class ConfigPageQueryDto {

    /**
     * 配置Id
     */
    private Long id;

    /**
     * 配置唯一标识
     */
    private String key;

    /**
     * 配置名称
     */
    private String name;

    /**
     * 页码
     */
    @Builder.Default
    private Integer page = 1;

    /**
     * 每页大小
     */
    @Builder.Default
    private Integer pageSize = 10;
}
