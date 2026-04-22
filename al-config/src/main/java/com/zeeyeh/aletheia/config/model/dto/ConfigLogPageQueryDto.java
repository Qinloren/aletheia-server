package com.zeeyeh.aletheia.config.model.dto;

import com.zeeyeh.aletheia.config.model.entity.ConfigLog;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 配置变更历史分页查询请求参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = ConfigLog.class)
public class ConfigLogPageQueryDto {

    /**
     * 记录Id
     */
    private Long id;

    /**
     * 配置Id
     */
    private Long configId;

    /**
     * 配置键
     */
    private String configKey;

    /**
     * 修改原因
     */
    private String reason;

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
