package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.NotBlank;

import java.util.List;

@Data
@ApiModel
public class PatchUpdatePlanParam extends BaseParam {

    @ApiModelProperty(value = "集团编码")
    private String groupCode;

    @ApiModelProperty(value = "模式id")
    @NotBlank(message = "模式id必填")
    private String modelId;

    @ApiModelProperty(value = "设备类型")
    private String equipType;

    @ApiModelProperty(value = "场景码")
    @NotBlank(message = "场景码必填")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "ibms类型编码")
    @NotBlank(message = "ibmsClassCode必填")
    private String ibmsClassCode;

    @ApiModelProperty(value = "一级编组")
    private String logicalGroupingId;

    @ApiModelProperty(value = "要更新的日程列表")
    private List<UpdatePlanParam> list;

    @ApiModelProperty(value = "用户ID")
    private String userId;

}