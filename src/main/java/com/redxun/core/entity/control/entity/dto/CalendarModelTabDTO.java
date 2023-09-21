package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 日历模式tab
 * </p>
 *
 * @author chenxin
 * @since 2023/9/6
 */
@Data
@ApiModel(value = "日历模式tab")
public class CalendarModelTabDTO implements Serializable {

    @ApiModelProperty("控制标签id")
    private Integer tabId;

    @ApiModelProperty("控制标签名称")
    private String tabName;

    @ApiModelProperty("标签关联模式列表")
    private List<TabModel> modelList;

    @Data
    public static class TabModel {

        @ApiModelProperty("模式id")
        private String modelId;

        @ApiModelProperty("模式名称")
        private String modelName;

        @ApiModelProperty("模式颜色")
        private String modelColor;

    }

}