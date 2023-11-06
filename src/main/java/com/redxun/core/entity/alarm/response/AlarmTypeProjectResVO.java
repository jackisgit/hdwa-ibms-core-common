package com.redxun.core.entity.alarm.response;

import com.redxun.core.entity.alarm.entity.AlarmTypeProject;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 项目报警类型返回结果对象
 **/
@Data
public class AlarmTypeProjectResVO extends AlarmTypeProject {

    @ApiModelProperty(value = "是否勾选（true：是 false：否）")
    private Boolean checked;

    @ApiModelProperty(value = "平台是否存在（true：存在 false：不存在）")
    private Boolean platformExist;
}