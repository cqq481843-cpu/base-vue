package com.base.modules.system.service;

import com.base.common.core.domain.PageResult;
import com.base.modules.system.domain.dto.MenuPageDTO;
import com.base.modules.system.domain.entity.SysMenu;
import com.base.modules.system.domain.vo.MenuVO;
import com.base.modules.system.domain.vo.RouterVO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Set;

/**
 * 菜单服务接口
 */
public interface ISysMenuService extends IService<SysMenu> {
    Set<String> getMenuPermissionByUserId(Long userId);
}
