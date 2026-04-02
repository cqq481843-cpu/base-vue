package com.base.common.security.utils;


import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.http.HttpStatus;
import com.base.common.core.constants.SecurityConstants;
import com.base.common.core.exception.ServiceException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

/**
 * 用户上下文工具类（单体应用版）
 * 架构规范：
 * 1. 直接使用 StpUtil.getLoginId() 获取当前用户 ID，不走 HTTP Header（单体应用无网关透传）。
 * 2. 职责：获取当前操作人的业务数据（ID/Name）。
 */
@Slf4j
public class ContextUtils {

    private static final String SYSTEM_OPERATOR = "system";

    /**
     * 获取当前操作用户的 ID
     *
     * @return 用户 ID
     * @throws ServiceException 如果上下文中没有用户信息
     */
    public static Long getUserId() {
        try {
            Object loginId = StpUtil.getLoginId();
            if (loginId == null) {
                throw new ServiceException(HttpStatus.HTTP_UNAUTHORIZED, SecurityConstants.INVALID_USER_SESSION);
            }
            return Long.parseLong(loginId.toString());
        } catch (NumberFormatException e) {
            log.error("用户上下文数据异常：loginId 无法转换为 Long 型");
            throw new ServiceException(HttpStatus.HTTP_UNAUTHORIZED, SecurityConstants.DATA_FORMAT_ABNORMALITY);
        }
    }

    /**
     * 获取当前操作用户的账号名（安全降级版）
     *
     * @return 账号名，非 Web 环境返回 system
     */
    public static String getUserName() {
        try {
            Object loginId = StpUtil.getLoginId();
            if (loginId == null) {
                return SYSTEM_OPERATOR;
            }
            Object userName = StpUtil.getSession().get("userName");
            if (userName != null) {
                return userName.toString();
            }
            return SYSTEM_OPERATOR;
        } catch (Exception e) {
            log.warn("获取当前用户名失败，降级为 {}", SYSTEM_OPERATOR);
            return SYSTEM_OPERATOR;
        }
    }

    /**
     * 获取当前请求的 HttpServletRequest 对象
     */
    public static HttpServletRequest getRequest() {
        try {
            RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
            if (attributes == null) {
                throw new ServiceException(HttpStatus.HTTP_INTERNAL_ERROR, SecurityConstants.REQUEST_CONTEXT__LOST);
            }
            return ((ServletRequestAttributes) attributes).getRequest();
        } catch (Exception e) {
            log.error("获取 HttpServletRequest 异常", e);
            throw new ServiceException(HttpStatus.HTTP_INTERNAL_ERROR, SecurityConstants.REQUEST_CONTEXT__LOST);
        }
    }

    /**
     * 判断当前用户是否为管理员
     *
     * @return true 如果当前用户是管理员
     */
    public static boolean isAdmin() {
        Long userId = getUserId();
        return SecurityConstants.ADMIN_USER_ID == userId;
    }

    /**
     * 判断指定用户 ID 是否为管理员
     *
     * @param userId 用户 ID
     * @return true 如果指定用户是管理员
     */
    public static boolean isAdmin(long userId) {
        return SecurityConstants.ADMIN_USER_ID == userId;
    }
}
