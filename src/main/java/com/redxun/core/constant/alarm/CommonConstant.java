package com.redxun.core.constant.alarm;

public interface CommonConstant {
	
	/** 隔离 */
	String ISOLATION = "0";
	
	/** 正常 */
    String OPEN = "1";

    /**
     * 中控字段-报警级别
     */
    String ALARM_LEVEL = "alarmLevel";

    /**
     * 报警最多可存的版本数量
     */
    Integer UPPER_LIMIT_VERSION_QUANTITY_ALARM = 6;

    String SERVER_ROOT_PATH = System.getProperty("user.dir");

    //标识-系统
    String SYSTEM_ID = "systemId";

    //标识-系统名称
    String SYSTEM_NAME = "系统";

    String PERIOD = "period";

    String START_TIME = "startTime";

    String END_TIME = "endTime";
}