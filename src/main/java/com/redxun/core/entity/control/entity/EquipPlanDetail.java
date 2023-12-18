
/**
 * <pre>
 *
 * 描述：设备执行计划表详细表实体类定义
 * 表:w_equip_plan_detail
 * 作者：chenxin
 * 邮箱:
 * 日期:2023-07-28 13:59:53
 * 版权：万达
 * </pre>
 */
package com.redxun.core.entity.control.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.redxun.common.base.entity.BaseExtEntity;
import com.redxun.core.entity.control.entity.dto.PointActionDTO;
import com.redxun.core.entity.control.handler.PointActionTypeHandler;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.apache.ibatis.type.JdbcType;

import java.util.List;
import java.util.UUID;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_equip_plan_detail", autoResultMap = true)
public class EquipPlanDetail extends BaseExtEntity<String> {

    @JsonCreator
    public EquipPlanDetail() {
    }

    //id
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id = UUID.randomUUID().toString().replace("-", "");

    //项目标识
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //模式表id
    @TableField(value = "MODEL_ID_")
    private String modelId;

    //设备id
    @TableField(value = "EQUIP_ID_")
    private String equipId;

    //日程详情表id
    @TableField(value = "PLAN_DETAIL_ID_")
    private String planDetailId;

    //点位动作
    @TableField(value = "POINT_ACTION_", jdbcType = JdbcType.VARCHAR, typeHandler = PointActionTypeHandler.class)
    private List<PointActionDTO> pointAction;

    //有效状态
    @TableField(value = "VALID_")
    private Integer valid;

    //二级编组id
    @TableField(value = "SECOND_LOGICAL_ID_")
    private String secondLogicalId;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //状态
    @TableField(value = "DELETED_")
    private Integer deleted;


    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id = pkId;
    }

}