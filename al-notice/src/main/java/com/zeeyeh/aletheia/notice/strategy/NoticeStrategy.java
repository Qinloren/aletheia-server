package com.zeeyeh.aletheia.notice.strategy;

import com.zeeyeh.aletheia.notice.model.dto.NoticeContext;
import com.zeeyeh.aletheia.notice.model.vo.NoticeChannelValidateResult;
import com.zeeyeh.aletheia.notice.model.vo.NoticeResult;

/**
 * 通知策略接口
 */
public interface NoticeStrategy {

    /**
     * 当前渠道类型标识，全局唯一
     */
    String getType();

    /**
     * 当前渠道名称
     */
    default String getName() {
        return getType();
    }

    /**
     * 渠道是否可用
     */
    default boolean isEnabled() {
        return true;
    }

    /**
     * 发送通知
     * @param ctx 通知上下文
     * @return 通知发送结果
     */
    NoticeResult send(NoticeContext ctx);

    /**
     * 发送前校验逻辑，用于通知是否继续，默认通过校验
     * @param ctx 通知上下文
     * @return 通知渠道校验结果
     */
    default NoticeChannelValidateResult validate(NoticeContext ctx) {
        return NoticeChannelValidateResult.pass();
    }
}
