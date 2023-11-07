package com.redxun.core.entity.alarm.request;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class AlarmTypeQueryReqVO {

    @ApiModelProperty(value = "报警类型分组编码")
    private String categoryGroupCode;

    @ApiModelProperty(value = "报警类型分组名称")
    private String categoryGroupName;

    @ApiModelProperty(value = "排序")
    private Integer sequence;

    @ApiModelProperty(value = "筛选关键字")
    private String keyWord;

    @NotBlank(message = "集团编码不可为空")
    @ApiModelProperty(value = "集团编码", required = true)
    private String groupCode;

    @NotBlank(message = "项目ID不可为空")
    @ApiModelProperty(value = "项目ID", required = true)
    private String projectId;

    @ApiModelProperty(value = "每页大小")
    @NotNull(message = "size不能为空")
    private Integer size;

    @ApiModelProperty(value = "页码")
    @NotNull(message = "page不能为空")
    private Integer page;
}