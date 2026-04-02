package com.base.modules.system.service.impl;

import com.base.common.core.constants.SecurityConstants;
import com.base.common.core.domain.PageResult;
import com.base.common.core.utils.BeanUtils;
import com.base.common.security.utils.ContextUtils;
import com.base.modules.system.domain.dto.MenuPageDTO;
import com.base.modules.system.domain.entity.SysMenu;
import com.base.modules.system.domain.vo.MenuVO;
import com.base.modules.system.domain.vo.RouterVO;
import com.base.modules.system.mapper.SysMenuMapper;
import com.base.modules.system.service.ISysMenuService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/**
 * 菜单服务实现类（骨架）
 */
@Service
@RequiredArgsConstructor
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements ISysMenuService {
    private final SysMenuMapper menuMapper;
    @Override
    public Set<String> getMenuPermissionByUserId(Long userId) {
        if (ContextUtils.isAdmin(userId)){
            return Collections.singleton(SecurityConstants.ALL_PERMISSION);
        }
        return menuMapper.selectMenuPermsByUserId(userId);
    }
}
