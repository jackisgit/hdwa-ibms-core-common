package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.NotBlank;

import javax.validation.constraints.NotNull;


@Data
@ApiModel
public class EquipTypeParam extends BaseParam {

    @ApiModelProperty(value = "集团编码")
    @NotBlank(message = "groupCode必填")
    private String groupCode;

    @ApiModelProperty(value = "设备类型名称")
    private String name;

    @ApiModelProperty(value = "控制标签id")
    @NotNull(message = "控制标签id不能为空")
    private Integer tabId;

    @ApiModelProperty("类型, 1:手控；2：自控(模式)；3：编组")
    @NotNull(message = "type 不允许为空")
    private Integer type;

}