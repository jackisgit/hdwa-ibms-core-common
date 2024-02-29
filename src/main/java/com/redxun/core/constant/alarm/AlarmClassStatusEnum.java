package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 报警区分枚举类
 */
@AllArgsConstructor
public enum AlarmClassStatusEnum {
    OPERATION_ALARM(0, "运行报警"),
    EQUIPMENT_ALARM(1, "设备报警");

    @Setter
    @Getter
    private Integer type;

    @Setter
    @Getter
    private String desc;
    
    /**
     * 获取状态描述
     */
    public static String getAlarmStateDesc(Integer alarmState) {
    	if (alarmState == null) {
    		return StrUtil.EMPTY;
		}
        AlarmClassStatusEnum[] values = AlarmClassStatusEnum.values();
    	for (AlarmClassStatusEnum alarmClassStatusEnum : values) {
    		if (alarmClassStatusEnum.getType().equals(alarmState)) {
				return alarmClassStatusEnum.getDesc();
			}
		}
    	
    	return StrUtil.EMPTY;
    }
}