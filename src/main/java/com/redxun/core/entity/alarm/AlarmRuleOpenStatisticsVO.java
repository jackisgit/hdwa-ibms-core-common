package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @description: 报警规则隔离数量统计dto
 **/
@Data
public class AlarmRuleOpenStatisticsVO {

    @ApiModelProperty(value = "总的规则数量")
    private Integer sumRuleNum;

    @ApiModelProperty(value = "隔离的规则数量")
    private Integer openedNum;

    @ApiModelProperty(value = "未隔离的规则数量")
    private Integer noOpenNum;

    @ApiModelProperty(value = "未自动转工单的规则数量")
    private Integer noAuto2WorkOrderNum;

    @ApiModelProperty(value = "自动转工单的规则数量")
    private Integer auto2WorkOrderNum;

}
