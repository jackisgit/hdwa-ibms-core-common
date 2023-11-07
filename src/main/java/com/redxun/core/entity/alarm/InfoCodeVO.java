package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@ApiModel(value = "信息点对象")
public class InfoCodeVO {

	/**
     * 信息点
     */
    @ApiModelProperty(value = "信息点")
    private String infoCode;
    /**
     * 表号id
     */
    @ApiModelProperty(value = "表号id")
    private String meterId;
    /**
     * 功能id
     */
    @ApiModelProperty(value = "功能id")
    private String funcId;
    
}
