package com.zeeyeh.aletheia.notice.model.dto;

import com.zeeyeh.aletheia.notice.model.entity.NoticeTemplate;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通知模版更新参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = NoticeTemplate.class)
public class PageNoticeTemplateQueryDto {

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
