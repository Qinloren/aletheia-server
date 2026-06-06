package com.zeeyeh.aletheia.notice.model.dto;

import com.zeeyeh.aletheia.notice.model.entity.Notice;
import io.github.linpeilie.annotations.AutoMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通知分页查询参数
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@AutoMapper(target = Notice.class)
public class PageNoticeQueryDto {

    /**
     * 通知
     */
    private Long id;

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 渠道
     */
    private String channel;

    /**
     * 接收用户
     */
    private String receiver;

    /**
     * 模版编码
     */
    private String templateCode;

    /**
     * 标题（邮件）
     */
    private String title;

    /**
     * 发送内容
     */
    private String content;

    /**
     * 模版参数 Json
     */
    private String paramsJson;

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
