/**
 * <pre>
 *
 * 描述：集团-项目关联表实体类定义
 * 表:w_group_project_relation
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
import com.redxun.common.base.entity.BaseEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_group_project_relation")
public class GroupProjectRelation implements BaseEntity<Long> {

    @JsonCreator
    public GroupProjectRelation() {
    }

    //主键，自增
    @TableId(value = "ID_", type = IdType.INPUT)
    private Long id;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //备注
    @TableField(value = "REMARK_")
    private String remark;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //状态
    @TableField(value = "DELETED_")
    private Integer deleted;


    @Override
    public Long getPkId() {
        return id;
    }

    @Override
    public void setPkId(Long pkId) {
        this.id = pkId;
    }

}