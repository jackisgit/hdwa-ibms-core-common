package com.redxun.core.entity.control.entity.dto;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "设备类型信息返回结果参数")
public class EquipTypeInfoDTO {
    @ApiModelProperty("信息点id")
    private Long id;

    @ApiModelProperty("信息点code")
    private String infoCode;

    @ApiModelProperty("信息点名称")
    private String infoName;

    @ApiModelProperty("项目id")
    private String projectId;

    @ApiModelProperty("标记是否为自控虚点")
    private Integer isVirtual;

    @ApiModelProperty("是否展示(0:否 1:是)")
    private Integer isShow;

    @ApiModelProperty("设备类型id")
    private String equipTypeId;

    @ApiModelProperty("ibmsSceneCode")
    private String ibmsSceneCode;

    @ApiModelProperty("ibmsClassCode")
    private String ibmsClassCode;

    @ApiModelProperty("信息点详情")
    @JSONField(jsonDirect = true)
    private JSONObject detail;

}