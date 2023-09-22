package com.redxun.core.constant.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 通用枚举类
 */
@AllArgsConstructor
@Getter
public enum CommonEnum {

    YES(1, "是"),
    NO(0, "否"),
    SECTION(1, "区间"),
    FIXED(2, "固定");

    private Integer numValue;
    private String nameValue;
}