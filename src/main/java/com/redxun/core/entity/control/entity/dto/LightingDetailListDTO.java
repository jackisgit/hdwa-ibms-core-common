package com.redxun.core.entity.control.entity.dto;

import lombok.Data;

@Data
public class LightingDetailListDTO {

    //明细id
    private String planDetailId;

    //开关状态
    private Integer value;

    //列表title名称
    private String name;

}