package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.entity.dto.PointActionDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

@Data
@ApiModel
public class AddPlanDetailParam implements Serializable {

    @ApiModelProperty(value = "相对-0；绝对-1")
    @NotNull(message = "请选择时间类型")
    private Integer timeType;

    @ApiModelProperty(value = "相对时间：0-日出时间;1-日落时间;2-开店时间;3-商业闭店时间;4-娱乐闭店时间.")
    private Integer relativeTime;

    @ApiModelProperty(value = "绝对时间：HHmmss")
    private String absoluteTime;

    @ApiModelProperty(value = "只能填整数,如果是绝对时间则为空，相对时间为非空")
    private Integer offset;

    @ApiModelProperty(value = "排序使用")
    private Integer detailOrder;

    @ApiModelProperty(value = "放信息点动作：[{\"信息点名称\":\"\",\"信息点code\":\"\",\"信息点值\":\"\"}],每增加一个信息点，数组长度加一")
    private List<PointActionDTO> actions;

    private String projectId;

    private String name;

    private String modelId;

    private String ibmsSceneCode;

    private String ibmsClassCode;

    private String logicalGroupingId;

}