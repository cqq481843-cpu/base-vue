package com.base.modules.system.service.impl;

import com.base.common.core.constants.SecurityConstants;
import com.base.common.core.domain.PageResult;
import com.base.common.core.utils.BeanUtils;
import com.base.common.security.utils.ContextUtils;
import com.base.modules.system.domain.dto.RolePageDTO;
import com.base.modules.system.domain.entity.SysRole;
import com.base.modules.system.domain.vo.RoleVO;
import com.base.modules.system.mapper.SysRoleMapper;
import com.base.modules.system.service.ISysRoleService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * 角色服务实现类（骨架）
 */
@Service
@RequiredArgsConstructor
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements ISysRoleService {
    private final SysRoleMapper sysRoleMapper;
    @Override
    public Set<String> getRolePermissionByUserId(Long userId) {
        if (ContextUtils.isAdmin(userId)){
            return Collections.singleton(SecurityConstants.ADMIN_ROLE_KEY);
        }
        return sysRoleMapper.selectRolePermissionByUserId(userId);
    }

}
