package com.redxun.core.entity.control.param;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * <p>
 * 工作历查询入参
 * </p>
 *
 * @author chenxin
 * @since 2023/9/4
 */
@Data
public class WorkCalendarParam extends BaseParam {

    @NotBlank(message = "集团编码不允许为空")
    @ApiModelProperty(value = "集团编码", required = true)
    private String groupCode;

    @ApiModelProperty(value = "字典类型")
    private String dictType;

    @ApiModelProperty(value = "字典编码")
    private String dictCode;

    @NotBlank(message = "工作历起始日期不允许为空")
    @ApiModelProperty(value = "工作历起始日期yyyyMMdd", required = true)
    private String workDateStart;

    @NotBlank(message = "工作历结束日期不允许为空")
    @ApiModelProperty(value = "工作历结束日期yyyyMMdd", required = true)
    private String workDateEnd;

    @NotBlank(message = "用户ID不允许为空")
    @ApiModelProperty(value = "用户ID", required = true)
    private String userId;

}