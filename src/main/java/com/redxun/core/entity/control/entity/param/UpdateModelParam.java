package com.redxun.core.entity.control.entity.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.validation.constraints.NotBlank;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

@Data
@ApiModel
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class UpdateModelParam implements Serializable {

    @ApiModelProperty(value = "id")
    @NotBlank(message = "模式id必填")
    private String id;

    @ApiModelProperty(value = "模式名称")
    @NotBlank(message = "模式名称不能为空")
    private String name;

    @ApiModelProperty(value = "模式颜色")
    @NotBlank(message = "模式颜色不能为空")
    private String color;

    @ApiModelProperty(value = "模式顺序")
    @NotNull(message = "模式顺序不能为空")
    private Integer modelOrder;

}