package com.base.modules.system.mapper;

import com.base.modules.system.domain.entity.SysRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * 角色信息 Mapper
 */
public interface SysRoleMapper extends BaseMapper<SysRole> {

    Set<String> selectRolePermissionByUserId(@Param("userId") Long userId);
}
