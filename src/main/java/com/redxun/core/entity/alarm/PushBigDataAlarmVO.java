package com.redxun.core.entity.alarm;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 对接大数据中心设备报警数据
 **/
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PushBigDataAlarmVO {

    /**
     * 消息编号
     */
    private String msgID;

    /**
     * 发送时间戳 2018-07-20 11:12:35
     */
    private String sendTime;

    /**
     * 广场代码
     */
    private String buildingCode;

    /**
     * 消息类型
     */
    private String msgType;

    /**
     * 文档版本
     */
    private String version;

    /**
     * 报警ID
     */
    private String alarmID;

    /**
     * 主点位：
     * 对应报警定义中主参数的点位编码点位编码参考《慧云系统数据字典》
     * 例：AHU_ReturnAirTemp）
     */
    private String paramEnName;

    /**
     * 设备ID
     */
    private String deviceUID;

    /**
     * 主设备名称
     */
    private String deviceCnName;

    /**
     * 设备类型
     */
    private String deviceType;

    /**
     * 第二个点位
     */
    private String secondParamEnName;

    /**
     * 第二个设备ID
     */
    private String secondDeviceUID;

    /**
     * 第三个点位
     */
    private String thirdParamEnName;

    /**
     * 第三个设备ID
     */
    private String thirdDeviceUID;

    /**
     * 报警时间
     */
    private String alarmTime;

    /**
     * HIGH:高/严重
     * MIDDLE-H:中高，
     * MIDDLE:中/较重
     * MIDDLE-L：中低，
     * LOW:低/一般
     * 例：LOW
     */
    private String alarmLevel;

    /**
     * 报警描述
     */
    private String alarmDes = "NULL";

    /**
     * 报警判定类型
     * REALFAULT:真实故障，
     * MISTAKE:误报，
     * DEBUG:调试，
     * AUTORECOVER:系统自动处理进入“已恢复”
     * UNSORTED：未分类
     * 例：REALFAULT
     */
    private String alarmClass;

    /**
     * 报警分类
     * RUNALARM：运行报警；
     * DEVICEALARM:设备报警
     * 例：DEVICEALARM
     */
    private String alarmType;

    /**
     * 当前状态
     */
    private String state;

    /**
     * 状态更新时间
     */
    private String operationTime;

    /**
     * 操作人账号
     */
    @JSONField(name = "CTX")
    private String CTX;

    /**
     * 批注
     */
    @JSONField(name = "note")
    private String note;
}