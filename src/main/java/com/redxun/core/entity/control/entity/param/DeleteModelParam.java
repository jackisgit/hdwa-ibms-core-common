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
public class DeleteModelParam extends BaseParam {

    @ApiModelProperty(value = "id")
    @NotBlank(message = "模式id必填")
    private String id;

    @ApiModelProperty(value = "用户ID")
    private String userId;

}