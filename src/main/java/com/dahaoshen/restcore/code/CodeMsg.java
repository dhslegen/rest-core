package com.dahaoshen.restcore.code;

/**
 * 错误码与错误消息的顶级接口
 *
 * @author zhaowenhao
 * @since 2022-12-27
 */
public interface CodeMsg {

    /**
     * 获取错误码
     *
     * @return 错误码
     */
    Integer getCode();

    /**
     * 获取错误消息
     *
     * @return 错误消息
     */
    String getMsg();
}
