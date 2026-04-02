package com.base.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

/**
 * 状态枚举
 */
@Getter
public enum DelFlag {

    EXIST("0", "存在"),
    DELETE("2", "删除");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;

    DelFlag(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

}