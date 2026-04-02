package com.base.modules.system.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaCheckPermission;
import com.base.common.core.domain.PageResult;
import com.base.common.core.domain.Result;
import com.base.modules.system.domain.dto.UserAddDTO;
import com.base.modules.system.domain.dto.UserPageDTO;
import com.base.modules.system.domain.dto.UserUpdateDTO;
import com.base.modules.system.domain.vo.UserVO;
import com.base.modules.system.service.ISysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理
 */
@Tag(name = "用户管理", description = "用户管理接口")
@SaCheckLogin
@RestController
@RequestMapping("/system/user")
@RequiredArgsConstructor
public class SysUserController {


}
