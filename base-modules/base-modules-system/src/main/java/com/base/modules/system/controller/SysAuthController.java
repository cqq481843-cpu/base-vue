package com.base.modules.system.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.base.common.core.domain.Result;
import com.base.modules.system.domain.dto.LoginDTO;
import com.base.modules.system.domain.vo.UserVO;
import com.base.modules.system.service.ISysAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 认证管理
 */
@Tag(name = "认证管理", description = "认证管理")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class SysAuthController {

    private final ISysAuthService sysAuthService;

    /**
     * 处理用户登录请求的接口。
     *
     * @param loginDto 包含用户名和密码的登录数据传输对象，必须通过验证。
     * @return 返回一个包含JWT令牌的成功结果对象。
     */
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public Result<String> login(@RequestBody @Validated LoginDTO loginDto){
        // 调用认证服务进行登录，获取JWT令牌
        String token = sysAuthService.login(loginDto.getUsername(), loginDto.getPassword());
        // 返回包含令牌的成功响应
        return Result.success(token);
    }

    @Operation(summary = "获取当前用户信息")
    @SaCheckLogin
    @GetMapping("/getUserInfo")
    public Result<UserVO> getUserInfo() {
        return Result.success(sysAuthService.getLoginUserInfo());
    }

    @Operation(summary = "用户退出登录")
    @SaCheckLogin
    @PostMapping("/logout")
    public Result<Void> logout() {
        sysAuthService.logout();
        return Result.success();
    }
}
