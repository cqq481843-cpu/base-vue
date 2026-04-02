package com.base.common.web.exception;



import com.base.common.core.domain.Result;
import com.base.common.core.exception.ServiceException;
import com.base.common.core.exception.code.DefaultResultCode;
import com.base.common.core.exception.code.ServiceExceptionCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.stream.Collectors;


/**
 * 全局异常处理器，用于统一处理应用程序中的各种异常。
 * 该类通过@RestControllerAdvice注解标记为全局异常处理组件，
 * 并仅在Servlet类型的Web应用中生效。
 */
@Slf4j
@RestControllerAdvice
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class GlobalExceptionHandler {

    /**
     * 处理业务异常（ServiceException）。
     *
     * @param e       业务异常对象，包含错误码和错误信息
     * @param request 当前HTTP请求对象
     * @return 返回封装后的失败结果，包含错误码和错误信息
     */
    @ExceptionHandler(ServiceException.class)
    public Result<Void> handleServiceException(ServiceException e, HttpServletRequest request) {
        log.warn("业务异常 [{}]: {}", request.getRequestURI(), e.getMessage());
        return Result.fail(e.getCode(), e.getMessage());
    }

    /**
     * 处理方法参数校验失败异常（MethodArgumentNotValidException）。
     * 该异常通常由@Valid注解触发，用于校验请求体中的参数。
     *
     * @param e 方法参数校验异常对象
     * @return 返回封装后的失败结果，包含错误信息
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        // 拼接所有校验失败的错误信息
        String message = e.getBindingResult().getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        log.warn("参数校验失败: {}", message);
        return Result.fail(ServiceExceptionCode.USER_REQUEST_PARAMETER_ERROR, message);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<Void> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        log.warn("未携带有效请求参数: {}", e.getMessage());
        return Result.fail(ServiceExceptionCode.REQUIRED_PARAMETER_MISSING);
    }


    /**
     * 处理参数绑定失败异常（BindException）。
     * 该异常通常发生在请求参数与目标对象绑定失败时。
     *
     * @param e 参数绑定异常对象
     * @return 返回封装后的失败结果，包含错误信息
     */
    @ExceptionHandler(BindException.class)
    public Result<Void> handleBindException(BindException e) {
        // 拼接所有绑定失败的错误信息
        String message = e.getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        log.warn("参数绑定失败: {}", message);
        return Result.fail(ServiceExceptionCode.USER_REQUEST_PARAMETER_ERROR, message);
    }

    /**
     * 处理约束违反异常（ConstraintViolationException）。
     * 该异常通常由Bean Validation API触发，用于校验方法参数或字段。
     *
     * @param e 约束违反异常对象
     * @return 返回封装后的失败结果，包含错误信息
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public Result<Void> handleConstraintViolationException(ConstraintViolationException e) {
        // 拼接所有约束违反的错误信息
        String message = e.getConstraintViolations().stream()
                .map(ConstraintViolation::getMessage)
                .collect(Collectors.joining("; "));
        log.warn("参数校验失败: {}", message);
        return Result.fail(ServiceExceptionCode.USER_REQUEST_PARAMETER_ERROR, message);
    }

    /**
     * 处理未找到处理器异常（NoHandlerFoundException）。
     * 该异常通常发生在请求路径无法匹配到任何控制器方法时。
     *
     * @param e       未找到处理器异常对象
     * @param request 当前HTTP请求对象
     * @return 返回封装后的失败结果，提示请求路径不存在
     */
    @ExceptionHandler(NoHandlerFoundException.class)
    public Result<Void> handleNoHandlerFoundException(NoHandlerFoundException e, HttpServletRequest request) {
        log.warn("路径不存在 [{}]: {}", request.getRequestURI(), e.getMessage());
        return Result.fail(ServiceExceptionCode.USER_SERVICE_REQUEST_EXCEPTION, "请求路径不存在: " + request.getRequestURI());
    }

    /**
     * 处理HTTP请求方法不支持异常（HttpRequestMethodNotSupportedException）。
     * 该异常通常发生在请求使用了不被支持的HTTP方法时。
     *
     * @param e       HTTP请求方法不支持异常对象
     * @param request 当前HTTP请求对象
     * @return 返回封装后的失败结果，提示不支持的请求方法
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Result<Void> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException e, HttpServletRequest request) {
        log.warn("不支持的请求方式 [{}]: {}", request.getRequestURI(), e.getMethod());
        return Result.fail(ServiceExceptionCode.USER_SERVICE_REQUEST_EXCEPTION, "不支持 '" + e.getMethod() + "' 请求");
    }

    /**
     * 处理运行时异常（RuntimeException）。
     * 该异常是系统运行过程中发生的未预期错误。
     *
     * @param e       运行时异常对象
     * @param request 当前HTTP请求对象
     * @return 返回封装后的失败结果，表示系统内部错误
     */
    @ExceptionHandler(RuntimeException.class)
    public Result<Void> handleRuntimeException(RuntimeException e, HttpServletRequest request) {
        log.error("系统运行时异常 [{}]: ", request.getRequestURI(), e);
        return Result.fail(DefaultResultCode.ERROR);
    }

    /**
     * 处理通用异常（Exception）。
     * 作为兜底异常处理器，捕获所有未被其他处理器处理的异常。
     *
     * @param e       异常对象
     * @param request 当前HTTP请求对象
     * @return 返回封装后的失败结果，表示操作失败
     */
    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception e, HttpServletRequest request) {
        log.error("系统未知异常 [{}]: ", request.getRequestURI(), e);
        return Result.fail(DefaultResultCode.UnKNOWN);
    }

}
