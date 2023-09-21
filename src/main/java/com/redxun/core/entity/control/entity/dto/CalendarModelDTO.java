package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 系统日历绑定模式关联关系
 * </p>
 *
 * @author chenxin
 * @since 2023/8/7
 */
@Data
@ApiModel(value = "系统日历绑定模式关联关系")
public class CalendarModelDTO implements Serializable {

    @ApiModelProperty("模式id")
    private String modelId;

    @ApiModelProperty("模式名称")
    private String modelName;

    @ApiModelProperty("模式颜色")
    private String modelColor;

    @ApiModelProperty("控制标签id")
    private Integer tabId;

    @ApiModelProperty("控制标签名称")
    private String tabName;

}