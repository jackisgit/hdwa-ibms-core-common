package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
@ApiModel
public class ModelParam extends BaseParam {

    @ApiModelProperty(value = "tab页id")
    @NotNull(message = "tab页id必填")
    private Integer tabId;

    public ModelParam() {
    }

    public ModelParam(String projectId) {
        this.setProjectId(projectId);
    }

}