package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "控制标签下设备类型列表返回结果参数")
public class TabEquipTypeDTO {

    @ApiModelProperty("设备类型id, 对应物理世界classCode")
    private String equipTypeId;

    @ApiModelProperty("设备类型名称")
    private String name;

    @ApiModelProperty("控制标签")
    private Integer tabId;

    @ApiModelProperty("项目id")
    private String projectId;

    @ApiModelProperty("排序")
    private Integer equipTypeOrder;

    @ApiModelProperty("ibms中控对象类")
    private String ibmsClassCode;

    @ApiModelProperty("ibms场景code")
    private String ibmsSceneCode;

}