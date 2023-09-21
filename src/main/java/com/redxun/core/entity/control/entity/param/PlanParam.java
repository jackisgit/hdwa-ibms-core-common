package com.redxun.core.entity.control.entity.param;

import com.alibaba.fastjson.annotation.JSONField;
import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@ApiModel
@NoArgsConstructor
@AllArgsConstructor
public class PlanParam extends BaseParam {

    @ApiModelProperty(value = "模式id")
    private String modelId;

    @ApiModelProperty(value = "日程详情")
    @JSONField(name = "withPlanDetails")
    private boolean withPlanDetails = true;

    @ApiModelProperty(value = "场景码")
    @JSONField(name = "ibmsSceneCode")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "ibms码")
    @JSONField(name = "ibmsClassCode")
    private String ibmsClassCode;

    @ApiModelProperty(value = "日程Id")
    private String planId;

    @ApiModelProperty(value = "控制标签分组")
    private Integer tabGroup;

    @ApiModelProperty(value = "模式所在日期")
    private String modelDate;

    @ApiModelProperty(value = "逻辑编组id")
    private String logicalGroupingId;

}