package com.zeeyeh.aletheia.common.web.advice;

import com.zeeyeh.aletheia.common.core.constants.ErrorCode;
import com.zeeyeh.aletheia.common.core.entity.Result;
import com.zeeyeh.aletheia.common.core.entity.Results;
import com.zeeyeh.aletheia.common.core.exception.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.skywalking.apm.toolkit.trace.TraceContext;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;


/**
 * 全局异常处理器
 */
@RestControllerAdvice
public class GlobalExceptionHandlerAdvice {

    private static final Log log = LogFactory.getLog(GlobalExceptionHandlerAdvice.class);

    /**
     * 业务异常
     * @param e 异常类
     * @param request 请求
     * @return 响应结果
     */
    @ExceptionHandler(BusinessException.class)
    public Result<?> handlerBusinessException(BusinessException e, HttpServletRequest request, HttpServletResponse response) {
        log.warn(String.format("业务异常: %s - %s", request.getRequestURI(), e.getMessage()));
        return buildResponse(e.getCode(), e.getMessage(), response);
    }

    /**
     * 参数校验异常
     * @param e 异常类
     * @return 响应结果
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<?> handlerValidationException(MethodArgumentNotValidException e, HttpServletResponse response) {
        String message = e.getBindingResult().getFieldErrors().stream()
                        .map(FieldError::getDefaultMessage)
                                .collect(Collectors.joining("; "));
        log.warn(String.format("参数校验异常： %s", message));
        return buildResponse(ErrorCode.PARAM_ERROR.getCode(), message, response);
    }

    /**
     * 参数绑定异常
     * @param e 异常类
     * @return 响应结果
     */
    @ExceptionHandler(BindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<?> handleBindException(BindException e, HttpServletResponse response) {
        String message = e.getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        log.warn(String.format("参数绑定异常： %s", message));
        return buildResponse(ErrorCode.PARAM_ERROR.getCode(), message, response);
    }

    /**
     * 缺少参数异常
     * @param e 异常类
     * @return 响应结果
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<?> handlerMissingParamException(MissingServletRequestParameterException e, HttpServletResponse response) {
        String message = "缺少参数： " + e.getParameterName();
        log.warn(String.format("缺少参数异常： %s", message));
        return buildResponse(ErrorCode.PARAM_ERROR.getCode(), message, response);
    }

    /**
     * 非法参数异常
     * @param e 异常类
     * @return 响应结果
     */
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<?> handlerIllegalArgumentException(IllegalArgumentException e, HttpServletResponse response) {
        log.warn(String.format("非法参数异常：%s", e.getMessage()));
        return buildResponse(ErrorCode.PARAM_ERROR.getCode(), e.getMessage(), response);
    }

    /**
     * 其他异常
     * @param e 异常类
     * @param request 请求
     * @return 响应结果
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<?> handlerException(Exception e, HttpServletRequest request, HttpServletResponse response) {
        log.error(String.format("未知异常: %s - %s", request.getRequestURI(), e.getMessage()), e);
        return buildResponse(ErrorCode.SERVICE_ERROR.getCode(), "系统错误", response);
    }

    private Result<?> buildResponse(int code, String message, HttpServletResponse response) {
        String traceId = TraceContext.traceId();
        if (!response.containsHeader("X-Trace-Id")) {
            response.setHeader("X-Trace-Id", traceId);
        }
        return Results.error(code, message, null);
    }
}
