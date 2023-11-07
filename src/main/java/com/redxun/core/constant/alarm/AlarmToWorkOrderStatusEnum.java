package com.redxun.core.constant.alarm;

import lombok.Getter;

/**
 * 报警类型下报警规则自动转工单情况
 */
@Getter
public enum AlarmToWorkOrderStatusEnum {
    NO_AUTO_TO_WORK_ORDER(0, "未自动转工单"),
    PART_AUTO_TO_WORK_ORDER(1, "部分自动转"),
    ALL_AUTO_TO_WORK_ORDER(2, "自动转"),
    NOT_AUTO_TO_WORK_ORDER(0, "非自动转"),
    AUTO_TO_WORK_ORDER(1, "自动转");

    private Integer autoToWorkOrderCode;
    private String autoToWorkOrderName;

    AlarmToWorkOrderStatusEnum(Integer autoToWorkOrderCode, String autoToWorkOrderName) {
        this.autoToWorkOrderCode = autoToWorkOrderCode;
        this.autoToWorkOrderName = autoToWorkOrderName;
    }
}