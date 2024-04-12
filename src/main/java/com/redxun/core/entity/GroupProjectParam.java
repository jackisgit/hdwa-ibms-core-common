package com.redxun.core.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;


/**
 * @author cgd
 * @Description:集团编码、项目ID
 * @date 2023/7/28 3:29 PM
 */
@Data
public class GroupProjectParam {

    //@NotBlank(message = "集团编码不可为空")
    @ApiModelProperty(value = "集团编码", required = true)
    private String groupCode;

    @NotBlank(message = "项目ID不可为空")
    @ApiModelProperty(value = "项目ID", required = true)
    private String projectId;

    @ApiModelProperty(value = "产品模块编码")
    private String sceneCode;

    @ApiModelProperty(value = "ibms类型编码")
    private String classCode;

    @ApiModelProperty(value = "设备类型编码")
    private String classAbbrCode;

    //类型 设备：equipment  系统：system
    private String objType;
}
