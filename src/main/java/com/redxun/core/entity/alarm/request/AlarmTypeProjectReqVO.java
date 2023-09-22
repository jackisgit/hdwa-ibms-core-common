package com.redxun.core.entity.alarm.request;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 报警类型项目维护表
 */
@Data
public class AlarmTypeProjectReqVO {

    @ApiModelProperty(value = "id")
    private String id;

    @ApiModelProperty(value = "集团编码")
    private String groupCode;

    @ApiModelProperty(value = "项目ID")
    private String projectId;

    @ApiModelProperty(value = "报警类型分组编码")
    private String categoryGroupCode;

    @ApiModelProperty(value = "报警类型分组名称")
    private String categoryGroupName;

    @ApiModelProperty(value = "创建时间（yyyy-MM-dd HH:mm:ss）")
    private String createTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "更新时间（yyyy-MM-dd HH:mm:ss）")
    private String updateTime;

    @ApiModelProperty(value = "更新人")
    private String updateUser;

    @ApiModelProperty(value = "顺序")
    private Integer sequence;

    @ApiModelProperty(value = "是否有效（0：无效 1：有效）")
    private Integer valid;

    @ApiModelProperty(value = "平台报警类型库的版本号")
    private Integer versionNum;
}