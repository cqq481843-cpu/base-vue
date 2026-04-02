package com.base.common.core.utils;

import cn.hutool.core.util.ClassUtil;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Method;


@Slf4j
@SuppressWarnings("ALL")
public class ClassUtils extends ClassUtil {

    private  ClassUtils() {
        throw new UnsupportedOperationException("工具类不允许实例化");
    }

    
    public static Method getMethodSafe(String className, String methodName, Class<?>... paramTypes) {
        try {
            
            Class<?> clazz = Class.forName(className);
            return clazz.getMethod(methodName, paramTypes);
        } catch (Throwable e) {
            
            log.warn("找不到类[{}]",className);
            return null;
        }
    }

    
    @SuppressWarnings("unchecked")
    public static <T> T invokeStaticMethodSafe(Method method, Object... args) {
        if (method == null) {
            return null;
        }
        try {
            
            return (T) method.invoke(null, args);
        } catch (Exception e) {
            
            return null;
        }
    }
}
