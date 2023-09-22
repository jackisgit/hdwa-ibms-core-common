package com.redxun.core.constant.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
public enum FmcWorkOrderStateEnum {

    INIT("INIT", "待派单"),
    ALLOCATED("ALLOCATED", "已分配"),
    ING("ING", "进行中"),
    WAPPR("WAPPR", "待费用审批"),
    SUSPEND("SUSPEND", "暂停"),
    COMP("COMP", "已完成"),
    CLOSED("CLOSED", "已销单"),
    CANCEL("CANCEL", "已取消");


    public static String getDesc(String type) {
        for (FmcWorkOrderStateEnum c : FmcWorkOrderStateEnum.values()) {
            if (c.getType().equals(type)) {
                return c.desc;
            }
        }
        return null;
    }

    @Setter
    @Getter
    private String type;

    @Setter
    @Getter
    private String desc;
}