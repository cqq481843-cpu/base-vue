package com.base.modules.system.provider;

import com.base.common.security.provider.IAuthDataProvider;
import com.base.modules.system.service.ISysMenuService;
import com.base.modules.system.service.ISysRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.Set;

@RequiredArgsConstructor
@Component
public class AuthDataProvider implements IAuthDataProvider {
    private final ISysRoleService roleService;

    private final ISysMenuService menuService;

    @Override
    public Set<String> getRoleList(Long userId) {
        return roleService.getRolePermissionByUserId(userId);
    }

    @Override
    public Set<String> getPermissionList(Long userId) {
        return menuService.getMenuPermissionByUserId(userId);
    }
}
