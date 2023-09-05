package com.redxun.core.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author cgd
 * @Description:通用数据字典查询接口
 * @return
 * @date 2023/7/28 11:19 AM
 */
@Data
public class ConfigDictionaryDto {

    //@NotBlank(message = "集团编码不可为空")
    @ApiModelProperty(value = "集团编码", required = true)
    private String groupCode;

    @NotBlank(message = "项目ID不可为空")
    @ApiModelProperty(value = "项目ID", required = true)
    private String projectId;

    @ApiModelProperty(value = "字典编码")
    private String dictType;

    @ApiModelProperty(value = "父级编码")
    private String parentCode = "/";


}
