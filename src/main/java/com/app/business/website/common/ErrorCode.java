package com.app.business.website.common;

public enum ErrorCode {

    SUCCESS(0, "success"),

    // 2xxxx 认证授权
    UNAUTHORIZED(20001, "未登录或登录已过期"),
    FORBIDDEN(20002, "无权限访问"),

    // 1xxxx 客户端业务错误
    USER_NOT_FOUND(10101, "用户不存在"),
    USER_PASSWORD_ERROR(10102, "用户名或密码错误"),
    USER_ALREADY_EXISTS(10103, "用户已存在"),
    PARAM_INVALID(10001, "参数非法"),

    // 3xxxx 资源错误
    RESOURCE_NOT_FOUND(30001, "资源未找到"),
    METHOD_NOT_ALLOWED(30002, "请求方法不支持"),

    // 5xxxx 系统错误
    SYSTEM_ERROR(50000, "系统内部错误");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() { return code; }
    public String getMessage() { return message; }
}

