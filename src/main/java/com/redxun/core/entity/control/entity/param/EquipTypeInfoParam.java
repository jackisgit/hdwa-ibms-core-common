package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
@ApiModel(value = "信息点查询入参")
public class EquipTypeInfoParam extends BaseParam {
    @ApiModelProperty("信息点id")
    private String infoId;

    @ApiModelProperty(value = "集团编码", position = 1, required = true)
    @NotBlank(message = "groupCode 不允许为空")
    private String groupCode;

    @ApiModelProperty("标记是否为自控虚点")
    private Integer isVirtual;

    @ApiModelProperty("信息点详情")
    private String detail;

    @ApiModelProperty("场景码")
    @NotBlank(message = "ibmsSceneCode必填")
    private String ibmsSceneCode;

    @ApiModelProperty("ibmscode")
    @NotBlank(message = "ibmsClassCode必填")
    private String ibmsClassCode;

}