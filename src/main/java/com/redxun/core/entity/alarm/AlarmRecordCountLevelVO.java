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
    private Long historyCount;

    @ApiModelProperty(value = "严重报警的统计项")
    private Integer severeCount;

    @ApiModelProperty(value = "严重报警的统计项")
    private Integer heavierCount;

    @ApiModelProperty(value = "严重报警的统计项")
    private Integer slightCount;
}
