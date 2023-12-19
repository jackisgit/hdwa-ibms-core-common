package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@ApiModel(value = "复制日程")
@NoArgsConstructor
public class CopyPlanParam extends BaseParam {

    @ApiModelProperty(value = "集团编码")
    @NotBlank(message = "groupCode必填")
    private String groupCode;

    @ApiModelProperty(value = "用户ID")
    private String userId;

    @ApiModelProperty(value = "模式顺序")
    private Integer planOrder;

    @ApiModelProperty(value = "复制日程id")
    @NotNull(message = "复制日程id")
    private String copyPlanId;

}