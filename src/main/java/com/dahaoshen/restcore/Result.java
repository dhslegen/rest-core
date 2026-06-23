package com.dahaoshen.restcore;

import com.dahaoshen.restcore.code.ResponseCode;
import com.dahaoshen.restcore.exception.BusinessException;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

/**
 * 响应包装体
 *
 * @author zhaowenhao
 * @since 2022-12-27
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> implements Serializable {

    /**
     * 响应状态码
     */
    private Integer code;

    /**
     * 响应消息
     */
    private String msg;

    /**
     * 响应数据
     */
    @SuppressWarnings("java:S1948")
    private T data;

    /**
     * 获取当前时间戳，单位为毫秒
     *
     * @return 当前时间戳，单位为毫秒
     */
    public long getTimestamp() {
        return System.currentTimeMillis();
    }

    public static <T> Result<T> ok() {
        return of(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMsg(), null);
    }

    public static <T> Result<T> ok(T data) {
        return of(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMsg(), data);
    }

    public static <T> Result<T> ok(T data, String msg) {
        return of(ResponseCode.SUCCESS.getCode(), msg, data);
    }

    public static <T> Result<T> fail() {
        return of(ResponseCode.FAIL.getCode(), ResponseCode.FAIL.getMsg(), null);
    }

    public static <T> Result<T> fail(String msg) {
        return of(ResponseCode.FAIL.getCode(), msg, null);
    }

    public static <T> Result<T> fail(int code, String msg) {
        return of(code, msg, null);
    }

    public static <T> Result<T> fail(ResponseCode responseCode) {
        return of(responseCode.getCode(), responseCode.getMsg(), null);
    }

    public static <T> Result<T> of(int code, String msg, T data) {
        return new Result<>(code, msg, data);
    }

    /**
     * 判断是否成功
     *
     * @return 是否成功
     */
    @JsonIgnore
    public boolean isSuccess() {
        return isSuccess(code);
    }

    @JsonIgnore
    public boolean isError() {
        return !isSuccess();
    }

    // ========= 和 Exception 异常体系集成 =========

    /**
     * 判断是否有异常。如果有，则抛出 {@link BusinessException} 异常
     */
    public void check() throws BusinessException {
        check(code, msg);
    }

    /**
     * 判断是否有异常。如果有，则抛出 {@link BusinessException} 异常
     * 如果没有，则返回 {@link #data} 数据
     */
    @JsonIgnore
    public T getCheckedData() {
        return getCheckedData(code, msg, data);
    }

    // ========= 静态方法，方便判断非本类的结果对象是否成功 =========

    /**
     * 断是否有异常。如果有，则抛出 {@link BusinessException} 异常
     *
     * @param code 状态码
     * @param msg  消息
     * @throws BusinessException 如果不成功，则抛出异常
     */
    public static void check(Integer code, String msg) throws BusinessException {
        if (isSuccess(code)) {
            return;
        }
        // 业务异常
        throw new BusinessException(code, msg);
    }

    /**
     * 判断是否有异常。如果有，则抛出 {@link BusinessException} 异常
     * 如果没有，则返回 {@link #data} 数据
     *
     * @param code 状态码
     * @param msg  消息
     * @param data 数据
     * @return 数据
     */
    public static <T> T getCheckedData(Integer code, String msg, T data) {
        check(code, msg);
        return data;
    }

    /**
     * 是否错误
     *
     * @param code 状态码
     * @return 是否错误
     */
    public boolean isError(Integer code) {
        return !isSuccess(code);
    }

    /**
     * 判断是否成功
     *
     * @param code 状态码
     * @return 是否成功
     */
    public static boolean isSuccess(Integer code) {
        return Objects.equals(code, ResponseCode.SUCCESS.getCode());
    }
}
