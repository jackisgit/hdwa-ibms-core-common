package com.redxun.core.entity.alarm.response;

import com.redxun.core.entity.alarm.ConditionVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(value = "报警类型")
@Data
public class AlarmItemResVO {

    @ApiModelProperty(value = "主键")
    private String id;
    /**
     * 类型编码
     */
    @ApiModelProperty(value = "报警类型编码")
    private String itemCode;
    /**
     * 类型名称
     */
    @ApiModelProperty(value = "报警类型名称")
    private String name;
    /**
     * 报警类型
     */
    @ApiModelProperty(value = "报警类型")
    private String objType;
    /**
     * 触发条件
     */
    @ApiModelProperty(value = "触发条件")
    private ConditionVO conditionVO;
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
    @ApiModelProperty(value = "屏蔽状态（0：屏蔽，1：不屏蔽）")
    private Integer open;
    /**
     * 是否自定义
     */
    @ApiModelProperty(value = "是否自定义")
    private String userDefined;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "报警类型下报警规则的隔离情况")
    private String openStatus;

    @ApiModelProperty(value = "报警类型下报警规则的自动转工单情况")
    private String auto2WorkOrderStatus;

    @ApiModelProperty(value = "总的规则数量")
    private Integer sumRuleNum;

    @ApiModelProperty(value = "隔离的规则数量")
    private Integer openedNum;

    @ApiModelProperty(value = "未隔离的规则数量")
    private Integer noOpenNum;

    @ApiModelProperty(value = "未自动转工单的规则数量")
    private Integer noAuto2WorkOrderNum;

    @ApiModelProperty(value = "自动转工单的规则数量")
    private Integer auto2WorkOrderNum;

    @ApiModelProperty(value = "对象类编号")
    private String classCode;

    @ApiModelProperty(value = "集团编号", required = true)
    private String groupCode;

    @ApiModelProperty(value = "报警对象类范围所需的二级编码")
    private String ibmsClassCode;

    @ApiModelProperty(value = "报警对象类范围所需的二级编码名称")
    private String ibmsClassName;

    @ApiModelProperty(value = "报警对象类范围所需的一级编码")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "报警类型分组编码")
    private String itemGroupCode;

    @ApiModelProperty(value = "报警类型分组名称")
    private String itemGroupName;

    @ApiModelProperty(value = "项目id", required = true)
    private String projectId;
}