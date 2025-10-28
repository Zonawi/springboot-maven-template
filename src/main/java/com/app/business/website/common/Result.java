package com.app.business.website.common;

public record Result<T>(int code, String msg, T data) {

    /** 成功（无数据）*/
    public static <T> Result<T> ok() {
        return new Result<>(0, "success", null);
    }

    /** 成功（有数据）*/
    public static <T> Result<T> ok(T data) {
        return new Result<>(0, "success", data);
    }

    /** 失败（自定义code、msg）*/
    public static <T> Result<T> fail(int code, String msg) {
        return new Result<>(code, msg, null);
    }

    /** 使用业务枚举 */
    public static <T> Result<T> fail(ErrorCode errorCode) {
        return new Result<>(errorCode.getCode(), errorCode.getMessage(), null);
    }
}
