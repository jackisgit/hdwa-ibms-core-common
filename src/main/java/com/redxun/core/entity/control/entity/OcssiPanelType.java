
/**
 * <pre>
 *
 * 描述：开闭店自检前端组件模块类型表实体类定义
 * 表:w_ocssi_panel_type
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


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_ocssi_panel_type")
public class OcssiPanelType extends BaseExtEntity<String> {

    @JsonCreator
    public OcssiPanelType() {
    }

    //主键
    @TableId(value = "ID_",type = IdType.INPUT)
	private String id;

    //类型名称
    @TableField(value = "TYPE_NAME_")
    private String typeName;

    //类型编码
    @TableField(value = "TYPE_CODE_")
    private String typeCode;

    //创建时间 格式为yyyyMMddHHmmss
    @TableField(value = "CREATION_TIME_")
    private String creationTime;

    //创建人账号id
    @TableField(value = "CREATOR_")
    private String creator;

    //最后更新时间 格式为yyyyMMddHHmmss
    @TableField(value = "MODIFIED_TIME_")
    private String modifiedTime;

    //最后更新账号id
    @TableField(value = "MODIFIER_")
    private String modifier;

    //0-无效,1-有效
    @TableField(value = "VALID_")
    private Integer valid;

    //表格类型
    @TableField(value = "TABLE_TYPE_")
    private Integer tableType;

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