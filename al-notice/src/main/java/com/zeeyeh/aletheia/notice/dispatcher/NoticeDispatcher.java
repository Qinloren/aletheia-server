package com.zeeyeh.aletheia.notice.dispatcher;

import com.zeeyeh.aletheia.notice.model.dto.NoticeContext;
import com.zeeyeh.aletheia.notice.model.vo.NoticeChannelValidateResult;
import com.zeeyeh.aletheia.notice.model.vo.NoticeResult;
import com.zeeyeh.aletheia.notice.strategy.NoticeStrategy;
import com.zeeyeh.aletheia.notice.strategy.impl.FallbackNoticeStrategy;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 通知发送调度中心
 */
@Service
@RequiredArgsConstructor
public class NoticeDispatcher {

    private static final Log log = LogFactory.getLog(NoticeDispatcher.class);
    private final List<NoticeStrategy> strategies;
    private final FallbackNoticeStrategy fallbackNoticeStrategy;
    private Map<String, NoticeStrategy> strategyMap;

    /**
     * 初始化通知策略
     */
    @PostConstruct
    public void init() {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(
                        NoticeStrategy::getType,
                        Function.identity(),
                        (existing, duplicate) -> {
                            throw new IllegalStateException(
                                    "发现重复的通知策略类型标识： " +
                                            existing.getType() +
                                            "，已有实现：" +
                                            existing.getClass().getName() +
                                            "，重复实现：" +
                                            duplicate.getClass().getName()
                            );
                        }
                ));
        log.info(String.format("通知策略初始化完成，已注册 %d 个渠道：%s", strategyMap.size(), strategyMap.keySet()));
    }

    /**
     * 分发通知到单个渠道
     * @param type 通知策略类型
     * @param ctx 通知上下文
     * @return 通知结果
     */
    public NoticeResult dispatch(String type, NoticeContext ctx) {
        NoticeStrategy noticeStrategy = strategyMap.get(type);
        if (noticeStrategy == null) {
            log.warn(String.format("[Notice Dispatch] 未找到渠道类型：%s，使用策略兜底", type));
            return fallbackNoticeStrategy.send(ctx);

        }
        if (!noticeStrategy.isEnabled()) {
            log.warn(String.format("[Notice Dispatch] 渠道已禁用：%s", noticeStrategy.getName()));
            return NoticeResult.builder()
                    .success(false)
                    .errorMessage(String.format("通知渠道 [%s] 已暂时关闭", noticeStrategy.getName()))
                    .build();
        }
        NoticeChannelValidateResult validated = noticeStrategy.validate(ctx);
        if (!validated.isPass()) {
            log.warn(String.format("[Notice Dispatch] 前置校验未通过 [%s]: %s", type, validated.getErrorMessage()));
            return NoticeResult.builder()
                    .success(false)
                    .errorMessage(validated.getErrorMessage())
                    .build();
        }
        log.info(String.format("[Notice Dispatch] 开始分发 [%s] 到渠道: %s", type, noticeStrategy.getName()));
        return noticeStrategy.send(ctx);
    }

    /**
     * 分发通知到多个渠道
     * @param types 通知策略类型列表
     * @param ctx 通知上下文
     * @return 通知结果
     */
    public Map<String, NoticeResult> dispatchMulti(List<String> types, NoticeContext ctx) {
        return types.stream()
                .collect(Collectors.toMap(
                        Function.identity(),
                        type -> dispatch(type, ctx)
                ));
    }

    /**
     * 获取所有可用的通知策略类型
     * @return 所有可用的通知策略类型
     */
    public List<String> getAvailableTypes() {
        return strategyMap.values().stream()
                .filter(NoticeStrategy::isEnabled)
                .map(NoticeStrategy::getType)
                .toList();
    }

    /**
     * 是否存在该类型的通知策略
     * @param type 通知策略类型
     * @return 是否存在该类型的通知策略
     */
    public boolean hasType(String type) {
        return strategyMap.containsKey(type);
    }
}
