package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 报警记录统计
 */
@ApiModel(value = "报警记录统计")
@Data
public class AlarmRecordCountLevelVO {

    @ApiModelProperty(value = "历史报警总数")
    private Integer historyCount = 0;

    @ApiModelProperty(value = "严重报警的统计项")
    private Integer severeCount = 0;

    @ApiModelProperty(value = "较重报警的统计项")
    private Integer heavierCount = 0;

    @ApiModelProperty(value = "一般报警的统计项")
    private Integer slightCount = 0;
}
