package com.redxun.core.entity.control.entity.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 设备在离线状态DTO
 * </p>
 *
 * @author chenxin
 * @since 2023/9/13
 */
@Data
@ApiModel(value = "设备在离线状态DTO")
public class EquipOnlineStatusDTO implements Serializable {

    @JsonIgnore
    @ApiModelProperty("ID")
    private String id;

    @ApiModelProperty("产品模块编码")
    private String ibmsSceneCode;

    @ApiModelProperty("产品模块名称")
    private String ibmsSceneName;

    @ApiModelProperty("设备总数")
    private int equipCount;

    @ApiModelProperty("在线数量")
    private int onlineCount;

    @ApiModelProperty("离线数量")
    private int offlineCount;

    @JsonIgnore
    @ApiModelProperty("设备类型编码")
    private List<String> ibmsClassCodeList;

}