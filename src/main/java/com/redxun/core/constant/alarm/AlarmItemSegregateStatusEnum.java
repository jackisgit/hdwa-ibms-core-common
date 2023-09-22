package com.redxun.core.constant.alarm;

import lombok.Getter;

/**
 * 报警类型下报警规则隔离情况
 */
@Getter
public enum AlarmItemSegregateStatusEnum {
    NO_SEGREGATE(0, "未隔离"),
    PART_SEGREGATE(1, "部分隔离"),
    ALL_SEGREGATE(2, "已隔离");

    private Integer statusCode;
    private String statusName;

    AlarmItemSegregateStatusEnum(Integer statusCode, String statusName) {
        this.statusCode = statusCode;
        this.statusName = statusName;
    }
}