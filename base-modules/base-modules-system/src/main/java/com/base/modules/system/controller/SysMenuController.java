package com.base.modules.system.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.base.common.core.domain.PageResult;
import com.base.common.core.domain.Result;
import com.base.modules.system.domain.dto.MenuPageDTO;
import com.base.modules.system.domain.entity.SysMenu;
import com.base.modules.system.domain.vo.MenuVO;
import com.base.modules.system.service.ISysMenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 菜单管理
 */
@Tag(name = "菜单管理", description = "菜单管理接口")
@SaCheckLogin
@RestController
@RequestMapping("/system/menu")
@RequiredArgsConstructor
public class SysMenuController {


}
