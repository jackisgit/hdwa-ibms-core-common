package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.entity.dto.PlanDetailDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;


@Data
@ApiModel
public class UpdatePlanDetailParam extends PlanDetailDTO {

    @ApiModelProperty(value = "详情id")
    @NotBlank(message = "日程详情id必填")
    private String id;

}