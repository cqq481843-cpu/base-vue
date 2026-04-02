package com.base.common.core.domain;

import cn.hutool.json.JSONConfig;
import cn.hutool.json.JSONUtil;
import com.base.common.core.exception.IResultCode;
import com.base.common.core.exception.code.DefaultResultCode;
import com.base.common.core.constants.PatternConstants;
import com.base.common.core.utils.ClassUtils;
import com.base.common.core.utils.StringUtils;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;

import java.io.Serial;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;


/** 通用响应结果 */
@Data
@NoArgsConstructor // 无参构造器
@Accessors(chain = true) // 支持链式调用
@JsonInclude(JsonInclude.Include.NON_NULL) // 忽略NULL属性的序列化，节省资源
@Schema(description = "通用响应结果")
@SuppressWarnings("ALL")
@Slf4j
public class Result<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 成功状态码 */
    public static final int SUCCESS_CODE = DefaultResultCode.SUCCESS.getCode();
    
    /** 成功默认消息 */
    public static final String SUCCESS_MSG = DefaultResultCode.SUCCESS.getMsg();

    /** 失败状态码 */
    public static final int ERROR_CODE = DefaultResultCode.FAILURE.getCode();
    
    /** 失败默认消息 */
    public static final String ERROR_MSG = DefaultResultCode.FAILURE.getMsg();

    /** 链路追踪 ID 键名 */
    public static final String TRACE_ID_KEY = "traceId";

    /** 日期格式 */
    private static final String DATE_FORMAT = PatternConstants.DATE_TIME_PATTERN;

    /**
     * JSON 配置对象
     * 用于控制序列化行为：
     * - 设置日期格式为预定义的 DATE_FORMAT
     * - 忽略 null 值，不将其写入 JSON
     * - 将 Long 类型数值转换为字符串输出，避免精度丢失
     */
    private static final JSONConfig JSON_CONFIG = new JSONConfig()
            .setDateFormat(DATE_FORMAT)
            .setIgnoreNullValue(true)
            .setWriteLongAsString(true);

    /** SkyWalking TraceContext 的 traceId 方法 */
    private static final Method SKYWALKING_TRACE_ID_METHOD = ClassUtils.getMethodSafe(
            "org.apache.skywalking.apm.toolkit.trace.TraceContext", "traceId");

    /** SLF4J MDC 的 get 方法 */
    private static final Method MDC_GET_METHOD = ClassUtils.getMethodSafe(
            "org.slf4j.MDC", "get", String.class);

    /** 响应状态码 */
    @Schema(description = "响应状态码", example = "200")
    private int code;

    /** 响应消息 */
    @Schema(description = "响应消息", example = "操作成功")
    private String msg;

    /** 响应数据载体 */
    @Schema(description = "响应数据载体")
    private T data;

    /** 链路追踪 ID */
    @Schema(description = "链路追踪 ID", example = "abc-123-xyz")
    private String traceId;

    /** 响应时间戳（毫秒） */
    @Schema(description = "响应时间戳（毫秒）", example = "1678888888000")
    private long timestamp = System.currentTimeMillis();

    /** 扩展信息集合 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @Schema(description = "扩展信息集合")
    private Map<String, Object> extra;

    /** 生成链路追踪 ID */
    private static String generateTraceId() {
        String traceId = ClassUtils.invokeStaticMethodSafe(SKYWALKING_TRACE_ID_METHOD);
        if (isValidTraceId(traceId)) {
            return traceId;
        }

        traceId = ClassUtils.invokeStaticMethodSafe(MDC_GET_METHOD, TRACE_ID_KEY);
        return isValidTraceId(traceId) ? traceId : null;
    }

    /** 校验链路追踪 ID 是否有效 */
    private static boolean isValidTraceId(String traceId) {
        return traceId != null
                && !traceId.isBlank()
                && !traceId.contains("Ignored")
                && !"N/A".equals(traceId);
    }

    /** 成功响应（无数据） */
    public static <T> Result<T> success() {
        return success(null, SUCCESS_MSG);
    }

    /** 成功响应（带数据） */
    public static <T> Result<T> success(T data) {
        return success(data, SUCCESS_MSG);
    }

    /** 成功响应（带数据和消息） */
    public static <T> Result<T> success(T data, String msg) {
        Result<T> result = new Result<>();
        result.setCode(SUCCESS_CODE);
        result.setMsg(msg);
        result.setData(data);
        result.setTraceId(generateTraceId());
        return result;
    }

    /** 失败响应（默认错误码和消息） */
    public static <T> Result<T> fail() {
        return fail(ERROR_CODE, ERROR_MSG);
    }

    /** 失败响应（带消息） */
    public static <T> Result<T> fail(String msg) {
        return fail(ERROR_CODE, msg);
    }

    /** 失败响应（带状态码和消息） */
    public static <T> Result<T> fail(int code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setTraceId(generateTraceId());
        return result;
    }

    /** 失败响应（带结果码枚举） */
    public static <T> Result<T> fail(IResultCode resultCode) {
        return fail(resultCode.getCode(), resultCode.getMsg());
    }

    /** 失败响应（带结果码枚举和自定义消息） */
    public static <T> Result<T> fail(IResultCode resultCode, String msg) {
        return fail(resultCode.getCode(), msg);
    }

    /** 添加单个扩展信息 */
    public Result<T> addExtra(String key, Object value) {
        if (StringUtils.isNull(this.extra)) {
            this.extra = new HashMap<>();
        }
        this.extra.put(key, value);
        return this;
    }

    /** 添加多个扩展信息 */
    public Result<T> addExtra(Map<String, Object> extras) {
        if (StringUtils.isNull(this.extra)) {
            this.extra = new HashMap<>();
        }
        if (StringUtils.isNotEmpty(extras)) {
            this.extra.putAll(extras);
        }
        return this;
    }

    /** 判断是否成功 */
    @JsonIgnore
    public boolean isSuccess() {
        return this.code == SUCCESS_CODE;
    }

    /** 判断是否失败 */
    @JsonIgnore
    public boolean isError() {
        return !isSuccess();
    }

    /** 判断是否有数据 */
    @JsonIgnore
    public boolean hasData() {
        return this.data != null;
    }

    /** 判断是否成功且有数据 */
    @JsonIgnore
    public boolean isSuccessWithData() {
        return this.isSuccess() && this.hasData();
    }

    /** 转换为 JSON 字符串 */
    @JsonIgnore
    public String toJSON() {
        return JSONUtil.toJsonStr(this, JSON_CONFIG);
    }
}