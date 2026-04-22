package com.zeeyeh.aletheia.common.core.context.holder;

import cn.hutool.core.thread.threadlocal.NamedThreadLocal;
import com.zeeyeh.aletheia.common.core.context.RequestInfo;

/**
 * 请求上下文
 */
public class RequestInfoHolder {
    private static final ThreadLocal<RequestInfo> REQUEST_CONTEXT = new NamedThreadLocal<>("aletheia-server");

    /**
     * 获取请求上下文，没有则创建空信息
     * @return 请求上下文
     */
    public static RequestInfo getOrCreate() {
        RequestInfo requestInfo = REQUEST_CONTEXT.get();
        if (requestInfo == null) {
            requestInfo = new RequestInfo();
            REQUEST_CONTEXT.set(requestInfo);
        }
        return requestInfo;
    }

    /**
     * 设置请求上下文信息
     * @param info 请求上下文信息
     */
    public static void setRequest(RequestInfo info) {
        REQUEST_CONTEXT.set(info);
    }

    /**
     * 获取请求上下文信息
     * @return 请求上下文信息
     */
    public static RequestInfo getRequestInfo() {
        return REQUEST_CONTEXT.get();
    }

    /**
     * 获取请求用户Id
     * @return 用户Id
     */
    public static Long getUserId() {
        return REQUEST_CONTEXT.get().getUserId();
    }

    /**
     * 获取请求客户端Ip
     * @return 客户端Ip
     */
    public static String getClientIp() {
        return REQUEST_CONTEXT.get().getIp();
    }

    /**
     * 清除请求上下文信息
     */
    public static void clear() {
        REQUEST_CONTEXT.remove();
    }
}
