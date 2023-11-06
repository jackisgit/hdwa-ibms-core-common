package com.redxun.core.constant.alarm;

public enum SystemTypeEnum {

    /**
     * 日志类型
     */
    alarmprocess("报警处理"),
    alarmdefinition("报警配置"),
    BJGL("报警管理"),
    XZBJDY("新增报警定义"),
    BJBJDY("编辑报警定义"),
    BJLXGL("报警类型隔离"),
    BJLXHF("报警类型恢复"),
    BJDYGL("报警定义隔离"),
    BJDYHF("报警定义恢复");

    private final String typeName;

    private SystemTypeEnum(String typeName) {
        this.typeName = typeName;
    }
}