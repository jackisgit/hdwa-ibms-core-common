package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "复制模式")
@NoArgsConstructor
public class CopyModelParam extends BaseParam {

    @ApiModelProperty(value = "集团编码")
    @NotBlank(message = "groupCode必填")
    private String groupCode;

    @ApiModelProperty(value = "模式名称")
    private String modelName;

    @ApiModelProperty(value = "模式颜色")
    @NotBlank(message = "模式颜色必填")
    private String color;

    @ApiModelProperty(value = "tab页id")
    @NotNull(message = "tab页id必填")
    private Integer tabId;

    @ApiModelProperty(value = "用户ID")
    private String userId;

    @ApiModelProperty(value = "模式顺序")
    private Integer modelOrder;

    @ApiModelProperty(value = "复制模式id")
    @NotNull(message = "复制模式id")
    private String copyModelId;



}