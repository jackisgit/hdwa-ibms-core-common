package com.redxun.core.entity.alarm.response;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.redxun.core.constant.alarm.AlarmStateEnum;
import com.redxun.core.entity.alarm.ConditionVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
public class AlarmRecordPageResVO {
    /**
     * 主键
     */
    private String id;

    /**
     * 主键
     */
    private String name;

    /**
     * 类对象id
     */
    private String objId;

    /**
     * 类型id
     */
    private String itemId;

    /**
     * 类型编码
     */
    private String itemCode;

    /**
     * 报警类型名称
     */
    private String itemName;

    /**
     * 对象名称
     */
    private String className;

    /**
     * 报警类型
     */
    private String objType;

    /**
     * 报警等级
     */
    private String level;

    /**
     * 报警等级描述
     */
    private String levelName;

    /**
     * 是否重点关注 0:不重点关注 1:重点关注
     */
    private Integer concern;

    /**
     * 屏蔽状态（0：不屏蔽，1：屏蔽）
     */
    private Integer open;

    /**
     * 是否自定义
     */
    private String userDefined;

    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 报警状态
     */
    @ApiModelProperty(value = "报警状态")
    private Integer state;

    @ApiModelProperty(value = "报警状态名称")
    public String getStateName() {
        return AlarmStateEnum.getAlarmStateDesc(state);
    }

    /**
     * 触发条件
     */
    private ConditionVO condition;

    /**
     * 生效开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime effectStartTime;

    /**
     * 生效结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime effectEndTime;

    /**
     * 报警性质
     */
    private Integer nature;

    /**
     * 处理方式
     */
    private Integer treatMode;

    /**
     * 处理状态
     */
    private Integer treatState;

    /**
     * 触发值信息
     */
    private JSONObject triggerInfo;

    /**
     * 恢复值信息
     */
    private JSONObject endInfo;

    /**
     * 报警触发时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime triggerTime;

    /**
     * 恢复时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    /**
     * 补充说明
     */
    private String supplement;

    /**
     * 批注
     */
    private JSONArray comment;

    /**
     * 报警持续时间
     */
    private String duration;

    private Long durationMilli;

    /**
     * 当前时间
     */
    private String currentTime;

    /**
     * 专业编码
     */
    private String majorCode;

    /**
     * 专业名称
     */
    private String majorName;

    /**
     * 系统编号
     */
    private String systemCode;

    /**
     * 系统名称
     */
    private String systemName;

    /**
     * 对象名称
     */
    private String objName;

    /**
     * 设备编号
     */
    private String objCode;

    private String bimFamilyName;

    private String floorId;

    private String floorName;

    /**
     * 报警区分
     */
    private Integer classStatus;

    private String buildId;

    private String buildName;

    private String spaceId;

    private String spaceName;

    /**
     * 地址-楼层+建筑+空间等
     */
    private String location;

    private Date createTime;

    /**
     * 报警类型分组编码
     */
    private String itemGroupCode;

    /**
     * 报警类型分组名称
     */
    private String itemGroupName;

    /**
     * 7日内累计自恢复数量（包含历史的），仅自恢复状态下返回
     */
    private Long alarmCount;

    private String orderState;

    private String orderStateDesc;

    /**
     * 是否自动转工单 0-否，1-是
     */
    private Integer autoToWorkOrder;

    private Integer recordCount;

    /**
     * 报警对象类范围所需的1级code
     */
    private String ibmsSceneCode;

    /**
     * 报警对象类范围所需的2级code
     */
    private String ibmsClassCode;

    /**
     * 报警对象类范围所需的2级code名称
     */
    private String ibmsClassName;

    /**
     * 报警对象类code-中台的对象类code
     */
    private String classCode;

    /**
     * 项目id
     */
    private String projectId;

    /**
     * 用户id
     */
    private String userId;

    private String userName;

    private String groupCode;

    private JSONArray associatedCamera;
}