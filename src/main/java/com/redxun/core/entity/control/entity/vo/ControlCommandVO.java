package com.redxun.core.entity.control.entity.vo;

import com.redxun.core.entity.control.entity.dto.PointActionDTO;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 控制指令vo
 * </p>
 *
 * @author chenxin
 * @since 2023/8/10
 */
@Data
public class ControlCommandVO implements Serializable {

    private String modelId;

    private String planName;

    private String ibmsSceneCode;

    private String ibmsClassCode;

    private Integer timeType;

    private Integer relativeTime;

    private String absoluteTime;

    private Integer offset;

    private List<PointActionDTO> pointAction;

    private String equipId;


    private String secondLogicalId;

    private String logicalGroupingName;

    public ControlCommandVO() {
    }

    public ControlCommandVO(ControlCommandVO commandVo) {
        this.modelId = commandVo.getModelId();
        this.planName = commandVo.getPlanName();
        this.ibmsSceneCode = commandVo.getIbmsSceneCode();
        this.ibmsClassCode = commandVo.getIbmsClassCode();
        this.timeType = commandVo.getTimeType();
        this.relativeTime = commandVo.getRelativeTime();
        this.absoluteTime = commandVo.getAbsoluteTime();
        this.offset = commandVo.getOffset();
        this.pointAction = commandVo.getPointAction();
        this.equipId = commandVo.getEquipId();
        this.secondLogicalId = commandVo.getSecondLogicalId();
        this.logicalGroupingName = commandVo.getLogicalGroupingName();
    }

}