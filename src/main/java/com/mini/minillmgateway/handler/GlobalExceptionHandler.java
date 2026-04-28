package com.mini.minillmgateway.handler;

import com.mini.minillmgateway.dto.Result;
import com.mini.minillmgateway.exception.RateLimitException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RateLimitException.class)
    @ResponseStatus(HttpStatus.TOO_MANY_REQUESTS) // 返回 HTTP 429 状态码
    public Result<Void> handleRateLimit(RateLimitException e) {
        return Result.error(429, e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleException(Exception e) {
        e.printStackTrace(); // 生产环境应记录日志
        return Result.error(500, "服务器内部错误");
    }
}