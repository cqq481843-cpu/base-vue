package com.base.common.web.config.context;

import com.alibaba.ttl.TransmittableThreadLocal;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

/**
 * TTL 上下文桥接拦截器 (企业级终极版)
 * 作用：将 Spring 的 HTTP 请求上下文、日志链路追踪 MDC，无缝桥接到阿里 TTL 的生命周期中
 */
@Slf4j
@SuppressWarnings("ALL")
public class TtlContextInterceptor implements HandlerInterceptor {

    /**
     * 用于在线程间传递 Spring 的 RequestAttributes 上下文。
     * <p>
     * 该 TransmittableThreadLocal 会在每次线程执行前后自动设置和清除 RequestContextHolder 中的属性，
     * 确保异步线程能够访问到原始请求的上下文信息。
     * </p>
     */
    private static final TransmittableThreadLocal<RequestAttributes> REQUEST_ATTRIBUTES_TTL = new TransmittableThreadLocal<>() {
        @Override
        protected void beforeExecute() {
            RequestAttributes attributes = get();
            if (attributes != null) {
                RequestContextHolder.setRequestAttributes(attributes);
            } else {
                RequestContextHolder.resetRequestAttributes();
            }
        }

        @Override
        protected void afterExecute() {
            RequestContextHolder.resetRequestAttributes();
        }
    };

    /**
     * 用于在线程间传递 SLF4J 的 MDC（Mapped Diagnostic Context）上下文。
     * <p>
     * 该 TransmittableThreadLocal 会在每次线程执行前后自动设置和清除 MDC 中的上下文数据，
     * 确保异步线程能够访问到原始请求的 MDC 信息。
     * </p>
     */
    private static final TransmittableThreadLocal<Map<String, String>> MDC_TTL = new TransmittableThreadLocal<>() {
        @Override
        protected void beforeExecute() {
            Map<String, String> mdcMap = get();
            if (mdcMap != null) {
                MDC.setContextMap(mdcMap);
            } else {
                MDC.clear();
            }
        }

        @Override
        protected void afterExecute() {
            MDC.clear();
        }
    };

    /**
     * 在请求处理之前执行，用于提取请求头中的上下文信息并初始化 TTL 和 MDC。
     *
     * @param request  HTTP 请求对象
     * @param response HTTP 响应对象
     * @param handler  请求处理器
     * @return 是否继续处理请求（始终返回 true）
     */
    @Override
    public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) {
        try {

            RequestAttributes requestAttributes = RequestContextHolder.getRequestAttributes();
            if (requestAttributes != null) {
                REQUEST_ATTRIBUTES_TTL.set(requestAttributes);
            }

            Map<String, String> contextMap = MDC.getCopyOfContextMap();
            if (contextMap != null) {
                MDC_TTL.set(contextMap);
            }

        } catch (Exception e) {
            log.error("TTL 上下文桥接装载失败: ", e);
        }

        return true;
    }

    /**
     * 在请求处理完成后执行，用于清理 TTL 和 MDC 中的上下文数据。
     *
     * @param request  HTTP 请求对象
     * @param response HTTP 响应对象
     * @param handler  请求处理器
     * @param ex       异常信息（如果有）
     */
    @Override
    public void afterCompletion(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler, @Nullable Exception ex) {
        REQUEST_ATTRIBUTES_TTL.remove();
        MDC_TTL.remove();
        MDC.clear();
    }
}
