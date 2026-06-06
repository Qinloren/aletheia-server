package com.zeeyeh.aletheia.gateway.filter;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.http.useragent.UserAgentUtil;
import com.zeeyeh.aletheia.common.core.enums.TokenType;
import com.zeeyeh.aletheia.common.core.generator.TokenGenerator;
import com.zeeyeh.aletheia.common.core.utils.IpUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpCookie;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.UUID;

/**
 * 请求信息过滤器
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RequestInfoFilter implements GlobalFilter, Ordered {

    private final TokenGenerator tokenGenerator;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        HttpHeaders headers = request.getHeaders();

        String requestId = UUID.randomUUID().toString();
        String ip = IpUtil.getClientRealIp(request);

        exchange.getAttributes().put("requestId", requestId);
        exchange.getAttributes().put("ip", ip);

        String userAgent = headers.getFirst("User-Agent");
        String platformName = userAgent == null ? "" : UserAgentUtil.parse(userAgent).getPlatform().getName();

        String authorization = headers.getFirst("Authorization");
        String token;
        if (tokenGenerator.isTokenFormatValid(authorization, TokenType.ACCESS)
                || tokenGenerator.isTokenFormatValid(authorization, TokenType.REFRESH)) {
            token = authorization;
        } else {
            token = "";
        }

        MultiValueMap<String, HttpCookie> cookies = request.getCookies();
        List<HttpCookie> userIds = cookies.get("userId");
        HttpCookie userIdCookie = CollUtil.get(userIds, 0);

        Long userId = null;
        if (userIdCookie != null) {
            try {
                userId = Long.parseLong(userIdCookie.getValue());
            } catch (NumberFormatException e) {
                log.warn("请求用户ID格式不正确", e);
            }
        }

        Long finalUserId = userId;
        return chain.filter(exchange.mutate().request(builder -> {
            builder.header("X-Platform", platformName)
                    .header("X-Token", token)
                    .header("X-Request-Id", requestId);

            if (finalUserId != null) {
                builder.header("X-User-Id", String.valueOf(finalUserId));
            }
        }).build());
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }
}
