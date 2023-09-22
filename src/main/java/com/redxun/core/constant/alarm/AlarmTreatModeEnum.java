package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 报警处理方式枚举类
 */
@AllArgsConstructor
public enum AlarmTreatModeEnum {
    IGNORE(1, "忽略"),
    ORDER(2, "转工单"),
    CLOSE(3, "关闭报警");

    @Setter
    @Getter
    private Integer type;

    @Setter
    @Getter
    private String desc;
    
    /**
     * 获取状态描述
     */
    public static String getAlarmTreatModeDesc(Integer treatMode) {
    	if (treatMode == null) {
    		return StrUtil.EMPTY;
		}
        AlarmTreatModeEnum[] values = AlarmTreatModeEnum.values();
    	for (AlarmTreatModeEnum alarmTreatModeEnum : values) {
    		if (alarmTreatModeEnum.getType().equals(treatMode)) {
				return alarmTreatModeEnum.getDesc();
			}
		}
    	
    	return StrUtil.EMPTY;
    }
}