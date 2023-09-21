package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@ApiModel
@NoArgsConstructor
@AllArgsConstructor
public class PlanDetailParam extends BaseParam {

    @ApiModelProperty(value = "日程id")
    private String planId;

    @ApiModelProperty(value = "模式id")
    private String modelId;

    @ApiModelProperty(value = "一级编码")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "二级编码")
    private String ibmsClassCode;

    @ApiModelProperty(value = "日程名称")
    private String name;

    @ApiModelProperty(value = "逻辑编组id")
    private String logicalGroupingId;

}