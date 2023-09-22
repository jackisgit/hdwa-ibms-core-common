package com.redxun.core.entity.alarm.request;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class AlarmRecordReqVO {
    /**
     * 主键
     */
    @ApiModelProperty(value = "主键id")
    private String id;

    @ApiModelProperty(value = "报警名称")
    private String name;
    /**
     * 类对象id
     */
    @ApiModelProperty(value = "类对象id")
    private String objId;
    /**
     * 类对象id集合
     */
    @ApiModelProperty(value = "类对象id集合")
    private Set<String> objIds;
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
     * 报警类型名称
     */
    @ApiModelProperty(value = "报警类型名称")
    private String itemName;
    /**
     * 对象名称
     */
    @ApiModelProperty(value = "对象名称")
    private String className;
    /**
     * 报警类型
     */
    @ApiModelProperty(value = "报警类型")
    private String objType;
    /**
     * 报警等级
     */
    @ApiModelProperty(value = "报警等级")
    private String level;
    /**
     * 报警等级描述
     */
    @ApiModelProperty(value = "报警等级描述")
    private String levelName;
    /**
     * 是否重点关注 0:不重点关注 1:重点关注
     */
    @ApiModelProperty(value = "是否重点关注 0:不重点关注 1:重点关注")
    private Boolean concern;
    /**
     * 屏蔽状态（0：屏蔽，1：不屏蔽）
     */
    @ApiModelProperty(value = "屏蔽状态（0：屏蔽，1：不屏蔽）")
    private Boolean open;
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
     * 处理状态，集合
     */
    @ApiModelProperty(value = "处理状态，集合")
    private Set<Integer> treatStates;
    
    /**
     * 触发值信息
     */
    @ApiModelProperty(value = "触发值信息")
    private String triggerInfo;
    /**
     * 恢复值信息
     */
    @ApiModelProperty(value = "恢复值信息")
    private String endInfo;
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
    /**
     * 补充说明
     */
    @ApiModelProperty(value = "补充说明")
    private String supplement;
    /**
     * 批注
     */
    @ApiModelProperty(value = "批注")
    private String comment;

    @ApiModelProperty(value = "专业编码")
    private String majorCode;

    @ApiModelProperty(value = "专业名称")
    private String majorName;
    /**
     * 系统编号
     */
    @ApiModelProperty(value = "系统编号")
    private String systemCode;
    /**
     * 系统名称
     */
    @ApiModelProperty(value = "系统名称")
    private String systemName;
    /**
     * 对象名称
     */
    @ApiModelProperty(value = "对象名称")
    private String objName;
    /**
     * 设备编号
     */
    @ApiModelProperty(value = "设备编号")
    private String localId;

    @ApiModelProperty(value = "楼层id")
    private String floorId;

    @ApiModelProperty(value = "楼层名称")
    private String floorName;

    @ApiModelProperty(value = "建筑id")
    private String buildId;

    @ApiModelProperty(value = "建筑名称")
    private String buildName;

    @ApiModelProperty(value = "空间id")
    private String spaceId;

    @ApiModelProperty(value = "空间名称")
    private String spaceName;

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
