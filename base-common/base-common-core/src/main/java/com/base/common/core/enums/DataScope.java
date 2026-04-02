package com.base.common.core.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

/**
 * 数据范围枚举
 */
@Getter
public enum DataScope {

    ALL("1", "全部数据权限"),
    CUSTOM("2", "自定数据权限"),
    SELF("3", "仅本人数据权限"),
    DEPARTMENT("4", "部门数据权限"),
    DEPARTMENT_AND_CHILD("5", "部门及以下数据权限");

    @EnumValue
    @JsonValue
    private final String code;
    private final String desc;

    DataScope(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
