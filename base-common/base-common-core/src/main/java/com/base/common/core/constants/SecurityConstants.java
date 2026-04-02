package com.base.common.core.constants;

/**
 * 常量定义类，用于存储系统中常见的错误信息、请求头字段以及权限相关常量。
 */
public class SecurityConstants {

    // ----------------------------- 错误信息常量 ----------------------------- //
    /** 未知异常 */
    public static final String UNKNOWN = "未知异常";

    /** 用户未登录或身份凭证丢失 */
    public static final String NOT_TOKEN = "您尚未登录或身份凭证已丢失，请先登录";

    /** 登录凭证无效 */
    public static final String INVALID_TOKEN = "您的登录凭证无效，请重新登录";

    /** 登录状态已过期 */
    public static final String TOKEN_TIMEOUT = "您的登录状态已过期，为了安全请重新登录";

    /** 账号在其他设备登录 */
    public static final String BE_REPLACED = "您的账号已在其他设备或浏览器登录，您已被迫下线";

    /** 被管理员强制下线 */
    public static final String KICK_OUT = "您已被系统管理员强制下线";

    /** 账号被冻结 */
    public static final String TOKEN_FREEZE = "您的账号当前处于冻结状态，请联系管理员";

    /** 账号被封禁 */
    public static final String TOKEN_DISABLED = "您的账号或对应服务已被封禁，暂无法操作";

    /** 身份验证凭证格式不正确 */
    public static final String NO_PREFIX = "身份验证凭证格式不正确，请重新登录";

    /** 访问未授权 */
    public static final String DEFAULT = "当前访问未授权，请登录后再试";

    /** 没有操作权限 */
    public static final String NOT_PERMISSION = "对不起，您没有操作该功能的权限";

    /** 角色级别不足 */
    public static final String NOT_ROLE = "对不起，您的角色级别不足，无法操作";

    /** 请求上下文丢失 */
    public static final String REQUEST_CONTEXT__LOST = "请求上下文丢失";

    /** 无效的用户会话或请求被非法篡改 */
    public static final String INVALID_USER_SESSION = "无效的用户会话或请求被非法篡改";

    /** 用户身份数据格式异常 */
    public static final String DATA_FORMAT_ABNORMALITY = "用户身份数据格式异常";

    /** 安全服务内部异常 */
    public static final String SECURITY_FALSE = "系统安全组件异常，请联系管理员";

    // ----------------------------- 请求头字段常量 ----------------------------- //
    /** 用户ID请求头 */
    public static final String HEADER_USER_ID = "X-User-Id";

    /** 用户名请求头 */
    public static final String HEADER_USER_NAME = "X-User-Name";

    /** 客户端IP地址 */
    public static final String HEADER_CLIENT_IP = "X-Client-IP";

    /** 转发客户端IP地址 */
    public static final String HEADER_FORWARDED_FOR = "X-Forwarded-For";

    /** 真实客户端IP地址 */
    public static final String HEADER_REAL_IP = "X-Real-IP";

    /** 令牌的前缀。格式为 "Bearer <token>"，其中 "Bearer " 是此常量的值 */
    public static final String TOKEN_PREFIX = "Bearer ";

    // ----------------------------- 权限相关常量 ----------------------------- //
    /** 管理员角色标识 */
    public static final String ADMIN_ROLE_KEY = "admin";

    /** 全部权限标识 */
    public static final String ALL_PERMISSION = "*:*:*";

    /** 管理员用户ID */
    public static final long ADMIN_USER_ID = 100L;

    /** 仅供内部服务路径 */
    public static final String INNER_PATH = "/inner/";

    /**
     * 排除路径（单体应用，不需要通配符前缀）
     */
    public static final String[] EXCLUDE_PATH_V = {
            // ========== 1. 认证核心业务 ==========
            "/v1/auth/login",
            "/v1/auth/register",
            "/v1/auth/captcha",
            // ========== 2. 接口文档 (Swagger/Knife4j) ==========
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/swagger-resources/**",
            "/v2/api-docs",
            "/v3/api-docs",
            "/v3/api-docs/**",
            "/doc.html",
            "/webjars/**",
            // ========== 3. 服务监控与静态资源 ==========
            "/actuator/**",
            "/favicon.ico",
            "/error"
    };
    /** 网关层排除的无需认证路径（支持通配符） */
    public static final String[] EXCLUDE_PATH_GATEWAY = {
            // ========== 1. 认证核心业务 ==========
            "/*/v1/auth/login",
            "/*/v1/auth/register",
            "/*/v1/auth/captcha",
            // ========== 2. 接口文档 (Swagger/Knife4j) ==========
            "/*/swagger-ui.html",
            "/*/swagger-ui/**",
            "/*/swagger-resources/**",
            "/*/v2/api-docs",
            "/*/v3/api-docs",
            "/*/v3/api-docs/**",
            "/*/doc.html/**",
            "/*/webjars/**",
            // ========== 3. 服务监控与静态资源 ==========
            "/*/actuator/**",
            "/*/favicon.ico",
            "/*/error"
    };

    /** 服务层排除的无需认证路径 */
    public static final String[] EXCLUDE_PATH = {
            // ========== 1. 认证核心业务 ==========
            "/auth/login",
            "/auth/register",
            "/auth/captcha",

            "/base/**",

            // ========== 2. 接口文档 (Swagger/Knife4j) ==========
            "/swagger-ui.html",
            "/swagger-ui/**",
            "/swagger-resources/**",
            "/v2/api-docs",
            "/v3/api-docs",
            "/v3/api-docs/**",
            "/doc.html/**",
            "/webjars/**",
            // ========== 3. 服务监控与静态资源 ==========
            "/actuator/**",
            "/favicon.ico",
            "/error"
    };
}
