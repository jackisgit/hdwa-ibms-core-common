package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 报警处理状态枚举类
 */
@AllArgsConstructor
public enum AlarmTreatStateEnum {
    NOT_STARTED(1, "未处理"),
    HANDLING(2, "处理中"),
    COMPLETED(3, "处理完成");

    @Setter
    @Getter
    private Integer type;

    @Setter
    @Getter
    private String desc;
    
    /**
     * 获取状态描述
     */
    public static String getAlarmTreatStateDesc(Integer treatState) {
    	if (treatState == null) {
    		return StrUtil.EMPTY;
		}
        AlarmTreatStateEnum[] values = AlarmTreatStateEnum.values();
    	for (AlarmTreatStateEnum alarmTreatStateEnum : values) {
    		if (alarmTreatStateEnum.getType().equals(treatState)) {
				return alarmTreatStateEnum.getDesc();
			}
		}
    	
    	return StrUtil.EMPTY;
    }
}