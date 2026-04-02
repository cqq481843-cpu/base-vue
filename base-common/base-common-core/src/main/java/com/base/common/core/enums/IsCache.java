package com.base.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

/**
 * 是否缓存枚举
 */
@Getter
public enum IsCache {

    YES("0", "缓存"),
    NO("1", "不缓存");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;

    IsCache(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
