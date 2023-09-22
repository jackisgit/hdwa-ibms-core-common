package com.redxun.core.entity.alarm.request;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@ToString(callSuper = true)
@ApiModel(value = "历史报警记录查询入参对象")
public class AlarmRecordHistoryPageParamReqVO {
    /**
     * 每页条数
     */
    @ApiModelProperty(value = "每页条数")
    @Builder.Default
    private Integer size = 10;

    /**
     * 当前页数
     */
    @ApiModelProperty(value = "当前页数")
    @Builder.Default
    private Integer current = 1;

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
     * 是否重点关注 0:不重点关注 1:重点关注
     */
    @ApiModelProperty(value = "是否重点关注 0:不重点关注 1:重点关注")
    private Integer concern;

    /**
     * 报警级别
     */
    @ApiModelProperty(value = "报警级别(1-严重，2-较重，3-一般)")
    private String level;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id", required = true)
    @NotBlank(message = "userId不能为空")
    private String userId;

    /**
     * 集团编号
     */
    @ApiModelProperty(value = "集团编号", required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;

    /**
     * 项目id
     */
    @ApiModelProperty(value = "项目id", required = true)
    @NotBlank(message = "projectId不能为空")
    private String projectId;

    /**
     * 0 实体报警  1，历史报警
     */
    @ApiModelProperty(value = "0-实时报警  1-历史报警")
    private Integer dealType = 0;

    /**
     * 关键字 报警名称，描述
     */
    @ApiModelProperty(value = "关键字 报警名称，描述,设备名称，设备编号")
    private String keyWord;

    /**
     * 报警类型(1:运行报警，2:设备报警)
     */
    @ApiModelProperty(value = "报警类型(1:运行报警，2:设备报警)")
    private Integer type;
}