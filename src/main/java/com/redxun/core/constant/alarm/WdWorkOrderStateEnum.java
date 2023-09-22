package com.redxun.core.constant.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 工单状态枚举
 */
@AllArgsConstructor
public enum WdWorkOrderStateEnum {

    INIT("0","待派工"),
    DISPATCH("1", "派工"),
    COMP("2", "整改完成"),
    CANCEL("3", "取消");

    @Setter
    @Getter
    private String type;

    @Setter
    @Getter
    private String desc;
}