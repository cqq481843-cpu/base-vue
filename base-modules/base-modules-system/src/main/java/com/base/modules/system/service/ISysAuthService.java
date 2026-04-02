package com.base.modules.system.service;

import com.base.modules.system.domain.vo.UserVO;

/**
 * 认证服务接口
 */
public interface ISysAuthService {

    /**
     * 用户登录
     */
    String login(String username,String password);

    /**
     * 获取当前登录用户信息
     */
    UserVO getLoginUserInfo();

    /**
     * 用户退出登录
     */
    void logout();
}
