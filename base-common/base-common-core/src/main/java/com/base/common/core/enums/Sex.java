package com.base.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

/**
 * 性别枚举
 */
@Getter
public enum Sex {

    MALE("0", "男"),
    FEMALE("1", "女"),
    UNKNOWN("2", "未知");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;

    Sex(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
