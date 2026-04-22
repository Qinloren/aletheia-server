package com.zeeyeh.aletheia.config.model.dto;

import com.zeeyeh.aletheia.config.model.entity.ConfigLog;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 配置变更历史创建请求参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = ConfigLog.class)
public class ConfigLogCreateDto {

    /**
     * 配置Id
     */
    private Long configId;

    /**
     * 配置键
     */
    private String configKey;

    /**
     * 旧值
     */
    private String oldValue;

    /**
     * 新值
     */
    private String newValue;

    /**
     * 修改原因
     */
    private String reason;
}
