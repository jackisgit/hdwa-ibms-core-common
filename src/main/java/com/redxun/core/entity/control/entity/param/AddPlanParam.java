package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;


@Data
@ApiModel
public class AddPlanParam extends BaseParam {

    @ApiModelProperty(value = "集团编码")
    @NotBlank(message = "groupCode必填")
    private String groupCode;

    @ApiModelProperty(value = "日程名称")
    private String name;

    @ApiModelProperty(value = "复制模式id，默认值是modelId")
    private String copyModelId;

    @ApiModelProperty(value = "复制日程id")
    private String copyPlanId;

    @ApiModelProperty(value = "模式id")
    @NotBlank(message = "模式id必填")
    private String modelId;

    @ApiModelProperty(value = "用户ID")
    private String userId;

    @ApiModelProperty(value = "场景码")
    @NotBlank(message = "场景码必填")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "ibms类型编码")
    @NotBlank(message = "ibms类型编码必填")
    private String ibmsClassCode;

    @ApiModelProperty(value = "日程描述")
    private String planDesc;

    @ApiModelProperty(value = "日程说明")
    private String planExplain;

    @ApiModelProperty(value = "排序")
    private Integer planOrder;

    @ApiModelProperty(value = "日程详情")
    private List<AddPlanDetailParam> detail;

}