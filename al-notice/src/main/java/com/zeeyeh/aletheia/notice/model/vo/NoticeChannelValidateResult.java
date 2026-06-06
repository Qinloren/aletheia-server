package com.zeeyeh.aletheia.notice.model.vo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 通知渠道校验结果
 */
@Getter
@RequiredArgsConstructor
public class NoticeChannelValidateResult {

    /**
     * 是否通过
     */
    private final boolean pass;

    /**
     * 错误信息
     */
    private final String errorMessage;

    /**
     * 通过校验
     */
    public static NoticeChannelValidateResult pass() {
        return new NoticeChannelValidateResult(true, null);
    }

    /**
     * 未通过校验
     * @param message 错误信息
     */
    public static NoticeChannelValidateResult error(String message) {
        return new NoticeChannelValidateResult(false, message);
    }
}
