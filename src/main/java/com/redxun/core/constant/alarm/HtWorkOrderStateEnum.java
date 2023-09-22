package com.redxun.core.constant.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 工单状态枚举
 */
@AllArgsConstructor
public enum HtWorkOrderStateEnum {

    INIT("0", "待处理"),
    ING("3", "处理中"),
    ABNORMAL("2", "已作废"),
    COMP("1", "已完成");

    @Setter
    @Getter
    private String type;

    @Setter
    @Getter
    private String desc;
}