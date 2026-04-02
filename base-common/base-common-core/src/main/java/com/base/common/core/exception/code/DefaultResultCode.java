package com.base.common.core.exception.code;



import com.base.common.core.exception.IResultCode;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 默认结果代码枚举
 * 定义了系统中常见的操作结果状态码和描述信息
 */
@Getter
@AllArgsConstructor 
public enum DefaultResultCode implements IResultCode {

    SUCCESS(200,"操作成功"),

    FAILURE(500,"系统繁忙，请稍后再试"),

    ERROR(500,"系统执行错误"),

    UnKNOWN(500,"未知异常");


    private final int code;
    private final String msg;

}
