package com.redxun.core.entity.alarm;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@ApiModel(value = "报警对象规则配置")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AlarmDefineBatchSaveVO {
    /**
     * 类型id
     */
    @ApiModelProperty(value = "报警类型id")
    private String itemId;
    /**
     * 类型编码
     */
    @ApiModelProperty(value = "报警类型编号")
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
     * 前置触发条件
     */
    @ApiModelProperty(value = "前置触发条件")
    private String precondition;

    /**
     * 全量的触发条件后-前置触发条件 = 剩余的触发条件 leftCondition
     */
    @ApiModelProperty(value = "剩余的触发条件")
    private String leftcondition;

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
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;
    /**
     * 工单类型
     */
    @ApiModelProperty(value = "工单类型")
    private String workOrderType;

    /**
     * 报警分类
     */
    @ApiModelProperty(value = "报警分类")
    private Integer classStatus;

    /**
     * 报警对象类范围所需的1级code
     */
    @ExcelProperty(index = 8)
    @ApiModelProperty(value = "报警对象类范围所需的一级编码")
    private String ibmsSceneCode;
    /**
     * 报警对象类范围所需的2级code
     */
    @ExcelProperty(index = 9)
    @ApiModelProperty(value = "报警对象类范围所需的二级编码")
    private String ibmsClassCode;

    /**
     * 报警对象类范围所需的2级code名称
     */
    @ExcelProperty(index = 10)
    @ApiModelProperty(value = "报警对象类范围所需的二级编码名称")
    private String ibmsClassName;

    /**
     * 报警对象类code-中台的对象类code
     */
    @ExcelProperty(index = 5)
    @ApiModelProperty(value = "对象类编号")
    private String classCode;

    /**
     * 报警类型分组编码
     */
    @ExcelIgnore
    @ApiModelProperty(value = "报警类型分组编码")
    private String itemGroupCode;
    /**
     * 报警类型分组名称
     */
    @ExcelIgnore
    @ApiModelProperty(value = "报警类型分组名称")
    private String itemGroupName;

    /**
     * 项目id
     */
    @ExcelProperty(index = 0)
    @ApiModelProperty(value = "项目id",required = true)
    @NotBlank(message = "projectId不能为空")
    private String projectId;
    /**
     * 用户id
     */
    @ExcelProperty(index = 1)
    @ApiModelProperty(value = "用户id",required = true)
    @NotBlank(message = "userId不能为空")
    private String userId;

    /**
     * 用户id
     */
    @ExcelIgnore
    @ApiModelProperty(value = "用户名",required = true)
    private String userName;

    /**
     * 集团编号
     */
    @ExcelProperty(index = 2)
    @ApiModelProperty(value = "集团编号",required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;
}