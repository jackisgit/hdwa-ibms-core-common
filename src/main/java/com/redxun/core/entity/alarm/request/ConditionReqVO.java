package com.redxun.core.entity.alarm.request;

import com.alibaba.excel.annotation.ExcelProperty;
import com.redxun.core.entity.alarm.ConditionVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class ConditionReqVO {
    /**
     * itemId
     */
    @ApiModelProperty(value = "报警类型主键")
    private String id;
    /**
     * 规则条件
     */
    @ApiModelProperty(value = "报警类型规则条件")
    private ConditionVO condition;
    /**
     * 报警级别
     */
    @ApiModelProperty(value = "报警级别")
    private String level;
    /**
     * 是否重点关注 0:不重点关注 1:重点关注
     */
    @ApiModelProperty(value = "是否重点关注 0:不重点关注 1:重点关注")
    private Integer concern;
    /**
     * 是否自定义
     */
    @ApiModelProperty(value = "是否自定义")
    private String userDefined;

    /**
     * 项目id
     */
    @ExcelProperty(index = 0)
    @ApiModelProperty(value = "项目id",required = true)
    @NotBlank(message = "projectId不能为空")
    private String projectId;
    /**
     * 用户id
     */
    @NotBlank(message = "userId不能为空")
    private String userId;

    /**
     * 用户名
     */
    @ApiModelProperty(value = "用户名",required = true)
    private String userName;

    /**
     * 集团编号
     */
    @ApiModelProperty(value = "集团编号",required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;
}