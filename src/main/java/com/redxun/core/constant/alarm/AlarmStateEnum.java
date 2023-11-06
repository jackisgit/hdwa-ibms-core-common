package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 报警状态枚举类
 */
@AllArgsConstructor
public enum AlarmStateEnum {
    NOT_STARTED(1, "未恢复"),
    RECOVERED(2, "已恢复"),
    EXPIRE(3, "已过期");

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
        AlarmStateEnum[] values = AlarmStateEnum.values();
    	for (AlarmStateEnum alarmStateEnum : values) {
    		if (alarmStateEnum.getType().equals(alarmState)) {
				return alarmStateEnum.getDesc();
			}
		}
    	
    	return StrUtil.EMPTY;
    }
}