package com.redxun.core.entity.alarm.request;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

@ApiModel(value = "报警记录分页dto")
@Data
public class AlarmRecordCountReqVO {
    /**
     * 项目id
     */
    @ApiModelProperty(value = "项目id",required = true)
    @NotBlank(message = "projectId不能为空")
    private String projectId;
    /**
     * 集团编号
     */
    @ApiModelProperty(value = "集团编号",required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;
    
    private String ibmsSceneCode;
    
    private String ibmsClassCode;
    
    /** 类型id */
    private String itemId;
    
    /** 报警类型分组编码 */
    private String itemGroupCode;
    
    /** 报警来源 */
	private Integer alarmSource;
    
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
     * 关键字 报警名称，描述
     */
    @ApiModelProperty(value = "关键字 报警名称，描述,设备名称，设备编号")
    private String keyWord;

    /**
     * 开始时间
     */
    @ApiModelProperty(value = "开始时间：yyyyMMddHHmmss")
    private String startTime;
    /**
     * 结束时间
     */
    @ApiModelProperty(value = "结束时间：yyyyMMddHHmmss")
    private String endTime;

    /**
     * 报警对象ID
     */
    @ApiModelProperty(value = "报警对象ID")
    private String objId;
    
    /** 0 实体报警  1，历史报警 */
    @ApiModelProperty(value = "0 实时报警  1，历史报警")
    private Integer dealType;

    /**
     * 报警分区
     */
    @ApiModelProperty(value = "运行报警0 设备报警1")
    private Integer classStatus;

    /**
     * 排序规则
     */
    @ApiModelProperty(value = "排序规则")
    private List<OrderItem> orders;

}
