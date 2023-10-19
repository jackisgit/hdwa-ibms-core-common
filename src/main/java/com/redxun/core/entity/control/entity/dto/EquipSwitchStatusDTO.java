package com.redxun.core.entity.control.entity.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 设备开关状态DTO
 * </p>
 *
 * @author chenxin
 * @since 2023/9/13
 */
@Data
@ApiModel(value = "设备开关状态DTO")
public class EquipSwitchStatusDTO implements Serializable {

    @ApiModelProperty("ID")
    private String id;

    @ApiModelProperty("产品模块编码")
    private String ibmsSceneCode;

    @ApiModelProperty("产品模块名称")
    private String ibmsSceneName;

    @ApiModelProperty("设备类型编码")
    private String ibmsClassCode;

    @ApiModelProperty("设备类型名称")
    private String ibmsClassName;

    @ApiModelProperty("设备数量")
    private Integer equipCount;

    @ApiModelProperty("设备开启数量")
    private Integer openCount;

    @ApiModelProperty("设备报警数量")
    private Integer alarmCount;

    @JsonIgnore
    private List<String> equipIdList;

}