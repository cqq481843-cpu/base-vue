package com.base.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

/**
 * 是否外链枚举
 */
@Getter
public enum IsFrame {

    YES("0", "是"),
    NO("1", "否");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;

    IsFrame(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
