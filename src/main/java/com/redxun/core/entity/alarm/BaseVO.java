package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@ToString
@ApiModel(description = "基础DTO")
public class BaseVO {

    /*
     * 项目id
     */
    @NotBlank(message = "项目id不能为空")
    @ApiModelProperty(name = "projectId", value = "项目id", required = true)
    private String projectId;

    /*
     * 用户id
     */
    //@NotBlank(message = "用户id不能为空")
    @ApiModelProperty(name = "userId", value = "用户id", required = true)
    private String userId;

    /*
     * 集团编码
     */
    @NotBlank(message = "集团编码不能为空")
    @ApiModelProperty(name = "groupCode", value = "集团编码", required = true)
    private String groupCode;

    /*
     * 应用id
     */
    // @NotBlank(message = "用户id不能为空")
    @ApiModelProperty(name = "appId", value = "应用id", required = true)
    private String appId;
}