package com.redxun.core.entity.alarm;

import com.alibaba.fastjson.JSONArray;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 报警定义实例
 */
@Data
@ApiModel
public class AlarmDefineDetailVO {

    @ApiModelProperty(value = "报警定义id")
    private String id;
    /**
     * 对象id
     */
    @ApiModelProperty(value = "对象id")
    private String objId;
    /**
     * 类型id
     */
    @ApiModelProperty(value = "报警类型id")
    private String itemId;
    /**
     * 类型编码
     */
    @ApiModelProperty(value = "报警类型编码")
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
    private Integer concern;
    /**
     * 屏蔽状态（0：不屏蔽，1：屏蔽）
     */
    @ApiModelProperty(value = "屏蔽状态（0：不屏蔽，1：屏蔽）")
    private Integer open;
    /**
     * 是否自定义
     */
    @ApiModelProperty(value = "是否自定义")
    private String userDefined;

    /**
     * 报警前置条件
     */
    @ApiModelProperty(value = "报警前置条件")
    private JSONArray precondition;

    /**
     * 报警运行参数条件
     */
    @ApiModelProperty(value = "报警运行参数条件")
    private JSONArray leftcondition;

    /**
     * 空间名称
     */
    private String spaceName;

    /**
     * 空间ID
     */
    private String spaceId;

    /**
     * 设备名称
     */
    private String localName;

    /**
     * 设备编码
     */
    private String localId;

    /**
     * 楼层ID
     */
    private String floorId;

    /**
     * 楼层名称
     */
    private String floorName;

    /**
     * 工单类型名称
     */
    private String workOrderTypeName;

    /**
     * 报警对象类范围所需的1级code
     */
    @ApiModelProperty(value = "报警对象类范围所需的一级编码")
    private String ibmsSceneCode;
    /**
     * 报警对象类范围所需的2级code
     */
    @ApiModelProperty(value = "报警对象类范围所需的二级编码")
    private String ibmsClassCode;

    /**
     * 报警对象类范围所需的2级code名称
     */
    @ApiModelProperty(value = "报警对象类范围所需的二级编码名称")
    private String ibmsClassName;

    /**
     * 报警对象类code-中台的对象类code
     */
    @ApiModelProperty(value = "对象类编号")
    private String classCode;

    /**
     * 报警类型分组编码
     */
    @ApiModelProperty(value = "报警类型分组编码")
    private String itemGroupCode;
    /**
     * 报警类型分组名称
     */
    @ApiModelProperty(value = "报警类型分组名称")
    private String itemGroupName;

    /**
     * 项目id
     */
    @ApiModelProperty(value = "项目id", required = true)
    @NotBlank(message = "projectId不能为空")
    private String projectId;
    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id", required = true)
    @NotBlank(message = "userId不能为空")
    private String userId;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户名", required = true)
    private String userName;

    /**
     * 集团编号
     */
    @ApiModelProperty(value = "集团编号", required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;
}