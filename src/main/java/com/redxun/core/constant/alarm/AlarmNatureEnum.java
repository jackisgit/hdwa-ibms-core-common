package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * 报警性质枚举类
 */
@AllArgsConstructor
public enum AlarmNatureEnum {
    MISTAKE(1, "误报"),
    TRUE(2, "真实报警"),
    TEST(3, "设备测试");

    @Setter
    @Getter
    private Integer type;

    @Setter
    @Getter
    private String desc;
    
    /**
     * 获取状态描述
     */
    public static String getAlarmNatureDesc(Integer nature) {
    	if (nature == null) {
    		return StrUtil.EMPTY;
		}
        AlarmNatureEnum[] values = AlarmNatureEnum.values();
    	for (AlarmNatureEnum alarmNatureEnum : values) {
    		if (alarmNatureEnum.getType().equals(nature)) {
				return alarmNatureEnum.getDesc();
			}
		}
    	
    	return StrUtil.EMPTY;
    }
}