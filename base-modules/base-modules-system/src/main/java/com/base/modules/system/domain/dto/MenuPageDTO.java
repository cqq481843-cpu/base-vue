package com.base.modules.system.domain.dto;

import com.base.common.core.domain.PageQueryDTO;
import com.base.common.core.enums.MenuStatus;
import com.base.common.core.enums.MenuType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 菜单分页查询 DTO
 */
@Schema(title = "MenuPageDTO", description = "菜单分页查询 DTO")
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class MenuPageDTO extends PageQueryDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜单状态")
    private MenuStatus status;

    @Schema(description = "菜单类型")
    private MenuType menuType;
}
