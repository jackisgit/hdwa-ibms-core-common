package com.redxun.core.entity.alarm.request;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * 报警规则查询
 **/
@Data
public class AlarmTriggerQueryReqVO {

    @ApiModelProperty(value = "筛选关键字")
    private String keyWord;

    @ApiModelProperty(value = "每页大小")
    @NotNull(message = "size不能为空")
    private Integer size;

    @ApiModelProperty(value = "页码")
    @NotNull(message = "page不能为空")
    private Integer page;
}