package com.base.modules.system.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 登录 DTO
 */
@Schema(title = "LoginDTO", description = "登录 DTO")
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class LoginDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户账号", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户账号不能为空")
    @Size(min = 2, max = 30, message = "用户账号长度需介于 2 和 30 之间")
    private String username;

    @Schema(description = "用户密码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "用户密码不能为空")
    @Size(min = 6, max = 100, message = "用户密码长度需介于 6 和 100 之间")
    private String password;

    @Schema(description = "验证码code")
    private String code;

    @Schema(description = "验证码uuid")
    private String uuid;
}
