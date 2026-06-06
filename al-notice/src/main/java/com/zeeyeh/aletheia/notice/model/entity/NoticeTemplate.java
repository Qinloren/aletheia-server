package com.zeeyeh.aletheia.notice.model.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.core.keygen.KeyGenerators;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 通知模版表 实体类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("al_notice_template")
public class NoticeTemplate implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 模版Id
     */
    @Id(keyType = KeyType.Generator, value = KeyGenerators.snowFlakeId)
    private Long id;

    /**
     * 模版唯一编码
     */
    private String code;

    /**
     * 模版名称
     */
    private String name;

    /**
     * 通知渠道
     */
    private String channel;

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 标题
     */
    private String title;

    /**
     * 模版内容，占位符格式：${code}
     */
    private String content;

    /**
     * 语言标识
     */
    private String lang;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

    /**
     * 是否内置：0-否，1-是
     */
    private Integer builtIn;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建用户
     */
    private Long createdBy;

    /**
     * 更新用户
     */
    private Long updatedBy;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;

    /**
     * 是否删除：0-否，1-是
     */
    @Column(isLogicDelete = true)
    private Boolean deleted;

}
