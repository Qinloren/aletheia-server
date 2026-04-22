package com.zeeyeh.aletheia.config.model.vo;

import com.mybatisflex.annotation.Id;
import com.zeeyeh.aletheia.config.model.entity.ConfigLog;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 配置日志响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = ConfigLog.class)
public class ConfigLogVo {

    /**
     * 记录Id
     */
    @Id
    private Integer id;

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
     * 修改人
     */
    private Long changedBy;

    /**
     * 修改人名称
     */
    private String changedByName;

    /**
     * 修改原因
     */
    private String reason;

    /**
     * 修改时间
     */
    private LocalDateTime changedAt;

    /**
     * 操作IP
     */
    private String clientIp;
}
