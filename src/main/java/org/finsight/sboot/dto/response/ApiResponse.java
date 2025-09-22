// src/main/java/org/finance/dto/ApiResponse.java
package org.finsight.sboot.dto.response;

import lombok.Data;
import org.springframework.data.domain.Page;

import java.io.Serializable;

@Data
public class ApiResponse<T> implements Serializable {
    private int code;
    private T data;
    private String message;
    private long timestamp;

    public ApiResponse() {
        this.timestamp = System.currentTimeMillis();
    }

    public ApiResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
        this.timestamp = System.currentTimeMillis();
    }

    // 成功响应
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(200, data, "Success");
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(200, data, message);
    }

    // 失败响应
    public static <T> ApiResponse<T> error(int code, String message) {
        return new ApiResponse<>(code, null, message);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(500, null, message);
    }

    // 空数据响应
    public static <T> ApiResponse<T> empty() {
        return new ApiResponse<>(200, null, "No data found");
    }

    // 分页数据响应
    public static <T> ApiResponse<Page<T>> success(org.springframework.data.domain.Page<T> page) {
        return new ApiResponse<>(200, page, "Success");
    }

    public static final int SUCCESS = 200;
    public static final int BAD_REQUEST = 400;
    public static final int UNAUTHORIZED = 401;
    public static final int FORBIDDEN = 403;
    public static final int NOT_FOUND = 404;
    public static final int INTERNAL_SERVER_ERROR = 500;
}