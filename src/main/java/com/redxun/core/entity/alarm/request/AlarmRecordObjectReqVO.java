package com.redxun.core.entity.alarm.request;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@ToString(callSuper = true)
public class AlarmRecordObjectReqVO {

    @ApiModelProperty(value = "报警对象类范围所需的一级编码")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "报警对象类范围所需的二级编码")
    private String ibmsClassCode;

    /** 类型id */
    //@NotBlank(message = "报警类型，不可为空")
    @ApiModelProperty(value = "报警类型ID", required = true)
    private String itemId;

    /**
     * 报警对象ID
     */
    @NotBlank(message = "报警对象，不可为空")
    @ApiModelProperty(value = "报警对象ID", required = true)
    private String objId;

    /** 0 实实时报警  1，历史报警 */
    @ApiModelProperty(value = "0 实时报警  1，历史报警，默认为0")
    private int dealType = 0;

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

