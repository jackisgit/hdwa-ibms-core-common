package com.redxun.core.constant.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
public enum AlarmLevelEnum {
    //中台  1-高 2-中 3低
    SEVERE("1", "3", "2", "1003","严重"),
    HEAVIER("2", "2", "1",  "1002","较重"),
    SLIGHT("3", "1", "0", "1001", "一般");


    @Setter
    @Getter
    private String code;

    @Setter
    @Getter
    private String fmcWorkorderValue;

    @Setter
    @Getter
    private String paixunWorkorderValue;

    @Setter
    @Getter
    private String wdWorkorderValue;

    @Setter
    @Getter
    private String desc;
}