package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel
public class PlanDTO {
    @ApiModelProperty(value = "日程id")
    private String id;

    @ApiModelProperty(value = "日程名称")
    private String name;

    @ApiModelProperty(value = "日程描述")
    private String planDesc;

    @ApiModelProperty(value = "日程说明")
    private String planExplain;

    @ApiModelProperty(value = "排序")
    private Integer planOrder;

    @ApiModelProperty(value = "使用日程的设备数量")
    private Integer useCount;

    @ApiModelProperty(value = "日程详情")
    private List<PlanDetailDTO> planDetails;

}