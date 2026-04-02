package com.base.modules.system.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.base.common.core.constants.CacheConstants;
import com.base.common.core.enums.DelFlag;
import com.base.common.core.enums.UserStatus;
import com.base.common.core.exception.ServiceException;
import com.base.common.core.exception.code.ServiceExceptionCode;
import com.base.common.core.utils.StringUtils;
import com.base.common.security.utils.PasswordUtils;
import com.base.modules.system.domain.entity.SysUser;
import com.base.modules.system.domain.vo.UserVO;
import com.base.modules.system.service.ISysAuthService;
import com.base.modules.system.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 认证服务实现类（骨架）
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class SysAuthServiceImpl implements ISysAuthService {

    private final ISysUserService userService;

    @Override
    public UserVO getLoginUserInfo() {
        // TODO: 1. 获取当前登录用户ID 2. 查询用户信息 3. 查询角色列表
        throw new UnsupportedOperationException("待实现");
    }
    /**
     * 用户登录方法，验证用户名和密码，并生成登录令牌。
     *
     * @param username 用户名
     * @param password 密码
     * @return 登录成功后返回的令牌值
     * @throws ServiceException 当用户不存在、账户被删除、账户被冻结或密码错误时抛出异常
     */
    @Override
    public String login(String username, String password) {
        // 获取用户信息
        SysUser sysUser = userService.getOne(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getUserName, username)
                .last("limit 1")
        );
        // 2. 校验账号是否存在
        if (StringUtils.isNull(sysUser)) {
            log.warn("登录失败: 用户名不存在, username={}", username);
            throw new ServiceException(ServiceExceptionCode.USERNAME_OR_PASSWORD_WRONG);
        }

        // 3. 校验账号是否被逻辑删除
        if (DelFlag.DELETE.equals(sysUser.getDelFlag())) {
            log.warn("登录失败: 账号已被删除, username={}", username);
            throw new ServiceException(ServiceExceptionCode.USER_ACCOUNT_INVALID);
        }

        // 4. 校验账号是否被停用
        if (UserStatus.DISABLED.equals(sysUser.getStatus())) {
            log.warn("登录失败: 账号已被停用, username={}", username);
            throw new ServiceException(ServiceExceptionCode.USER_ACCOUNT_FROZEN);
        }

        // 5. 验证密码密文是否匹配
        if (!PasswordUtils.matches(password, sysUser.getPassword())) {
            log.warn("登录失败: 密码错误, username={}", username);
            throw new ServiceException(ServiceExceptionCode.USERNAME_OR_PASSWORD_WRONG);
        }

        // 清除密码信息并设置登录会话
        sysUser.setPassword(null);

        StpUtil.login(sysUser.getUserId());
        StpUtil.getSession().set(CacheConstants.LOGIN_INFO, sysUser);

        // 返回登录令牌
        return StpUtil.getTokenValue();
    }


    @Override
    public void logout() {
        StpUtil.logout();
    }
}
