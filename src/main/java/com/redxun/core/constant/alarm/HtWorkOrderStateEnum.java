package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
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

    public static String getDesc(String type) {
        if (type == null) {
            return StrUtil.EMPTY;
        }
        HtWorkOrderStateEnum[] values = HtWorkOrderStateEnum.values();
        for (HtWorkOrderStateEnum stateEnum : values) {
            if (stateEnum.getType().equals(type)) {
                return stateEnum.getDesc();
            }
        }

        return StrUtil.EMPTY;
    }
}