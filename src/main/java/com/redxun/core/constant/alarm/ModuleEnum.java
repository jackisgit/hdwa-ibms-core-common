package com.redxun.core.constant.alarm;

public enum ModuleEnum {
    /**
     * 开闭店自检
     */
    general("通用"),
    shop("开闭店自检"),
    alarmdefinition("报警定义"),
    permission("权限管理"),
    modelmanagement("模式管理"),
    hadnover("交接班"),
    reportforms("报表管理"),
    systemlog("运行日志"),
    zhaoming("照明"),
    alarmtowork("报警转工单"),
    videoMonitor("视频监控"),
    calendar("系统日历")
    ;


    private final String typeName;

    private ModuleEnum(String typeName) {
        this.typeName = typeName;
    }

    public String getTypeName() {
        return typeName;
    }
}