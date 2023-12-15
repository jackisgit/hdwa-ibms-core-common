
/**
 * <pre>
 *
 * 描述：对象组与数据字典对象关系表实体类定义
 * 表:w_logical_object
 * 作者：chenxin
 * 邮箱:
 * 日期:2023-07-20 11:09:33
 * 版权：万达
 * </pre>
 */
package com.redxun.core.entity.control.entity;

import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.FastjsonTypeHandler;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.redxun.common.base.entity.BaseExtEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.apache.ibatis.type.JdbcType;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_logical_objectinfo")
public class LogicalObject extends BaseExtEntity<String> {

    @JsonCreator
    public LogicalObject() {
    }

    //主键id
    @TableId(value = "id_", type = IdType.INPUT)
    private String id;

    //集团编码
    @TableField(value = "group_code_")
    private String groupCode;

    //项目Id
    @TableField(value = "project_id_")
    private String projectId;

    //分组id
    @TableField(value = "logical_grouping_id_")
    private String logicalGroupingId;

    //对象id
    @TableField(value = "obj_id_")
    private String objId;

    //对象类型（building、equipment、component、floor、shaft、space、system）
    @TableField(value = "obj_type_")
    private String objType;

    //对象名称
    @TableField(value = "obj_name_")
    private String objName;

    //扩展字段
    @TableField(value = "group_extra_", jdbcType = JdbcType.VARCHAR, typeHandler = FastjsonTypeHandler.class)
    private JSONObject groupExtra;

    //有效状态(1-有效；0-无效)
    @TableField(value = "valid_")
    private Integer valid;

    //对象名称
    @TableField(value = "local_id_")
    private String localId;

//    //父ID
//    @TableField(value = "PARENT_ID_")
//    private String parentId;
//
//    //状态
//    @TableField(value = "DELETED_")
//    private Integer deleted;

    //楼层id
    @TableField(value = "floor_id_")
    private String floorId;

    //楼层名称
    @TableField(value = "floor_name_")
    private String floorName;

    //楼层序列号
    @TableField(value = "floor_sequence_id_")
    private String floorSequenceId;

    //空间id
    @TableField(value = "space_id_")
    private String spaceId;

    //空间名称
    @TableField(value = "space_name_")
    private String spaceName;

    //建筑id
    @TableField(value = "build_id_")
    private String buildId;

    //建筑名称
    @TableField(value = "build_name_")
    private String buildName;


    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id = pkId;
    }

}