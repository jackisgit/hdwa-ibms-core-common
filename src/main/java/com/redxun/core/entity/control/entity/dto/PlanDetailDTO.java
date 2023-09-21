package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class PlanDetailDTO {
    @ApiModelProperty(value = "详情id")
    private String id;

    @ApiModelProperty(value = "模式id")
    private String modelId;

    @ApiModelProperty(value = "项目id")
    private String projectId;

    @ApiModelProperty(value = "设备类型id")
    private String equipType;

    @ApiModelProperty(value = "场景码")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "ibms类型编码")
    private String ibmsClassCode;

    @ApiModelProperty(value = "详情名称")
    private String name;

    @ApiModelProperty(value = "相对-0；绝对-1")
    private Integer timeType;

    @ApiModelProperty(value = "绝对时间：HHmmss")
    private String absoluteTime;

    @ApiModelProperty(value = "相对时间：0-日出时间;1-日落时间;2-开店时间;3-商业闭店时间;4-娱乐闭店时间.")
    private Integer relativeTime;

    @ApiModelProperty(value = "具体时间：yyyyMMddHHmmss(时分秒)")
    private String actualDateTime;

    @ApiModelProperty(value = "日历所在日期，因为偏移量的存在，日期可能不在日历当天：yyyyMMdd")
    private String actualDate;

    @ApiModelProperty(value = "只能填整数,如果是绝对时间则为空，相对时间为非空")
    private Integer offset;

    @ApiModelProperty(value = "动作描述")
    private String actionDesc;

    @ApiModelProperty(value = "放信息点动作：[{\"信息点名称\":\"\",\"信息点code\":\"\",\"信息点值\":\"\"}],每增加一个信息点，数组长度加一")
    private List<PointActionDTO> actions;

    @ApiModelProperty(value = "排序使用")
    private Integer detailOrder;

    /**
     * 添加一个一级编组字段
     */
    @ApiModelProperty(value = "一级编组")
    private String logicalGroupingId;

}