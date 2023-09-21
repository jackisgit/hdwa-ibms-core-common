package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel
@NoArgsConstructor
public class DeleteCalendarDateParam extends BaseParam {

    @NotBlank(message = "集团编码不能为空")
    @ApiModelProperty(value = "集团编码")
    private String groupCode;

    @NotBlank(message = "工作历日期不能为空")
    @ApiModelProperty(value = "工作历日期")
    private String workDate;

    @NotBlank(message = "字典类型不能为空")
    @ApiModelProperty(value = "字典类型")
    private String dictType;

    @ApiModelProperty(value = "用户id")
    private String userId;

}