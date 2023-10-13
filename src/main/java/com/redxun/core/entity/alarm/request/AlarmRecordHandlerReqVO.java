package com.redxun.core.entity.alarm.request;

import com.redxun.core.entity.alarm.AlarmRecordCommentVO;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * 报警记录修改
 */
@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AlarmRecordHandlerReqVO {

    @ApiModelProperty(name = "userId", value = "用户id", required = true)
    private String userId;
    
    @ApiModelProperty(name = "appId", value = "应用id", required = true)
    private String appId;
	
    @ApiModelProperty(value = "集团编码")
    private String groupCode;
    
    @ApiModelProperty(value = "项目ID")
    private String projectId;
    
    /**
     * 报警记录ID
     */
    @ApiModelProperty(value = "报警记录id")
    private String id;
    
    /**
     * 报警性质
     */
    @ApiModelProperty(value = "报警性质")
    private Integer nature;
    
    /**
     * 处理方式
     */
    @ApiModelProperty(value = "处理方式")
    private Integer treatMode;
    
    /** 历史接口兼容字段，后续不再使用 */
    private String alarmDescribe;
    
    /** 补充说明 */
    @ApiModelProperty(value = "补充说明")
    private String supplement;
    
    /** 批注，实际参数与 AlarmRecordCommentDto 实体类保持一致 */
    @ApiModelProperty(value = "批注")
    private AlarmRecordCommentVO comment;
    
}
