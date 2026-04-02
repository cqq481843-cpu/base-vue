package com.base.modules.system.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.base.common.core.domain.PageResult;
import com.base.common.core.domain.Result;
import com.base.modules.system.domain.dto.RolePageDTO;
import com.base.modules.system.domain.entity.SysRole;
import com.base.modules.system.domain.vo.RoleVO;
import com.base.modules.system.service.ISysMenuService;
import com.base.modules.system.service.ISysRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色管理
 */
@Tag(name = "角色管理", description = "角色管理接口")
@SaCheckLogin
@RestController
@RequestMapping("/system/role")
@RequiredArgsConstructor
public class SysRoleController {


}
