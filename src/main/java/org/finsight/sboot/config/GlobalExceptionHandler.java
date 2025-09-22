// GlobalExceptionHandler.java
package org.finsight.sboot.config;

import jakarta.servlet.http.HttpServletRequest;
import org.finsight.sboot.dto.response.ApiResponse;
import org.finsight.sboot.exception.BusinessException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice(basePackages = "org.finance.controller")
public class GlobalExceptionHandler {

    // 处理业务异常
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<?> handleException(Exception e, HttpServletRequest request) {
        e.printStackTrace();
        return ApiResponse.error(ApiResponse.INTERNAL_SERVER_ERROR, e.getMessage());
    }

    // 处理空指针异常
    @ExceptionHandler(NullPointerException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<?> handleNullPointerException(NullPointerException e) {
        e.printStackTrace();
        return ApiResponse.error(ApiResponse.INTERNAL_SERVER_ERROR, "数据不存在或为空");
    }

    // 处理自定义业务异常（如果有的话）
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<?> handleBusinessException(BusinessException e) {
        e.printStackTrace();
        return ApiResponse.error(ApiResponse.BAD_REQUEST, e.getMessage());
    }
}