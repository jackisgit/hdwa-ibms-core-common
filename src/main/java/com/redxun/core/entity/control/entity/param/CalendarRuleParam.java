package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
@ApiModel
public class CalendarRuleParam extends BaseParam {

    @NotBlank(message = "集团编码不能为空")
    @ApiModelProperty(value = "集团编码")
    private String groupCode;

    @NotBlank(message = "工作历id不能为空")
    @ApiModelProperty(value = "工作历id")
    private String calendarId;

    @ApiModelProperty(value = "字典类型")
    private String dictType;

}