package com.zeeyeh.aletheia.common.web.advice;

import com.alibaba.fastjson2.JSON;
import com.zeeyeh.aletheia.common.core.entity.Result;
import com.zeeyeh.aletheia.common.core.entity.Results;
import com.zeeyeh.aletheia.common.web.annotations.IgnoreWrapResponse;
import com.zeeyeh.aletheia.common.web.config.WrapResponseProperties;
import org.apache.skywalking.apm.toolkit.trace.TraceContext;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.ResourceHttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.util.ClassUtils;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

/**
 * 统一响应结构封装
 */
@RestControllerAdvice
public class WrapResponseAdvice implements ResponseBodyAdvice<Object> {
    private final WrapResponseProperties wrapResponseProperties;

    public WrapResponseAdvice(WrapResponseProperties wrapResponseProperties) {
        this.wrapResponseProperties = wrapResponseProperties;
    }

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        if (!wrapResponseProperties.isEnabled()) {
            return false;
        }
        if (returnType.hasMethodAnnotation(IgnoreWrapResponse.class)) {
            return false;
        }
        if (returnType.getContainingClass().isAnnotationPresent(IgnoreWrapResponse.class)) {
            return false;
        }
        return !ResourceHttpMessageConverter.class.isAssignableFrom(converterType) && !StringHttpMessageConverter.class.isAssignableFrom(converterType);
    }

    @Override
    public @Nullable Object beforeBodyWrite(@Nullable Object bodyObject, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        if (!wrapResponseProperties.isEnabled()) {
            return bodyObject;
        }
        if (bodyObject instanceof Result<?>) {
            return bodyObject;
        }
        if (bodyObject instanceof String body) {
            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
            return JSON.toJSONString(Results.success(body));
        }
        if (shouldSkipWrap(bodyObject, returnType)) {
            return bodyObject;
        }
        return Results.success(bodyObject);
    }

    /**
     * 跳过一些默认类型
     * @param body 响应体
     * @param returnType 返回类型
     * @return 是否需要包装
     */
    private boolean shouldSkipWrap(@Nullable Object body, MethodParameter returnType) {
        Class<?> parameterType = returnType.getParameterType();
        if (ResponseEntity.class.isAssignableFrom(parameterType)) {
            return true;
        }
        if (Resource.class.isAssignableFrom(parameterType)) {
            return true;
        }
        if (body instanceof Resource) {
            return true;
        }
        if (byte[].class == parameterType || body instanceof byte[]) {
            return true;
        }
        return isSseType(parameterType) || body instanceof ServerSentEvent<?>;
    }

    private boolean isSseType(Class<?> parameterType) {
        return ClassUtils.isAssignable(ServerSentEvent.class, parameterType);
    }
}
