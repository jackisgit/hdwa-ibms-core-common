package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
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

    public static String getDesc(String type) {
        if (type == null) {
            return StrUtil.EMPTY;
        }
        WdWorkOrderStateEnum[] values = WdWorkOrderStateEnum.values();
        for (WdWorkOrderStateEnum stateEnum : values) {
            if (stateEnum.getType().equals(type)) {
                return stateEnum.getDesc();
            }
        }

        return StrUtil.EMPTY;
    }
}