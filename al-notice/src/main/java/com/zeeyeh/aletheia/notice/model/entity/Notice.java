package com.zeeyeh.aletheia.notice.model.entity;

import com.mybatisflex.annotation.Column;
import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import com.mybatisflex.core.keygen.KeyGenerators;
import com.zeeyeh.aletheia.notice.model.enums.NoticeStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 通知表 实体类。
 *
 * @author Qinloren
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("al_notice")
public class Notice implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 通知
     */
    @Id(keyType = KeyType.Generator, value = KeyGenerators.snowFlakeId)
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
     * 提供商
     */
    private String provider;

    /**
     * 状态：0-待发送，1-发送成功，2-发送失败
     */
    private NoticeStatus status;

    /**
     * 响应消息
     */
    private String responseMessage;

    /**
     * 发送时间
     */
    private LocalDateTime sendAt;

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
