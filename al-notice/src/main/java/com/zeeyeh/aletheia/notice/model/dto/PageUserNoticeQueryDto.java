package com.zeeyeh.aletheia.notice.model.dto;

import com.zeeyeh.aletheia.notice.model.entity.UserNotice;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 分页查询用户通知参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = UserNotice.class)
public class PageUserNoticeQueryDto {

    /**
     * 用户通知Id
     */
    private Long id;

    /**
     * 用户Id
     */
    private Long userId;

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;

    /**
     * 是否已读：0-未读，1-已读
     */
    private Integer readFlag;

    /**
     * 阅读时间
     */
    private LocalDateTime readTimeStart;

    /**
     * 阅读时间
     */
    private LocalDateTime readTimeEnd;

    /**
     * 跳转链接
     */
    private String jumpUrl;

    /**
     * 页码
     */
    @Builder.Default
    private Integer page = 1;

    /**
     * 分页大小
     */
    @Builder.Default
    private Integer pageSize = 10;
}
