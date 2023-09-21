package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel
@Data
public class PatchSetCalendarModelParam extends BaseParam {

    @ApiModelProperty(value = "模式关系")
    private List<CalendarModel> calendarModelList;

    @ApiModelProperty(value = "用户ID")
    private String userId;

    @Data
    public static class CalendarModel {
        @ApiModelProperty(value = "日期")
        private String date;

        @ApiModelProperty(value = "模式关系详情")
        private List<CalendarModelDetail> calendarModelDetailList;
    }

    @Data
    public static class CalendarModelDetail {
        @ApiModelProperty(value = "标签id")
        private Integer tabId;

        @ApiModelProperty(value = "模式id")
        private String modelId;
    }
}
