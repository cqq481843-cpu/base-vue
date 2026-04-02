package com.base.modules.system.service.impl;

import com.base.common.core.domain.PageResult;
import com.base.common.core.utils.BeanUtils;
import com.base.modules.system.domain.dto.UserAddDTO;
import com.base.modules.system.domain.dto.UserPageDTO;
import com.base.modules.system.domain.dto.UserUpdateDTO;
import com.base.modules.system.domain.entity.SysUser;
import com.base.modules.system.domain.vo.UserVO;
import com.base.modules.system.mapper.SysUserMapper;
import com.base.modules.system.service.ISysUserService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户服务实现类（骨架）
 */
@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {

}
