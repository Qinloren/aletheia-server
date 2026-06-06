package com.zeeyeh.aletheia.auth.dispatcher;

import com.zeeyeh.aletheia.auth.model.dto.LoginRequestDto;
import com.zeeyeh.aletheia.auth.model.enums.LoginType;
import com.zeeyeh.aletheia.auth.model.vo.LoginResultVo;
import com.zeeyeh.aletheia.auth.strategy.LoginStrategy;
import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 登录逻辑分发器
 */
@Component
public class LoginDispatcher {

    private final Map<LoginType, LoginStrategy> strategyMap;

    public LoginDispatcher(List<LoginStrategy> strategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(
                        LoginStrategy::supportType,
                        Function.identity(),
                        (existing, replacement) -> {
                            throw new IllegalStateException("发现重复的登录策略:" + existing.supportType());
                        }
                ));
    }

    /**
     * 登录
     * @param requestDto 登录请求参数
     * @return 登录结果
     */
    public LoginResultVo dispatch(LoginRequestDto requestDto) {
        LoginType type = requestDto.getType();
        LoginStrategy loginStrategy = strategyMap.get(type);
        if (loginStrategy == null) {
            throw new BusinessException(ErrorCode.SERVICE_ERROR, "暂不支持该登录方式");
        }
        return loginStrategy.login(requestDto);
    }
}
