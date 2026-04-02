package com.base.modules.system.service;

import com.base.modules.system.domain.dto.UserAddDTO;
import com.base.modules.system.domain.dto.UserPageDTO;
import com.base.modules.system.domain.dto.UserUpdateDTO;
import com.base.modules.system.domain.entity.SysUser;
import com.base.modules.system.domain.vo.UserVO;
import com.base.common.core.domain.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 用户服务接口
 */
public interface ISysUserService extends IService<SysUser> {

}
