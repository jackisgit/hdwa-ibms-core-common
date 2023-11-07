package com.redxun.core.entity.alarm.request;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.redxun.core.entity.alarm.ConditionVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@ApiModel(value = "报警定义修改")
@Data
public class AlarmDefineUpdateReqVO {
    /**
     * configId
     */
    @ApiModelProperty(value = "报警定义id")
    private String id;
    /**
     * 规则条件
     */
    @ApiModelProperty(value = "规则条件")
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
     * 屏蔽状态（0：不屏蔽，1：屏蔽）
     */
    @ApiModelProperty(value = "屏蔽状态（0：不屏蔽，1：屏蔽）")
    private Integer open;
    /**
     * 是否自定义
     */
    @ApiModelProperty(value = "是否自定义")
    private String userDefined;

    @ApiModelProperty(value = "是否级联更新报警记录，置为已恢复、处理完成的状态，默认false")
    private boolean updateRecord = false;

    /**
     * 项目id
     */
    @ExcelProperty(index = 0)
    @ApiModelProperty(value = "项目id", required = true)
    @NotBlank(message = "projectId不能为空")
    private String projectId;
    /**
     * 用户id
     */
    @ExcelProperty(index = 1)
    @ApiModelProperty(value = "用户id", required = true)
    @NotBlank(message = "userId不能为空")
    private String userId;

    /**
     * 用户id
     */
    @ExcelIgnore
    @ApiModelProperty(value = "用户名", required = true)
    private String userName;

    /**
     * 集团编号
     */
    @ExcelProperty(index = 2)
    @ApiModelProperty(value = "集团编号", required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;
}