package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 报警记录统计
 */
@ApiModel(value = "报警记录统计")
@Data
public class AlarmRecordstatisticsVO {

    @ApiModelProperty(value = "对象类型编码")
    private Long historyCount;

    @ApiModelProperty(value = "未处理的统计项")
    private Integer untreatedCount;

    @ApiModelProperty(value = "处理中的统计项")
    private Integer processingCount;

    @ApiModelProperty(value = "已恢复的统计项")
    private Integer restoredCount;
}