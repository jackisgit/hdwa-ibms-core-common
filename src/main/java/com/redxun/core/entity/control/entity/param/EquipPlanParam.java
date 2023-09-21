package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * <p>
 * 设备日程查询参数
 * </p>
 *
 * @author chenxin
 * @since 2023/7/24
 */
@ApiModel
@Data
public class EquipPlanParam extends BaseParam {

    @ApiModelProperty(value = "集团编码", position = 1, required = true)
    @NotBlank(message = "groupCode 不允许为空")
    private String groupCode;

    @ApiModelProperty(value = "模式id", required = true)
    private String modelId;

    @ApiModelProperty(value = "设备类型", required = true)
    private String equipType;

    @ApiModelProperty(value = "日程id")
    private String planId;

    @ApiModelProperty(value = "日程详情id")
    private String planDetailId;

    @ApiModelProperty(value = "逻辑编组id")
    private String groupId;

    @ApiModelProperty(value = "分组类型")
    private String groupType;

    @ApiModelProperty(value = "一级编组")
    private String firstGroupCode;

    @ApiModelProperty(value = "tabId")
    private String tabId;

    @ApiModelProperty(value = "ibmsSceneCode")
    @NotBlank(message = "ibmsSceneCode 不能为空")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "ibmsClassCode")
    @NotBlank(message = "ibmsClassCode不能为空")
    private String ibmsClassCode;

    @ApiModelProperty(value = "楼层id")
    private String floorId;

    @ApiModelProperty(value = "关键字")
    private String keyWord;

    @ApiModelProperty(value = "页码")
    private Integer page;

    @ApiModelProperty(value = "每页大小")
    private Integer size;

}