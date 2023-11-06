package com.redxun.core.entity.alarm.request;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;
import java.util.Set;

@Getter
@Setter
@ToString(callSuper = true)
public class AlarmRecordArchiveReqVO {

	@ApiModelProperty(value = "报警ID集合")
	private Set<String> alarmIds;

	@ApiModelProperty(value = "对象ID集合")
	private Set<String> objIds;
	
	@ApiModelProperty(value = "报警级别")
	private String level;
	
	@ApiModelProperty(value = "报警类型")
	private String itemGroupCode;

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