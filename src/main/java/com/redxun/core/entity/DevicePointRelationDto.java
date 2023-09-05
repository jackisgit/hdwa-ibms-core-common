package com.redxun.core.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 设备点位关联表
 */
@Data
public class DevicePointRelationDto {
    /**
     * 主键id
     */
    @ApiModelProperty(value = "主键id")
    private Long logicalGroupingId;

    /**
     * 子系统名称
     */
    @ApiModelProperty(value = "子系统名称")
    private String subsystemName;

    /**
     * 子系统编码
     */
    @ApiModelProperty(value = "子系统编码")
    private String subsystemCode;

    /**
     * 设备类型名称
     */
    @ApiModelProperty(value = "设备类型名称")
    private String deviceTypeName;

    /**
     * 设备类型编码
     */
    @ApiModelProperty(value = "设备类型编码")
    private String deviceTypeCode;

    /**
     * 点位名称
     */
    @ApiModelProperty(value = "点位名称")
    private String pointName;

    /**
     * 点位编码(信科)
     */
    @ApiModelProperty(value = "点位编码(信科)")
    private String pointCodeXk;

    /**
     * 类型
     */
    @ApiModelProperty(value = "类型")
    private String type;

    /**
     * 物理单位
     */
    @TableField(value = "unit")
    @ApiModelProperty(value = "物理单位")
    private String unit;

    /**
     * 字典值
     */
    @ApiModelProperty(value = "字典值")
    private String dictValue;

    @TableField(value = "required_type")
    private String requiredType;

    /**
     * 点位编码(慧云)
     */
    @ApiModelProperty(value = "点位编码(慧云)")
    private String pointCodeHy;

    /**
     * 设备编码
     */
    @ApiModelProperty(value = "设备编码")
    private String deviceCodeHy;

}