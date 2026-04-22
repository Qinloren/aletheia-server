package com.zeeyeh.aletheia.common.core.entity;

/**
 * 统一响应构建器
 */
public class Results {

    public static Result<?> success() {
        return any(0, "success", null);
    }

    public static Result<?> success(int code) {
        return any(code, "success", null);
    }

    public static <T> Result<T> success(T data) {
        return any(0, "success", data);
    }

    public static <T> Result<T> success(int code, T data) {
        return any(code, "success", data);
    }

    public static <T> Result<T> success(int code, String message, T data) {
        return any(code, message, data);
    }

    public static Result<?> error() {
        return any(-1, "error", null);
    }

    public static Result<?> error(int code) {
        return any(code, "error", null);
    }

    public static <T> Result<T> error(T data) {
        return any(-1, "error", data);
    }

    public static <T> Result<T> error(int code, T data) {
        return any(code, "error", data);
    }

    public static <T> Result<T> error(int code, String message, T data) {
        return any(code, message, data);
    }

    /**
     * 构建响应实体
     * @param code 响应码
     * @param message 响应消息
     * @return 响应实体
     */
    public static Result<?> any(int code, String message) {
        return any(code, message, null);
    }

    /**
     * 构建响应实体
     * @param code 响应码
     * @param message 响应消息
     * @param data 响应数据
     * @return 响应实体
     * @param <T> 数据类型
     */
    public static <T> Result<T> any(int code, String message, T data) {
        return Result.<T>builder()
                .code(code)
                .message(message)
                .data(data)
                .build();
    }
}
