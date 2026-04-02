package com.base.common.core.exception;


/**
 * 结果码接口，用于定义统一的返回状态码和消息。
 */
public interface IResultCode {

    /**
     * 获取状态码。
     *
     * @return 状态码
     */
    int getCode();

    /**
     * 获取描述消息。
     *
     * @return 描述消息
     */
    String getMsg();
}