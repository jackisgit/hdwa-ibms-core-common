package com.redxun.core.entity.alarm;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

/**
 * 报警记录
 */
@Data
@NoArgsConstructor
public class AlarmRecordCreateVO {

    public AlarmRecordCreateVO(String id, String objId, String itemId){
        this.id = id;
        this.objId = objId;
        this.itemId = itemId;
    }
    /**
     * 主键
     */
    @ApiModelProperty(value = "主键id")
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
    private Integer concern;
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime triggerTime;
    /**
     * 恢复时间
     */
    @ApiModelProperty(value = "效果时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime effectTime;
    /**
     * 补充说明
     */
    @ApiModelProperty(value = "补充说明")
    private String supplement;
    /**
     * 批注
     */
    @ApiModelProperty(value = "批注")
    private JSONArray comment;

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