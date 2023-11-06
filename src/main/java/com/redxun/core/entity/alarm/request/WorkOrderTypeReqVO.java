package com.redxun.core.entity.alarm.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@ToString
@ApiModel
public class WorkOrderTypeReqVO {

    /**
     * 项目id
     */
    @NotBlank(message = "项目id不能为空")
    @ApiModelProperty(name = "projectId", value = "项目id", required = true)
    private String projectId;

    /**
     * 用户id
     */
    @NotBlank(message = "用户id不能为空")
    @ApiModelProperty(name = "userId", value = "用户id", required = true)
    private String userId;

    /**
     * 集团编码
     */
    @NotBlank(message = "集团编码不能为空")
    @ApiModelProperty(name = "groupCode", value = "集团编码", required = true)
    private String groupCode;

    @ApiModelProperty(name = "planName", value = "工单类型名称", required = true)
    private String planName;
}