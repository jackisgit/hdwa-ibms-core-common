package com.redxun.core.entity.alarm;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

/**
 * 报警定义发送
 */
@Data
@Builder
public class AlarmPushMessageVO {

    @ApiModelProperty(notes = "消息编号 必填")
    private String msgID;

    @ApiModelProperty(notes = "发送时间戳 必填")
    private String sendTime;

    @ApiModelProperty(notes = "广场代码 必填")
    private String buildingCode;

    @ApiModelProperty(notes = "消息类型 必填")
    private String msgType = "ALARMDEF";

    @ApiModelProperty(notes = "文档版本 必填")
    private String version = "v2.0";

    @ApiModelProperty(notes = "数据批次号")
    private Integer batchNo;

    @ApiModelProperty(notes = "操作类型 默认为新增")
    private String operationType;

    @ApiModelProperty(notes = "数据变化时间 必填")
    private String operationTime;

    @ApiModelProperty(notes = "定义ID 必填")
    private String alarmDefID;

    @ApiModelProperty(notes = "报警名称 必填")
    private String alarmDefCnName;

    @ApiModelProperty(notes = "报警级别 HIGH:严重 MIDDLE:较重 LOW:一般 HIGH:高 MIDDLE-H:中高 MIDDLE:中 MIDDLE-L:中低 LOW:低 必填")
    private String alarmLevel;

    @ApiModelProperty(notes = "报警类型 RUNALARM：运行报警 DEVICEALARM：设备报警 必填")
    private String alarmType;

    @ApiModelProperty(notes = "报警描述 选填")
    private String alarmDes;

    @ApiModelProperty(notes = "是否生效/隔离 YES:生效/非隔离（默认值） NO:无效/隔离 必填")
    private String isApplied;

    @ApiModelProperty(notes = "重点关注报警 YES:是重点关注（默认值） NO:不是重点关注 必填")
    private String isImportant;

    @ApiModelProperty(notes = "主设备ID 必填")
    private String deviceUID;

    @ApiModelProperty(notes = "设备名称 必填")
    private String deviceCnName;

    @ApiModelProperty(notes = "设备所属系统 必填")
    private String systemCode;

    @ApiModelProperty(notes = "设备类型 必填")
    private String deviceType;

    @ApiModelProperty(notes = "主参数 必填")
    private String paramEnName;

    @ApiModelProperty(notes = "主参数正常上限 选填")
    private String upLimit;

    @ApiModelProperty(notes = "主参数正常下限 选填")
    private String downLimit;

    @ApiModelProperty(notes = "主参数报警触发值 选填")
    private String triggerValue;

    @ApiModelProperty(notes = "持续时长 必填")
    private Integer duration;

    @ApiModelProperty(notes = "开始时间 必填")
    private String startTime;

    @ApiModelProperty(notes = "结束时间 必填")
    private String endTime;

    @ApiModelProperty(notes = "第二个参数是否有效 NO：不生效 YES：生效 本字段传“NO”，且后续6个字段传空；  必填")
    private String secondParamEnable;

    @ApiModelProperty(notes = "第三个设备ID 选填")
    private String thirdDeviceUID;

    @ApiModelProperty(notes = "第二个设备ID 选填")
    private String secondDeviceUID;

    @ApiModelProperty(notes = "第二个设备类型 选填")
    private String secondDeviceType;

    @ApiModelProperty(notes = "第二个参数编码 选填")
    private String secondParamEnName;

    @ApiModelProperty(notes = "第二个参数上限 选填")
    private String secondUpLimit;

    @ApiModelProperty(notes = "第二个参数下限 选填")
    private String secondDownLimit;

    @ApiModelProperty(notes = "第二个参数触发值 选填")
    private String secondTriggerValue;

    @ApiModelProperty(notes = "第三个设备类型 选填")
    private String thirdDeviceType;

    @ApiModelProperty(notes = "第三个参数名称 选填")
    private String thirdParamEnName;

    @ApiModelProperty(notes = "第三个参数正常上限 选填")
    private String thirdUpLimit;

    @ApiModelProperty(notes = "第三个参数正常下限 选填")
    private String thirdDownLimit;

    @ApiModelProperty(notes = "第三个参数报警触发值 选填")
    private String thirdTriggerValue;

    @ApiModelProperty(notes = "第三个参数是否有效 选填")
    private String thirdParamEnable;

    @JSONField(name = "FBParamEnName")
    @ApiModelProperty(notes = "反馈点 选填")
    private String FBParamEnName;
}
