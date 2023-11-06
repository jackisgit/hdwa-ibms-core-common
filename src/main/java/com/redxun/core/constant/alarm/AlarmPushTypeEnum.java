package com.redxun.core.constant.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 报警处理状态
 */
@AllArgsConstructor
public enum AlarmPushTypeEnum {
    CREATE(0, "新增报警"),
    UPDATE(1, "更新报警"),
    DELETE(2, "删除报警"),
    TO_ORDER(3, "转工单");

    @Setter
    @Getter
    private Integer type;

    @Setter
    @Getter
    private String desc;
}