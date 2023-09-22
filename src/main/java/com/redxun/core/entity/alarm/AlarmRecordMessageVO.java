package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(value = "报警记录消息dto")
@Data
public class AlarmRecordMessageVO {

    @ApiModelProperty(value="项目id")
    private String projectId;

    @ApiModelProperty(value = "集团编号")
    private String groupCode;

    @ApiModelProperty(value = "报警类型id")
    private String itemId;

    @ApiModelProperty(value = "报警类型编号")
    private String itemCode;

    @ApiModelProperty(value = "对象id")
    private String objId;

    @ApiModelProperty(value = "报警记录状态")
    private Integer state;

    @ApiModelProperty(value = "报警类型编号")
    private String alarmId;
}
