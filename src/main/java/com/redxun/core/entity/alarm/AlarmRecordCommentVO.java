package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

/**
 * 报警记录批注处理表
 */
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "报警记录批注处理表")
public class AlarmRecordCommentVO {

    @ApiModelProperty(value = "批注日期, yyyy.MM.dd HH:mm:ss")
    private String commentTime;

    @ApiModelProperty("批注人ID")
    private String userId;
    
    @ApiModelProperty("批注人")
    private String name;

    @ApiModelProperty("批注内容")
    private String content;
}