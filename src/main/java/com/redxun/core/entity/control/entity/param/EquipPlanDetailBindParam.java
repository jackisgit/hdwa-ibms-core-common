package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.validation.constraints.NotBlank;

import java.util.List;

@Data
@ApiModel(value = "设备日程详情绑定")
@NoArgsConstructor
public class EquipPlanDetailBindParam extends BaseParam {

    @ApiModelProperty(value = "模式id不能为空", required = true)
    @NotBlank(message = "模式id不能为空")
    private String modelId;

    @ApiModelProperty(value = "集团编码", required = true)
    private String groupCode;

    @ApiModelProperty(value = "绑定参数")
    private List<BindParam> binding;

    @ApiModelProperty(value = "解绑参数")
    private List<BindParam> unbinding;

    @ApiModelProperty(value = "用户ID")
    private String userId;

    // 绑定/解绑参数
    @Data
    public static class BindParam {
        private String secondLogicalId;
        private String equipId;
        private String planDetailId;
        private Integer pointAction;
    }

}