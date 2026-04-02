package com.base.modules.system.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.base.common.core.domain.BaseEntity;
import com.base.common.core.enums.DelFlag;
import com.base.common.core.enums.Sex;
import com.base.common.core.enums.UserStatus;
import com.base.common.core.enums.UserType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 用户信息表
 */
@Schema(title = "SysUser 对象", description = "用户信息表")
@TableName(value = "sys_user", autoResultMap = true)
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class SysUser extends BaseEntity {

    @Schema(description = "用户ID")
    @TableId(value = "user_id", type = IdType.ASSIGN_ID)
    private Long userId;

    @Schema(description = "用户账号")
    @TableField("user_name")
    private String userName;

    @Schema(description = "用户昵称")
    @TableField("nick_name")
    private String nickName;

    @Schema(description = "用户类型（00系统用户）")
    @TableField("user_type")
    private UserType userType;

    @Schema(description = "用户邮箱")
    @TableField("email")
    private String email;

    @Schema(description = "手机号码")
    @TableField("phonenumber")
    private String phonenumber;

    @Schema(description = "用户性别（0男 1女 2未知）")
    @TableField("sex")
    private Sex sex;

    @Schema(description = "头像地址")
    @TableField("avatar")
    private String avatar;

    @Schema(description = "密码")
    @TableField("password")
    private String password;

    @Schema(description = "帐号状态（0正常 1停用）")
    @TableField("status")
    private UserStatus status;

    @Schema(description = "删除标志（0代表存在 2代表删除）")
    @TableField("del_flag")
    private DelFlag delFlag;

    @Schema(description = "最后登录IP")
    @TableField("login_ip")
    private String loginIp;

    @Schema(description = "最后登录时间")
    @TableField("login_date")
    private LocalDateTime loginDate;
}
