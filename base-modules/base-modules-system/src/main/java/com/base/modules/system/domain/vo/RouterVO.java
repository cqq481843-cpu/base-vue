package com.base.modules.system.domain.vo;

import com.base.common.core.enums.IsCache;
import com.base.common.core.enums.IsFrame;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 路由 VO（供前端 Vue Router 使用）
 */
@Schema(title = "RouterVO", description = "路由 VO（供前端 Vue Router 使用）")
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class RouterVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "路由名称")
    private String name;

    @Schema(description = "路由路径")
    private String path;

    @Schema(description = "重定向地址（可选）")
    private String redirect;

    @Schema(description = "组件路径")
    private String component;

    @Schema(description = "路由是否始终显示（可选）")
    private Boolean alwaysShow;

    @Schema(description = "元信息")
    private Meta meta;

    @Schema(description = "子路由列表")
    private List<RouterVO> children;

    /**
     * 路由元信息
     */
    @Schema(title = "RouterMeta", description = "路由元信息")
    @Data
    @EqualsAndHashCode(callSuper = false)
    @Accessors(chain = true)
    public static class Meta implements Serializable {

        @Serial
        private static final long serialVersionUID = 1L;

        @Schema(description = "路由标题（显示名称）")
        private String title;

        @Schema(description = "路由图标")
        private String icon;

        @Schema(description = "是否缓存（0缓存 1不缓存）")
        private IsCache isCache;

        @Schema(description = "是否外链（0是 1否）")
        private IsFrame isFrame;

        @Schema(description = "权限标识列表")
        private String[] roles;

        @Schema(description = "路由是否隐藏")
        private Boolean hidden;

        @Schema(description = "外部链接目标")
        private String target;
    }
}
