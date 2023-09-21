package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@ApiModel(value = "查询tab也列表返回结果参数")
public class SystemTabDTO implements Serializable {

    @ApiModelProperty("标签id 1:暖通空调；2：公共照明；3：夜景照明")
    private Integer tabId;

    @ApiModelProperty("tab页名称")
    private String name;

    @ApiModelProperty("项目id")
    private String projectId;

    @ApiModelProperty("标签排序")
    private Integer tabOrder;

}