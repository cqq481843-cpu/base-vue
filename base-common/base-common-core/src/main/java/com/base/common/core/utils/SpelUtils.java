package com.base.common.core.utils;

import org.springframework.context.expression.MethodBasedEvaluationContext;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.ParameterNameDiscoverer;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 企业级 SpEL 表达式解析工具
 */
@SuppressWarnings("ALL")
public class SpelUtils {

    // 1. SpEL 表达式解析器 (线程安全)
    private static final ExpressionParser PARSER = new SpelExpressionParser();
    
    // 2. 方法参数名发现器 (基于 ASM 字节码技术获取参数名)
    private static final ParameterNameDiscoverer NAME_DISCOVERER = new DefaultParameterNameDiscoverer();
    
    // 3. 表达式缓存 (核心优化点：避免高并发下频繁解析同一个 SpEL 字符串)
    // 格式：<SpEL字符串, 编译后的表达式对象>
    private static final Map<String, Expression> EXPRESSION_CACHE = new ConcurrentHashMap<>(64);

    /**
     * 解析 SpEL 表达式并返回字符串结果
     *
     * @param spELString SpEL 表达式字符串，例如 "#request.userId"
     * @param method     被拦截的目标方法
     * @param args       方法的实际入参
     * @param target     被拦截的目标对象 (所属的 Service 实例)，用于支持 #root 语法
     * @return 解析后的字符串结果
     */
    public static String generateKeyBySpEL(String spELString, Method method, Object[] args, Object target) {
        // 如果没有配置动态 Key，直接返回空字符串
        if (!StringUtils.hasText(spELString)) {
            return "";
        }

        // 1. 构建执行上下文
        // MethodBasedEvaluationContext 会自动将入参名和入参值绑定到上下文中
        // 传入 target 作为 rootObject，这样可以在 SpEL 中使用 #root.methodName 等高级语法
        EvaluationContext context = new MethodBasedEvaluationContext(target, method, args, NAME_DISCOVERER);

        // 2. 从缓存获取编译后的 Expression 对象；如果没有，则编译并放入缓存
        // computeIfAbsent 保证了高并发下的线程安全与按需加载
        Expression expression = EXPRESSION_CACHE.computeIfAbsent(spELString, PARSER::parseExpression);

        // 3. 求解并返回
        Object value = expression.getValue(context);
        return value == null ? "" : value.toString();
    }
}