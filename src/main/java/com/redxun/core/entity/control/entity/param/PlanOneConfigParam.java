package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel
public class PlanOneConfigParam extends BaseParam {

    @ApiModelProperty(value = "集团编码", required = true)
    @NotBlank(message = "集团编码不允许为空")
    private String groupCode;

    @ApiModelProperty(value = "模式id", required = true)
    @NotBlank(message = "模式id不能为空")
    private String modelId;

    @ApiModelProperty(value = "场景码code")
    @NotBlank(message = "场景码code不能为空")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "ibmsClassCode")
    @NotBlank(message = "ibmsClassCode不能为空")
    private String ibmsClassCode;

    @ApiModelProperty(value = "日程id")
    private String planId;

    @ApiModelProperty(value = "逻辑编组id")
    private String groupId;

    @ApiModelProperty(value = "楼层id")
    private String floorId;

    @ApiModelProperty(value = "用户id")
    private String userId;

}