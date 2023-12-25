package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class LightingScenePlanDetailDTO {


    @ApiModelProperty(value = "设备id")
    private String equipId;

    @ApiModelProperty(value = "设备编码")
    private String equipCode;

    @ApiModelProperty(value = "设备名称")
    private String equipName;

    @ApiModelProperty(value = "日程id")
    private String planId = "";

    @ApiModelProperty(value = "日程名称")
    private String planName;

    @ApiModelProperty(value = "日程描述")
    private String planDesc;

    @ApiModelProperty(value = "逻辑分组名称")
    private String groupName;

    @ApiModelProperty(value = "设备位置")
    private String location;

    //日程明细列表
    private List<LightingDetailListDTO> lightingDetails;

}