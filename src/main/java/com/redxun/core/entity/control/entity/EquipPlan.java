
/**
 * <pre>
 *
 * 描述：设备执行计划表实体类定义
 * 表:w_equip_plan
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
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_equip_plan")
public class EquipPlan extends BaseExtEntity<String> {

    @JsonCreator
    public EquipPlan() {
    }

    //设备日程关联标识
    @TableId(value = "ID_",type = IdType.INPUT)
	private String id = UUID.randomUUID().toString().replace("-", "");

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //模式表id
    @TableField(value = "MODEL_ID_")
    private String modelId;

    //日程id
    @TableField(value = "PLAN_ID_")
    private String planId;

    //设备id
    @TableField(value = "EQUIP_ID_")
    private String equipId;

    //有效状态
    @TableField(value = "VALID_")
    private Integer valid;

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
        this.id=pkId;
    }

}