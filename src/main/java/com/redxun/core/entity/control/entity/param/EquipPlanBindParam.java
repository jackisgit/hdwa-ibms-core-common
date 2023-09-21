package com.redxun.core.entity.control.entity.param;

import cn.hutool.core.collection.CollectionUtil;
import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@ApiModel(value = "设备日程绑定")
@Data
public class EquipPlanBindParam extends BaseParam {

    @ApiModelProperty(value = "模式id")
    @NotBlank(message = "模式id不能为空")
    private String modelId;

    @ApiModelProperty(value = "绑定参数")
    private List<BindParam> binding;

    @ApiModelProperty(value = "解绑参数")
    private List<BindParam> unbinding;

    @ApiModelProperty(value = "用户ID")
    private String userId;

    // 绑定/解绑参数
    @Data
    public static class BindParam {
        String equipId;
        String planId;
    }

    public List<String> equipIdList() {
        List<String> result = new ArrayList<>();
        if (CollectionUtil.isNotEmpty(this.getUnbinding())) {
            result.addAll(this.getUnbinding().stream().map(BindParam::getEquipId).collect(Collectors.toList()));
        }
        if (CollectionUtil.isNotEmpty(this.getBinding())) {
            result.addAll(this.getBinding().stream().map(BindParam::getEquipId).collect(Collectors.toList()));
        }
        return result;
    }

}