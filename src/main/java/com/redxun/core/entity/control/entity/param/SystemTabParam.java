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
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "查询项目下tab页入参")
public class SystemTabParam extends BaseParam {

    @ApiModelProperty("集团编码")
    @NotBlank(message = "groupCode 不允许为空")
    private String groupCode;

    @ApiModelProperty("场景类型, 1:手控；2：自控(模式)；3：编组")
    @NotNull(message = "tabType 不允许为空")
    private Integer tabType;

}