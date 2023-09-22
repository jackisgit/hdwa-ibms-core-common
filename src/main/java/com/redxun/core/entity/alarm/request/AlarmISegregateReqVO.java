package com.redxun.core.entity.alarm.request;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import java.util.Set;

/**
 * 报警隔离
 */
@Getter
@Setter
@ApiModel
@ToString(callSuper = true)
public class AlarmISegregateReqVO {
	
    @ApiModelProperty(value = "报警对象类范围所需的一级编码")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "报警对象类范围所需的二级编码")
    private String ibmsClassCode;
    
    @NotBlank(message = "报警类型ID，不可为空")
    @ApiModelProperty(value = "报警类型ID")
    private String itemId;
    
    @ApiModelProperty(value = "报警对象的ID集合")
    private Set<String> objIds;
    
    //@NotBlank(message = "隔离开始时间，不可为空")
    @ApiModelProperty(value = "隔离开始时间")
    private String startTime;
    
    //@NotBlank(message = "隔离结束时间，不可为空")
    @ApiModelProperty(value = "隔离结束时间")
    private String endTime;
    
    @NotBlank(message = "隔离性，不可为空")
    @ApiModelProperty(value = "隔离性，0-隔离，1-未隔离")
    private String open;
    
    //@NotBlank(message = "隔离原因，不可为空")
    @ApiModelProperty(value = "隔离原因")
    private String remark;
    
    /** 报警性质 */
    @ApiModelProperty(value = "报警性质")
    private Integer nature;
    
    @ApiModelProperty(value = "是否级联更新报警记录，置为已恢复、处理完成的状态，默认false")
    private boolean updateRecord = false;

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
    @ExcelProperty(index = 1)
    @ApiModelProperty(value = "用户id",required = true)
    @NotBlank(message = "userId不能为空")
    private String userId;

    /**
     * 用户id
     */
    @ExcelIgnore
    @ApiModelProperty(value = "用户名",required = true)
    private String userName;

    /**
     * 集团编号
     */
    @ExcelProperty(index = 2)
    @ApiModelProperty(value = "集团编号",required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;
}