package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 报警处理方法
 */
@AllArgsConstructor
public enum AlarmTreatMethodEnum {
    SELF_RECOVERY(1, "自恢复"),
    HUIYUN_PROCESSING(2, "慧云处理"),
    WORK_ORDER_PROCESSING(3, "工单处理");

    @Setter
    @Getter
    private Integer type;

    @Setter
    @Getter
    private String desc;
    
    /**
     * 获取状态描述
     */
    public static String getTreatMethodDesc(Integer alarmState) {
    	if (alarmState == null) {
    		return StrUtil.EMPTY;
		}
        AlarmTreatMethodEnum[] values = AlarmTreatMethodEnum.values();
    	for (AlarmTreatMethodEnum alarmClassStatusEnum : values) {
    		if (alarmClassStatusEnum.getType().equals(alarmState)) {
				return alarmClassStatusEnum.getDesc();
			}
		}
    	
    	return StrUtil.EMPTY;
    }
}