
/**
 * <pre>
 *
 * 描述：自动控制日程表实体类定义
 * 表:w_plan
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

import java.util.UUID;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_plan")
public class Plan extends BaseExtEntity<String> {

    @JsonCreator
    public Plan() {
    }

    //日程id
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id = UUID.randomUUID().toString().replace("-", "");

    //日程名称
    @TableField(value = "NAME_")
    private String name;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //模式表id
    @TableField(value = "MODEL_ID_")
    private String modelId;

    //设备类型id和信息点组成的唯一标识,如ACATAH&InstallType=1
    @TableField(value = "EQUIP_TYPE_")
    private String equipType;

    //ibms场景编码
    @TableField(value = "IBMS_SCENE_CODE_")
    private String ibmsSceneCode;

    //ibms设备类型编码
    @TableField(value = "IBMS_CLASS_CODE_")
    private String ibmsClassCode;

    //日程描述
    @TableField(value = "PLAN_DESC_")
    private String planDesc;

    //日程说明
    @TableField(value = "PLAN_EXPLAIN_")
    private String planExplain;

    //日程顺序
    @TableField(value = "PLAN_ORDER_")
    private Integer planOrder;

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
        this.id = pkId;
    }

}