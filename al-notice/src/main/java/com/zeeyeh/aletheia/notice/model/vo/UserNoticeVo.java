package com.zeeyeh.aletheia.notice.model.vo;

import com.zeeyeh.aletheia.notice.model.entity.UserNotice;
import com.zeeyeh.aletheia.notice.model.enums.UserNoticeStatus;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户通知响应实体
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = UserNotice.class)
public class UserNoticeVo {

    /**
     * 消息Id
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
    private UserNoticeStatus readFlag;

    /**
     * 阅读时间
     */
    private LocalDateTime readTime;

    /**
     * 跳转链接
     */
    private String jumpUrl;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
