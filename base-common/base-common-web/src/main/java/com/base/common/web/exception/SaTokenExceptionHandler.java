package com.base.common.web.exception;

import cn.dev33.satoken.exception.*;
import cn.hutool.http.HttpStatus;

import com.base.common.core.constants.SecurityConstants;
import com.base.common.core.domain.Result;
import com.base.common.core.exception.code.DefaultResultCode;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * Sa-Token 专属全局异常处理器
 */
@Slf4j
@RestControllerAdvice
@Order(Ordered.HIGHEST_PRECEDENCE)
public class SaTokenExceptionHandler {

    private static final Map<String, String> NOT_LOGIN_MESSAGE_MAP = new HashMap<>() {{
        put(NotLoginException.NOT_TOKEN, SecurityConstants.NOT_TOKEN);
        put(NotLoginException.INVALID_TOKEN, SecurityConstants.INVALID_TOKEN);
        put(NotLoginException.TOKEN_TIMEOUT, SecurityConstants.TOKEN_TIMEOUT);
        put(NotLoginException.BE_REPLACED, SecurityConstants.BE_REPLACED);
        put(NotLoginException.KICK_OUT, SecurityConstants.KICK_OUT);
        put(NotLoginException.TOKEN_FREEZE, SecurityConstants.TOKEN_FREEZE);
        put(NotLoginException.NO_PREFIX, SecurityConstants.NO_PREFIX);
    }};

    @ExceptionHandler(NotLoginException.class)
    public Result<Void> handleNotLoginException(NotLoginException e, HttpServletRequest request) {
        String message = NOT_LOGIN_MESSAGE_MAP.getOrDefault(e.getType(), SecurityConstants.DEFAULT);
        log.info("【认证拦截】未登录访问 URI: {}, 原因: {}", request.getRequestURI(), message);
        return Result.fail(HttpStatus.HTTP_UNAUTHORIZED, message);
    }

    @ExceptionHandler(NotPermissionException.class)
    public Result<Void> handleNotPermissionException(NotPermissionException e, HttpServletRequest request) {
        log.warn("【权限拦截】用户无权访问 URI: {}, 缺少权限码: {}", request.getRequestURI(), e.getPermission());
        return Result.fail(HttpStatus.HTTP_FORBIDDEN, SecurityConstants.NOT_PERMISSION);
    }

    @ExceptionHandler(NotRoleException.class)
    public Result<Void> handleNotRoleException(NotRoleException e, HttpServletRequest request) {
        log.warn("【角色拦截】用户无权访问 URI: {}, 缺少角色: {}", request.getRequestURI(), e.getRole());
        return Result.fail(HttpStatus.HTTP_FORBIDDEN, SecurityConstants.NOT_ROLE);
    }

    @ExceptionHandler(DisableServiceException.class)
    public Result<Void> handleDisableServiceException(DisableServiceException e) {
        log.warn("【封禁拦截】账号被限制服务，封禁服务：{}, 剩余解封时间：{} 秒", e.getService(), e.getDisableTime());
        return Result.fail(HttpStatus.HTTP_FORBIDDEN, SecurityConstants.TOKEN_DISABLED);
    }

    @ExceptionHandler(SaTokenException.class)
    public Result<Void> handleSaTokenException(SaTokenException e, HttpServletRequest request) {
        log.error("【Sa-Token 框架异常】URI: {}, Code: {}, Message: {}", request.getRequestURI(), e.getCode(), e.getMessage());
        if (e.getCode() >= 11001 && e.getCode() <= 11016) {
            return Result.fail(HttpStatus.HTTP_UNAUTHORIZED, SecurityConstants.INVALID_TOKEN);
        }
        return Result.fail(DefaultResultCode.FAILURE, SecurityConstants.SECURITY_FALSE);
    }
}
