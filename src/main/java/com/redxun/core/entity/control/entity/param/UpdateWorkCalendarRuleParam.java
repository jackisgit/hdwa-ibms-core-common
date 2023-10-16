package com.redxun.core.entity.control.entity.param;

import com.redxun.core.constant.WorkCalendarConstant;
import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.util.List;
import java.util.Set;

@Data
@ApiModel(value = "更新工作历规则参数")
public class UpdateWorkCalendarRuleParam extends BaseParam {

    @NotBlank(message = "集团编码不能为空")
    @ApiModelProperty(value = "集团编码")
    private String groupCode;

    @ApiModelProperty(value = "用户id")
    private String userId;

    @Valid
    @NotEmpty(message = "工作历规则，不可为空")
    @ApiModelProperty(value = "工作历规则", required = true)
    private List<WorkCalendarRuleVO> batchInfo;

    @Data
    public static class WorkCalendarRuleVO {

        @NotBlank(message = "主键id不能为空")
        @ApiModelProperty(value = "主键id", required = true)
        private String id;

        @NotBlank(message = "工作历id不能为空")
        @ApiModelProperty(value = "工作历id", required = true)
        private String calendarId;

        @NotBlank(message = "字典类型不能为空")
        @ApiModelProperty(value = "字典类型", required = true)
        private String dictType;

        @NotBlank(message = "dictCode不能为空")
        @ApiModelProperty(value = "字典编码", required = true)
        private String dictCode;

        @NotBlank(message = "开始日期不能为空")
        @Pattern(regexp = WorkCalendarConstant.DATE_REG_YYYYMMDD, message = "时间格式必须是yyyyMMdd")
        @ApiModelProperty(value = "开始日期[yyyyMMdd]", required = true)
        private String ruleDateStart;

        @NotBlank(message = "结束日期不能为空")
        @Pattern(regexp = WorkCalendarConstant.DATE_REG_YYYYMMDD, message = "时间格式必须是yyyyMMdd")
        @ApiModelProperty(value = "结束日期[yyyyMMdd]", required = true)
        private String ruleDateEnd;

        @NotBlank(message = "规则时间不能为空")
        @Pattern(regexp = WorkCalendarConstant.DATE_REG_HHMMSS, message = "时间格式必须是HHmmss")
        @ApiModelProperty(value = "规则时间[HHmmss]", required = true)
        private String ruleTime;

        @NotEmpty(message = "规则执行星期不能为空")
        @ApiModelProperty(value = "规则执行星期", required = true)
        private Set<String> value;

    }

}