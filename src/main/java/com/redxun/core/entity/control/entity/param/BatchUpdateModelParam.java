package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.util.List;


@Data
@ApiModel
@NoArgsConstructor
public class BatchUpdateModelParam extends BaseParam {

    @ApiModelProperty(value = "控制标签id")
    @NotNull(message = "控制标签id必填")
    private Integer tabId;

    @ApiModelProperty(value = "要更新的模式列表")
    private List<UpdateModelParam> list;

    @ApiModelProperty(value = "用户ID")
    private String userId;

}