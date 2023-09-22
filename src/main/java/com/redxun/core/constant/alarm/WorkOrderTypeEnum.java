package com.redxun.core.constant.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 工单类型
 **/
@AllArgsConstructor
public enum WorkOrderTypeEnum {

    FM("fm", "FM工单系统"),
    FMC("fmc", "FMC工单系统"),
    WANDA("wanda", "万达工程信息化工单系统"),
    PAIXUN("paixun", "派巡工单系统"),
    HAITIAN("haitian", "海天物业工单系统");

    @Setter
    @Getter
    private String type;

    @Setter
    @Getter
    private String desc;
}