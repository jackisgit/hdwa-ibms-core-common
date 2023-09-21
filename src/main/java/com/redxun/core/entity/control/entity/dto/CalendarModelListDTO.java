package com.redxun.core.entity.control.entity.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 系统日历绑定模式dto
 * </p>
 *
 * @author chenxin
 * @since 2023/8/7
 */
@Data
@ApiModel(value = "系统日历绑定模式dto")
public class CalendarModelListDTO implements Serializable {

    @ApiModelProperty("日期")
    private String date;

    @ApiModelProperty("日历模式")
    private List<CalendarModelDTO> controlModel = new ArrayList<>();

}