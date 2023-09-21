package com.redxun.core.entity.control.entity.dto;

import lombok.Data;

import java.util.List;

/**
 * <p>
 * 日程操作日志
 * </p>
 *
 * @author chenxin
 * @since 2023/7/27
 */
@Data
public class PlanOperatorLogDTO {

    private String userId;

    private Integer tabId;

    private String groupCode;

    private String modelName;

    private List<PlanDetailDTO> detailDTOList;

}