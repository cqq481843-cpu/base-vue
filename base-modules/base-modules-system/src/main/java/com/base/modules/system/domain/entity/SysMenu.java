package com.base.modules.system.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.base.common.core.domain.BaseEntity;
import com.base.common.core.enums.IsCache;
import com.base.common.core.enums.IsFrame;
import com.base.common.core.enums.MenuStatus;
import com.base.common.core.enums.MenuType;
import com.base.common.core.enums.MenuVisible;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * 菜单权限表
 */
@Schema(title = "SysMenu 对象", description = "菜单权限表")
@TableName(value = "sys_menu", autoResultMap = true)
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class SysMenu extends BaseEntity {

    @Schema(description = "菜单ID")
    @TableId(value = "menu_id", type = IdType.ASSIGN_ID)
    private Long menuId;

    @Schema(description = "菜单名称")
    @TableField("menu_name")
    private String menuName;

    @Schema(description = "父菜单ID")
    @TableField("parent_id")
    private Long parentId;

    @Schema(description = "显示顺序")
    @TableField("order_num")
    private Integer orderNum;

    @Schema(description = "路由地址")
    @TableField("path")
    private String path;

    @Schema(description = "组件路径")
    @TableField("component")
    private String component;

    @Schema(description = "路由参数")
    @TableField("query")
    private String query;

    @Schema(description = "是否为外链（0是 1否）")
    @TableField("is_frame")
    private IsFrame isFrame;

    @Schema(description = "是否缓存（0缓存 1不缓存）")
    @TableField("is_cache")
    private IsCache isCache;

    @Schema(description = "菜单类型（M目录 C菜单 F按钮）")
    @TableField("menu_type")
    private MenuType menuType;

    @Schema(description = "菜单状态（0显示 1隐藏）")
    @TableField("visible")
    private MenuVisible visible;

    @Schema(description = "菜单状态（0正常 1停用）")
    @TableField("status")
    private MenuStatus status;

    @Schema(description = "权限标识")
    @TableField("perms")
    private String perms;

    @Schema(description = "菜单图标")
    @TableField("icon")
    private String icon;

}
