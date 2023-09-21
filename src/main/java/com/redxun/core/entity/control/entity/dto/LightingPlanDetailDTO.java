package com.redxun.core.entity.control.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class LightingPlanDetailDTO {

    //楼层名称
    private String floorName;

    //二级编组id
    private String secondLogicalId;

    //逻辑编组名称
    private String logicalGroupingName;

    //类型
    private String groupType;

    //日程明细列表
    private List<LightingDetailListDTO> lightingDetails;

}