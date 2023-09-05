package com.redxun.core.entity.control.param;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * <p>
 * 基础查询字段
 * </p>
 *
 * @author chenxin
 * @since 2023/9/4
 */
@Data
public class BaseParam implements Serializable {

    @NotBlank(message = "项目id不允许为空")
    @ApiModelProperty(value = "项目id", required = true)
    private String projectId;

}