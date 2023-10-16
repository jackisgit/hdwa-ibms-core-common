package com.redxun.core.entity.control.entity.vo;

import com.redxun.core.constant.WorkCalendarConstant;
import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import java.util.List;
import java.util.Set;

@Data
public class CreateWorkCalendarRuleParam extends BaseParam {

    @NotBlank(message = "用户ID不可为空")
    @ApiModelProperty(value = "用户ID", required = true)
    private String userId;

    @NotBlank(message = "集团编码不可为空")
    @ApiModelProperty(value = "集团编码", required = true)
    private String groupCode;

    @ApiModelProperty(value = "是否删除此工作历下已存在的规则，重新添加，默认false")
    private Boolean isDelete;

    @Valid
    @NotEmpty(message = "工作历规则，不可为空")
    @ApiModelProperty(value = "工作历规则", required = true)
    private List<WorkCalendarRuleVO> batchInfo;

    @Data
    public static class WorkCalendarRuleVO {

        @NotBlank(message = "工作历ID不可为空")
        @ApiModelProperty(value = "工作历ID", required = true)
        private String calendarId;

        @NotBlank(message = "dictType不可为空")
        @ApiModelProperty(value = "字典类型", required = true)
        private String dictType;

        @NotBlank(message = "dictCode不可为空")
        @ApiModelProperty(value = "字典数据code", required = true)
        private String dictCode;

        @NotBlank(message = "ruleDateStart不可为空")
        @ApiModelProperty(value = "开始日期[YYYYMMDD]", required = true)
        @Pattern(regexp = WorkCalendarConstant.DATE_REG_YYYYMMDD, message = "时间格式必须是YYYYMMDD")
        private String ruleDateStart;

        @NotBlank(message = "ruleDateEnd不可为空")
        @ApiModelProperty(value = "结束日期[YYYYMMDD]", required = true)
        @Pattern(regexp = WorkCalendarConstant.DATE_REG_YYYYMMDD, message = "时间格式必须是YYYYMMDD")
        private String ruleDateEnd;

        @ApiModelProperty(value = "规则生效时间点[HHMMSS]")
        @Pattern(regexp = WorkCalendarConstant.DATE_REG_HHMMSS, message = "时间格式必须是HHMMSS")
        private String ruleTime;

        @ApiModelProperty(value = "规则生效时间")
        private Set<String> value;

        @ApiModelProperty(hidden = true)
        private String ruleFlag = "0"; // 0-解析规则；1-不解析规则

    }

}