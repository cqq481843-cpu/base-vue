package com.base.common.security.filter;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.http.HttpStatus;

import com.base.common.core.constants.SecurityConstants;
import com.base.common.core.domain.Result;
import com.base.common.core.exception.ServiceException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.Ordered;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * 全局安全认证过滤器 (Servlet 版)
 * 采用 OncePerRequestFilter 确保每次请求只执行一次过滤逻辑
 */
@Slf4j
@Component
public class GlobalAuthFilter extends OncePerRequestFilter implements Ordered {

    /**
     * 未登录异常细分状态字典映射
     */
    private static final Map<String, String> NOT_LOGIN_MESSAGE_MAP = Map.of(
            NotLoginException.NOT_TOKEN, SecurityConstants.NOT_TOKEN,
            NotLoginException.INVALID_TOKEN, SecurityConstants.INVALID_TOKEN,
            NotLoginException.TOKEN_TIMEOUT, SecurityConstants.TOKEN_TIMEOUT,
            NotLoginException.BE_REPLACED, SecurityConstants.BE_REPLACED,
            NotLoginException.KICK_OUT, SecurityConstants.KICK_OUT,
            NotLoginException.TOKEN_FREEZE, SecurityConstants.TOKEN_FREEZE,
            NotLoginException.NO_PREFIX, SecurityConstants.NO_PREFIX
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws IOException {

        String path = request.getRequestURI();
        // 建议将日常请求日志降级为 debug，避免生产环境日志泛滥
        log.info("【全局安全过滤器】接收请求：{}", path);

        try {
            // 核心路由与鉴权规则匹配
            SaRouter.match("/**")
                    .notMatch(SecurityConstants.EXCLUDE_PATH)
                    .check(r -> {
                        // 拦截内部微服务/模块特有路径
                        if (path.contains(SecurityConstants.INNER_PATH)) {
                            log.warn("【安全防御】拦截到非法访问内部接口：{}", path);
                            // 注意：由于脱离了网关，UserExceptionCode可能不存在，这里直接使用字符串或你定义的Code
                            throw new ServiceException("请求路径非法或为内部受保护接口，拒绝访问");
                        }
                        // 校验登录状态
                        StpUtil.checkLogin();
                    });

            // 鉴权通过，将请求放行到 Controller 或下一个过滤器
            filterChain.doFilter(request, response);

        } catch (Throwable e) {
            // 捕获异常，阻断请求，并向前端响应 JSON
            handleException(response, e);
        }
    }

    /**
     * 异常处理与 JSON 响应封装
     */
    private void handleException(HttpServletResponse response, Throwable e) throws IOException {
        // 如果响应已经提交（例如其他地方已经写了流），则放弃处理，防止 IllegalStateException
        if (response.isCommitted()) {
            return;
        }

        // 【关键】设置 Servlet 响应类型和编码，防止前端出现中文乱码
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        String msg = e != null ? e.getMessage() : SecurityConstants.UNKNOWN;

        log.info("Sa-Token 认证过滤器拦截非法请求：{}", msg);
        Result<Object> result = Result.fail();

        // 利用 JDK 21 的模式匹配 Switch (Pattern Matching for switch) 极速分发异常
        switch (e) {
            case NotLoginException nle -> {
                String message = NOT_LOGIN_MESSAGE_MAP.getOrDefault(nle.getType(), SecurityConstants.DEFAULT);
                result.setCode(HttpStatus.HTTP_UNAUTHORIZED).setMsg(message);
            }
            case NotPermissionException npe ->
                    result.setCode(HttpStatus.HTTP_FORBIDDEN).setMsg(SecurityConstants.NOT_PERMISSION);
            case NotRoleException nre ->
                    result.setCode(HttpStatus.HTTP_FORBIDDEN).setMsg(SecurityConstants.NOT_ROLE);
            case ServiceException se ->
                    result.setCode(HttpStatus.HTTP_FORBIDDEN).setMsg(se.getMessage());
            case null, default -> {
                log.error("安全过滤器内部异常: {}", msg, e);
                result.setCode(HttpStatus.HTTP_INTERNAL_ERROR).setMsg(msg);
            }
        }

        // 直接将 JSON 字符串写入 Response Body
        String resultJson = result.toJSON();
        response.getWriter().print(resultJson);
        response.getWriter().flush();
    }

    @Override
    public int getOrder() {
        // 保持极高优先级，确保在 Spring MVC 的任何逻辑之前执行
        return -100;
    }
}