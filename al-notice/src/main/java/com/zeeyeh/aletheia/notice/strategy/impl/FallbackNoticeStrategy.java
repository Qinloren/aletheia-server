package com.zeeyeh.aletheia.notice.strategy.impl;

import com.zeeyeh.aletheia.notice.model.dto.NoticeContext;
import com.zeeyeh.aletheia.notice.model.vo.NoticeResult;
import com.zeeyeh.aletheia.notice.strategy.NoticeStrategy;
import org.springframework.stereotype.Component;

/**
 * Fallback通知策略，用于处理其他通知策略失败的情况，提供默认的 fallback 通知实现
 */
@Component
public class FallbackNoticeStrategy implements NoticeStrategy {
    @Override
    public String getType() {
        return "FALLBACK";
    }

    @Override
    public String getName() {
        return "Fallback通知策略";
    }

    @Override
    public NoticeResult send(NoticeContext ctx) {
        return null;
    }
}
