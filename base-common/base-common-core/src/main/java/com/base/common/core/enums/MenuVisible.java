package com.base.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

/**
 * 菜单可见性枚举
 */
@Getter
public enum MenuVisible {

    SHOW("0", "显示"),
    HIDDEN("1", "隐藏");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;

    MenuVisible(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
