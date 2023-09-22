package com.redxun.core.entity.alarm.request;

import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import java.util.List;

@Getter
@Setter
@ToString
public class FmWorkOrderReqVO {

	private String userId = "systemId";

    /** 产品模块编码 */
    private String ibmsSceneCode;
    
    /** 设备类编码 */
    private String ibmsClassCode;
    
	@ApiModelProperty(value = "集团编码")
	private String groupCode;
	
	@ApiModelProperty(value = "项目ID")
	@NotBlank(message = "项目ID，不能为空")
	private String projectId;
	
	@ApiModelProperty(value = "报警记录ID，当其存在时，orderIds参数失效")
	private String alarmId;
	
	@ApiModelProperty(value = "对象ID")
	@NotBlank(message = "对象ID，不能为空")
	private String objId;
	
	@ApiModelProperty(value = "工单状态")
	private String orderState;

	@ApiModelProperty(value = "工单类型")
	private String orderType;
	
	@ApiModelProperty(value = "开始时间，yyyyMMddHHmmss")
	@NotBlank(message = "开始时间不能为空")
	private String startTimeStr;
	
	@ApiModelProperty(value = "结束时间，yyyyMMddHHmmss")
	@NotBlank(message = "结束时间不能为空")
	private String endTimeStr;
	
	@ApiModelProperty(value = "工单ID集合，yyyyMMddHHmmss")
	private List<String> orderIds;
	
	@ApiModelProperty(value = "分页页码")
	@Min(value = 1, message = "分页页码，不能小于1")
	private Integer page;
	
	@ApiModelProperty(value = "分页大小")
	@Min(value = 1, message = "分页大小，不能小于1")
	private Integer pageSize;
}