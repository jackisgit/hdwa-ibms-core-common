package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 设备日程dto
 * </p>
 *
 * @author chenxin
 * @since 2023/7/31
 */
@Data
public class EquipPlanDTO implements Serializable {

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

}