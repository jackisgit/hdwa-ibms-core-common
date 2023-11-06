package com.redxun.core.entity.alarm.response;

import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 报警推荐触发配置导入Dto
 **/
@Data
public class ExcelAlarmTriggerResVO {

    @ExcelProperty(index = 0, value = "序号")
    @ApiModelProperty(value = "序号")
    private String sequence;

    @ExcelProperty(index = 1, value = "产品模块")
    @ApiModelProperty(value = "产品模块")
    private String ibmsSceneName;

    @ExcelProperty(index = 2, value = "模块编码")
    @ApiModelProperty(value = "模块编码")
    private String ibmsSceneCode;

    @ExcelProperty(index = 3, value = "系统名称")
    @ApiModelProperty(value = "系统名称")
    private String ibmsSysName;

    @ExcelProperty(index = 4, value = "系统编码")
    @ApiModelProperty(value = "系统编码")
    private String ibmsSysCode;

    @ExcelProperty(index = 5, value = "设备类型名称")
    @ApiModelProperty(value = "设备类型名称")
    private String ibmsClassName;

    @ExcelProperty(index = 6, value = "IBMS编码")
    @ApiModelProperty(value = "IBMS编码")
    private String ibmsClassCode;

    @ExcelProperty(index = 7, value = "类型编码")
    @ApiModelProperty(value = "类型编码")
    private String classCode;

    @ExcelProperty(index = 8, value = "报警类型名称")
    @ApiModelProperty(value = "报警类型名称")
    private String categoryGroupName;

    @ExcelProperty(index = 9, value = "报警类型编码")
    @ApiModelProperty(value = "报警类型编码")
    private String categoryGroupCode;

    @ExcelProperty(index = 10, value = "是前提条件")
    @ApiModelProperty(value = "是前提条件")
    private String whetherPreRequisites;

    @ExcelProperty(index = 11, value = "信息点名称")
    @ApiModelProperty(value = "信息点名称")
    private String infoCodeName;

    @ExcelProperty(index = 12, value = "信息点编码")
    @ApiModelProperty(value = "信息点编码")
    private String infoCode;
}