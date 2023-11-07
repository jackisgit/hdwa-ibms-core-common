package com.redxun.core.entity.alarm;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 报警记录修改
 */
@Data
@NoArgsConstructor
public class AlarmRecordUpdateVO {
	
    @ApiModelProperty(value = "集团编码")
    private String groupCode;
    
    @ApiModelProperty(value = "项目ID")
    private String projectId;
    
    /**
     * 报警记录ID
     */
    @ApiModelProperty(value = "报警记录id")
    private String id;
    /**
     * 类对象id
     */
    @ApiModelProperty(value = "类对象id")
    private String objId;
    /**
     * 类型id
     */
    @ApiModelProperty(value = "类型id")
    private String itemId;
    /**
     * 类型编码
     */
    @ApiModelProperty(value = "类型编码")
    private String itemCode;
    /**
     * 报警类型
     */
    @ApiModelProperty(value = "报警类型")
    private String objType;
    /**
     * 触发条件
     */
    @ApiModelProperty(value = "触发条件")
    private ConditionVO condition;
    /**
     * 报警等级
     */
    @ApiModelProperty(value = "报警等级")
    private String level;
    /**
     * 是否重点关注 0:不重点关注 1:重点关注
     */
    @ApiModelProperty(value = "是否重点关注 0:不重点关注 1:重点关注")
    private Boolean concern;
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
    /**
     * 报警性质
     */
    @ApiModelProperty(value = "报警性质")
    private Integer nature;
    /**
     * 处理方式
     */
    @ApiModelProperty(value = "处理方式")
    private Integer treatMode;
    /**
     * 处理状态
     */
    @ApiModelProperty(value = "处理状态")
    private Integer treatState;
    /**
     * 触发值信息
     */
    @ApiModelProperty(value = "触发值信息")
    private JSONObject triggerInfo;
    /**
     * 恢复值信息
     */
    @ApiModelProperty(value = "恢复值信息")
    private JSONObject endInfo;
    /**
     * 报警触发时间
     */
    @ApiModelProperty(value = "报警触发时间")
    private LocalDateTime triggerTime;
    /**
     * 恢复时间
     */
    @ApiModelProperty(value = "恢复时间")
    private LocalDateTime endTime;
    
    /** 补充说明 */
    @ApiModelProperty(value = "补充说明")
    private String supplement;
    
    /** 批注 */
    @ApiModelProperty(value = "批注")
    private JSONArray comment;

    @ApiModelProperty(value = "是否边缘端发送消息")
    private boolean edgeTrigger = false;
}