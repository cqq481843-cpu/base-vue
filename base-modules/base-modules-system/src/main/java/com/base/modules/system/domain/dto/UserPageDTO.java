package com.base.modules.system.domain.dto;

import com.base.common.core.domain.PageQueryDTO;
import com.base.common.core.enums.UserStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户分页查询 DTO
 */
@Schema(title = "UserPageDTO", description = "用户分页查询 DTO")
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class UserPageDTO extends PageQueryDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户状态")
    private UserStatus status;

    @Schema(description = "手机号码")
    private String phonenumber;

    @Schema(description = "开始时间")
    private String beginTime;

    @Schema(description = "结束时间")
    private String endTime;
}
