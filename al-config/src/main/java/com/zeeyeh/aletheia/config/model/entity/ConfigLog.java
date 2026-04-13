package com.zeeyeh.aletheia.config.model.entity;

.model.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;

import java.io.Serial;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 配置变更记录表 实体类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("al_config_log")
public class ConfigLog implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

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
