package com.zeeyeh.aletheia.notice.model.vo;

import com.zeeyeh.aletheia.notice.model.entity.NoticeTemplate;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 通知模板响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = NoticeTemplate.class)
public class NoticeTemplateVo {

    /**
     * 模版Id
     */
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
}
