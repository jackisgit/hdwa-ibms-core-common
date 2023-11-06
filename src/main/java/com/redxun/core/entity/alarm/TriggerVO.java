package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(value = "规则条件对象")
@Data
public class TriggerVO {

    /**
     * 信息点ID
     */
    @ApiModelProperty(value = "信息点ID")
    private String id;

    /**
     * 向上的阈值
     */
    @ApiModelProperty(value = "向上的阈值")
    private String top;
    /**
     * 数据类型，type:    1:区间    2:下拉
     */
    @ApiModelProperty(value = "type:    1:区间    2:下拉")
    private Integer type;
    /**
     * 单位
     */
    @ApiModelProperty(value = "单位")
    private String unit;
    /**
     * 向下的阈值
     */
    @ApiModelProperty(value = "向下的阈值")
    private String floor;
    /**
     * 是否取反
     */
    @ApiModelProperty(value = "是否取反")
    private boolean negate;
    /**
     * 信息点
     */
    @ApiModelProperty(value = "信息点")
    private String infoCode;

    /**
     * 信息点 条件描述
     */
    @ApiModelProperty(value = "信息点")
    private String infoCodeDesc;
    /**
     * 向上的单位
     */
    @ApiModelProperty(value = "向上的单位")
    private String topOperator;
    /**
     * 信息点名称
     */
    @ApiModelProperty(value = "信息点名称")
    private String infoCodeName;
    /**
     * 向下的单位
     */
    @ApiModelProperty(value = "向下的单位")
    private String floorOperator;
    /**
     * 固定值
     */
    @ApiModelProperty(value = "固定值")
    private String value;
    /**
     * 固定值名称
     */
    @ApiModelProperty(value = "固定值名称")
    private String valueName;

    @ApiModelProperty(value = "是否是信息点 true是 false不是")
    private Boolean whetherInfoCode;

    @ApiModelProperty(value = "区间的类型")
    private String intervalType ;

    @ApiModelProperty("信息点的运算-专用于是信息点的情况")
    private List<InfoCodeOperator> operatorList;

    @Data
    @ApiModel(value = "信息点的运算类")
    public static class InfoCodeOperator{

        @ApiModelProperty("运算符")
        private String operator;

        @ApiModelProperty("信息点")
        private String infoCode;
    }
}