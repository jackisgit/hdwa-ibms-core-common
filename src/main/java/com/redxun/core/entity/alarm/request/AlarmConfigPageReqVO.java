package com.redxun.core.entity.alarm.request;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.redxun.core.entity.alarm.entity.AlarmDefine;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotEmpty;


@Data
@EqualsAndHashCode(callSuper = true)
public class AlarmConfigPageReqVO extends Page<AlarmDefine> {
	private static final long serialVersionUID = 1L;
	/**
     * 项目id
     */
    @ApiModelProperty(value = "项目id",required = true)
    @NotEmpty(message = "projectId不能为空")
    private String projectId;
    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id",required = true)
    @NotEmpty(message = "userId不能为空")
    private String userId;
    /**
     * 集团编号
     */
    @ApiModelProperty(value = "集团编号",required = true)
    @NotEmpty(message = "groupCode不能为空")
    private String groupCode;
    /**
     * 报警类型id
     */
    @ApiModelProperty(value = "报警类型id",required = true)
    //@NotEmpty(message = "报警类型id不能为空")
    private String itemId;
    /**
     * 报警对象类范围所需的1级code
     */
    @ApiModelProperty(value = "报警对象类范围所需的一级编码",required = true)
    @NotEmpty(message = "系统专业编号不能为空")
    private String ibmsSceneCode;
    /**
     * 报警对象类范围所需的2级code
     */
    @ApiModelProperty(value = "报警对象类范围所需的二级编码",required = true)
    @NotEmpty(message = "对象类编号不能为空")
    private String ibmsClassCode;
    /**
     * 报警等级
     */
    @ApiModelProperty(value = "报警等级")
    private String level;
    /**
     * 是否重点关注 0:不重点关注 1:重点关注
     */
    @ApiModelProperty(value = "是否重点关注 0:不重点关注 1:重点关注")
    private Integer concern;
    /**
     * 屏蔽状态（0：屏蔽，1：不屏蔽）
     */
    @ApiModelProperty(value = "屏蔽状态 0：屏蔽，1：不屏蔽）")
    private Integer open;

    @ApiModelProperty(value = "设备编号或设备名称")
    private String nameOrCode;

    @ApiModelProperty(value = "空间名称")
    private String spaceName;

    @ApiModelProperty(value = "楼层id")
    private String floorId;

    @ApiModelProperty(value = "对象类型 Eq Sp Sy")
    private String objType;
    /**
     * 是否自动转工单 0：否；1：是
     */
    @ApiModelProperty(value = "是否自动转工单")
    private Integer autoToWorkOrder;
    /**
     * 工单类型
     */
    @ApiModelProperty(value = "工单类型")
    private String workOrderType;

    @ApiModelProperty(value = "工单类型")
    private String workOrderTypeName;

    /**
     * 设备ID
     */
    @ApiModelProperty(value = "objId")
    private String objId;

    /**
     * 是否配置工单类型的筛选条件  0:不配置 1:配置 2:全部
     */
    @ApiModelProperty(value = "isWorkOrderType")
    private Integer isWorkOrderType;
}