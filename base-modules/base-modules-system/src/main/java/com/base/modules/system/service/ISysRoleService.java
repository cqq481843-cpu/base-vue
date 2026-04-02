package com.base.modules.system.service;

import com.base.common.core.domain.PageResult;
import com.base.modules.system.domain.dto.RolePageDTO;
import com.base.modules.system.domain.entity.SysRole;
import com.base.modules.system.domain.vo.RoleVO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Set;

/**
 * 角色服务接口
 */
public interface ISysRoleService extends IService<SysRole> {
    Set<String> getRolePermissionByUserId(Long userId);
}
