package com.zeeyeh.aletheia.notice.model.vo;

import lombok.Builder;

/**
 * 通知发送结果
 *
 * @param success      是否成功
 * @param messageId    消息Id
 * @param errorMessage 错误信息
 * @param costMs       耗时
 */
@Builder
public record NoticeResult(boolean success, String messageId, String errorMessage, String provider, long costMs) {

}
