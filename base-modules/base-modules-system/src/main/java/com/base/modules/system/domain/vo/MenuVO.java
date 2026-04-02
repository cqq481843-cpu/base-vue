package com.base.modules.system.domain.vo;

import com.base.common.core.enums.IsCache;
import com.base.common.core.enums.IsFrame;
import com.base.common.core.enums.MenuStatus;
import com.base.common.core.enums.MenuType;
import com.base.common.core.enums.MenuVisible;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 菜单信息响应 VO
 */
@Schema(title = "MenuVO", description = "菜单信息响应 VO")
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class MenuVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单ID")
    private Long menuId;

    @Schema(description = "菜单名称")
    private String menuName;

    @Schema(description = "父菜单ID")
    private Long parentId;

    @Schema(description = "显示顺序")
    private Integer orderNum;

    @Schema(description = "路由地址")
    private String path;

    @Schema(description = "组件路径")
    private String component;

    @Schema(description = "路由参数")
    private String query;

    @Schema(description = "是否为外链（0是 1否）")
    private IsFrame isFrame;

    @Schema(description = "是否缓存（0缓存 1不缓存）")
    private IsCache isCache;

    @Schema(description = "菜单类型（M目录 C菜单 F按钮）")
    private MenuType menuType;

    @Schema(description = "菜单状态（0显示 1隐藏）")
    private MenuVisible visible;

    @Schema(description = "菜单状态（0正常 1停用）")
    private MenuStatus status;

    @Schema(description = "权限标识")
    private String perms;

    @Schema(description = "菜单图标")
    private String icon;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "子菜单列表")
    private List<MenuVO> children;
}
