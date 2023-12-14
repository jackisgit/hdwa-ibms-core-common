
/**
 * <pre>
 *
 * 描述：开闭店自检前端组件显示控制表实体类定义
 * 表:w_ocssi_panel_ctrl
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
@TableName(value = "w_ocssi_panel_ctrl")
public class OcssiPanelCtrl extends BaseExtEntity<String> {

    @JsonCreator
    public OcssiPanelCtrl() {
    }

    //主键
    @TableId(value = "ID_",type = IdType.INPUT)
	private String id;

    //面板名称（10个字符以内）
    @TableField(value = "PANEL_NAME_")
    private String panelName;

    //排序
    @TableField(value = "SORT_NUM_")
    private Integer sortNum;

    //是否显示（0：否 1：是）
    @TableField(value = "SHOW_STATUS_")
    private Integer showStatus;

    //布局ID
    @TableField(value = "LAYOUT_ID_")
    private String layoutId;

    //模块类型id
    @TableField(value = "TYPE_ID_")
    private String typeId;

    //0-无效,1-有效
    @TableField(value = "VALID_")
    private Integer valid;

    //创建时间 格式为yyyyMMddHHmmss
    @TableField(value = "CREATION_TIME_")
    private String creationTime;

    //创建人账号id
    @TableField(value = "CREATOR_")
    private String creator;

    //更新时间 格式为yyyyMMddHHmmss
    @TableField(value = "MODIFIED_TIME_")
    private String modifiedTime;

    //最后更新账号id
    @TableField(value = "MODIFIER_")
    private String modifier;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //表格类型
    @TableField(value = "TABLE_TYPE_")
    private Integer tableType;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //状态
    @TableField(value = "DELETED_")
    private Integer deleted;

    @TableField(exist = false)
    private String typeName;            // 组件名称

    @TableField(exist = false)
    private String typeCode;            // 组件类型

    @TableField(exist = false)
    private String layoutName;            // 布局名称


    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id=pkId;
    }

}