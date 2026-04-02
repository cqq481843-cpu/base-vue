package com.base.common.security.provider;

import java.util.Set;

/**
 * 权限/角色数据加载 SPI 接口
 * 作用：解耦底层 Security 模块与上层业务模块。由具体的业务方（如 System 模块或网关）提供实现。
 */
public interface IAuthDataProvider {

    /**
     * 根据用户ID获取角色标识集合
     */
    Set<String> getRoleList(Long userId);

    /**
     * 根据用户ID获取权限标识集合
     */
    Set<String> getPermissionList(Long userId);
}