package com.dahaoshen.restcore.code;

/**
 * 通用响应码。业务码请由消费方自行 implements {@link CodeMsg} 扩展。
 *
 * @author zhaowenhao
 * @since 2022-12-27
 */
public enum ResponseCode implements CodeMsg {

    SUCCESS(0, "操作成功"),
    FAIL(1, "操作失败"),

    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录或登录已失效"),
    FORBIDDEN(403, "无访问权限"),
    NOT_FOUND(404, "请求资源不存在"),
    METHOD_NOT_ALLOWED(405, "请求方法不被允许"),
    SERVER_ERROR(500, "服务器内部错误");

    /**
     * 错误码
     */
    private final Integer code;

    /**
     * 错误消息
     */
    private final String msg;

    ResponseCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    @Override
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMsg() {
        return msg;
    }
}
