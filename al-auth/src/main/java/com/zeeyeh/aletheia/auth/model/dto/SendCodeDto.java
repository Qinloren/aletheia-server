package com.zeeyeh.aletheia.auth.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 验证码发送请求模型
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SendCodeDto {

    /**
     * 业务类型
     */
    private String businessType;

    /**
     * 发送渠道
     */
    private String channel;

    /**
     * 接收者。邮箱/手机号
     */
    private String receiver;
}
