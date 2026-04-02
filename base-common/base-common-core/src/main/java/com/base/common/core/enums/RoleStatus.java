package com.base.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

/**
 * 角色状态枚举
 */
@Getter
public enum RoleStatus {

    NORMAL("0", "正常"),
    DISABLED("1", "停用");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;

    RoleStatus(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
