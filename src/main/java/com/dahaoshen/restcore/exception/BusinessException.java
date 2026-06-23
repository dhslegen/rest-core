package com.dahaoshen.restcore.exception;

import com.dahaoshen.restcore.code.CodeMsg;
import com.dahaoshen.restcore.code.ResponseCode;
import com.dahaoshen.restcore.internal.MessageFormatter;
import lombok.Getter;

/**
 * 业务异常类，用于封装业务层错误信息和错误码。
 * <p>
 * 此类支持使用模板构建错误消息，借鉴 org.slf4j.Logger 的机制。
 * 可以在错误消息中使用 {} 作为占位符，并提供对应的参数来填充。
 * </p>
 *
 * <pre>
 * 示例：
 * throw new BusinessException("获取 fid 对应的输入流时发生错误，fid {}: {}", fid, e.getMessage());
 * </pre>
 *
 * @author zhaowenhao
 * @since 2022-12-27
 */
@Getter
public class BusinessException extends RuntimeException {

    /**
     * 使用固定 serialVersionUID 保证序列化互操作性。
     */
    private static final long serialVersionUID = -3042686055658047285L;

    private static final int DEFAULT_ERROR_CODE = ResponseCode.FAIL.getCode();

    /**
     * 错误码
     */
    private final Integer code;

    /**
     * 默认构造函数，使用默认错误码。
     *
     * @param message 错误消息
     */
    public BusinessException(String message) {
        this(DEFAULT_ERROR_CODE, message);
    }

    /**
     * 通过错误码与错误消息接口的实现类构建业务异常，一般为 ResponseCode。
     *
     * @param codeMsg 错误码与错误消息接口的实现类
     * @see ResponseCode
     */
    public BusinessException(CodeMsg codeMsg) {
        this(codeMsg.getCode(), codeMsg.getMsg());
    }

    /**
     * 通过错误码与错误消息构建业务异常。
     *
     * @param code    错误码
     * @param message 错误消息
     */
    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 通过错误消息和参数构建业务异常，使用默认错误码。
     * 错误消息可以使用 {} 作为占位符，并提供对应的参数来填充。
     *
     * @param message 错误消息，支持占位符 {}
     * @param args    用于填充占位符的参数
     */
    public BusinessException(String message, Object... args) {
        this(DEFAULT_ERROR_CODE, message, args);
    }

    /**
     * 通过错误码、错误消息和参数构建业务异常。
     * 错误消息可以使用 {} 作为占位符，并提供对应的参数来填充。
     *
     * @param code    错误码
     * @param message 错误消息，支持占位符 {}
     * @param args    用于填充占位符的参数
     */
    public BusinessException(int code, String message, Object... args) {
        super(MessageFormatter.format(message, args));
        this.code = code;
    }

    /**
     * 通过异常构建业务异常，使用默认错误码。
     *
     * @param cause 捕获的异常
     */
    public BusinessException(Throwable cause) {
        this(DEFAULT_ERROR_CODE, cause.getMessage(), cause);
    }

    /**
     * 通过错误消息和异常构建业务异常，使用默认错误码。
     * 错误消息可以使用 {} 作为占位符，占位符只能有 0 个或 1 个，将被 cause.getMessage() 填充。
     *
     * @param message 错误消息，支持占位符 {}
     * @param cause   触发异常
     */
    public BusinessException(String message, Throwable cause) {
        this(DEFAULT_ERROR_CODE, message, cause);
    }

    /**
     * 通过错误码、错误消息和异常构建业务异常。
     * 错误消息可以使用 {} 作为占位符，占位符只能有 0 个或 1 个，将被 cause.getMessage() 填充。
     *
     * @param code    错误码
     * @param message 错误消息，支持占位符 {}
     * @param cause   触发异常
     */
    public BusinessException(int code, String message, Throwable cause) {
        super(MessageFormatter.format(message, cause != null ? cause.getMessage() : ""), cause);
        this.code = code;
    }
}
