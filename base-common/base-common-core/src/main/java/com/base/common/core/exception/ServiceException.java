package com.base.common.core.exception;


import com.base.common.core.exception.code.DefaultResultCode;
import lombok.Getter;

import java.io.Serial;



/**
 * 业务异常类
 */
@Getter
public class ServiceException extends RuntimeException {

    /**
     * 序列化版本 UID
     */
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 错误码
     */
    private final int code;

    /**
     * 错误消息
     */
    private final String msg;

    /**
     * 使用结果码构造异常
     *
     * @param resultCode 结果码
     */
    public ServiceException(IResultCode resultCode) {
        super(resultCode.getMsg());
        this.code = resultCode.getCode();
        this.msg = resultCode.getMsg();
    }

    /**
     * 使用结果码和自定义消息构造异常
     *
     * @param resultCode 结果码
     * @param msg 自定义消息
     */
    public ServiceException(IResultCode resultCode, String msg) {
        super(msg);
        this.code = resultCode.getCode();
        this.msg = msg;
    }

    /**
     * 使用错误码和消息构造异常
     *
     * @param code 错误码
     * @param msg 错误消息
     */
    public ServiceException(int code, String msg) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }

    /**
     * 使用默认错误码构造异常
     *
     * @param msg 错误消息
     */
    public ServiceException(String msg) {
        super(msg);
        this.code = DefaultResultCode.FAILURE.getCode();
        this.msg = msg;
    }

    /**
     * 使用消息和错误码构造异常
     *
     * @param msg 错误消息
     * @param code 错误码
     */
    public ServiceException(String msg, int code) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }
}
