package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.validation.constraints.NotBlank;

import javax.validation.constraints.NotNull;

@Data
@Builder
@ApiModel
@NoArgsConstructor
@AllArgsConstructor
public class CalendarModelParam extends BaseParam {

    @ApiModelProperty(value = "集团编码")
    @NotBlank(message = "groupCode必填")
    private String groupCode;

    @ApiModelProperty(value = "查询年份")
//    @NotNull(message = "year必填")
    private Integer year;

    @ApiModelProperty(value = "查询日期")
    private String dateTime;

}