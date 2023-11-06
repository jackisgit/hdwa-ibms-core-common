package com.redxun.core.constant.alarm;

/**
 * 系统常量
 */
public interface SystemConstant {

    String LIMIT = "LIMIT 0,1";

    Integer INTEGER_TWO = 2;
    /**
     * 每隔1000条存储数据库，然后清理list ，方便内存回收
     */
    Integer BATCH_COUNT = 1000;
    
    String SYSTEM_ID = "systemId";
}