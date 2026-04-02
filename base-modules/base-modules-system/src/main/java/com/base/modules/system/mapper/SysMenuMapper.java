package com.base.modules.system.mapper;

import com.base.modules.system.domain.entity.SysMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * 菜单权限 Mapper
 */
public interface SysMenuMapper extends BaseMapper<SysMenu> {

    Set<String> selectMenuPermsByUserId(@Param("userId") Long userId);
}
