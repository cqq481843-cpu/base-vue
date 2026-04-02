package com.base.modules.system.mapper;

import com.base.modules.system.domain.entity.SysUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户和角色关联 Mapper
 */
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

}
