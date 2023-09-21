package com.redxun.core.entity.control.entity.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.NotBlank;

import java.util.List;

@Data
@ApiModel
public class UpdatePlanParam {

    @NotBlank(message = "日程id必填")
    @ApiModelProperty(value = "日程id")
    private String id;

    @ApiModelProperty(value = "日程名称")
    private String name;

    @ApiModelProperty(value = "日程描述")
    private String planDesc;

    @ApiModelProperty(value = "日程说明")
    private String planExplain;

    @ApiModelProperty(value = "排序")
    private Integer planOrder;

    @ApiModelProperty(value = "新增的日程详情")
    private List<AddPlanDetailParam> addDetail;

    @ApiModelProperty(value = "修改的日程详情")
    private List<UpdatePlanDetailParam> updateDetail;

    @ApiModelProperty(value = "删除的日程详情")
    private List<String> deleteDetail;

}