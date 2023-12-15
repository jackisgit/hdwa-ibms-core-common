
/**
 * <pre>
 *
 * 描述：开闭店自检环境品质配置表实体类定义
 * 表:w_ocssi_configenvi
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
@TableName(value = "w_ocssi_configenvi")
public class OcssiConfigenvi extends BaseExtEntity<String> {

    @JsonCreator
    public OcssiConfigenvi() {
    }

    //主键
    @TableId(value = "ID_",type = IdType.INPUT)
	private String id;

    //前端面板控制表ID
    @TableField(value = "CTRL_ID_")
    private String ctrlId;

    //环境类型编码
    @TableField(value = "ENV_TYPE_CODE_")
    private String envTypeCode;

    //环境类型名称
    @TableField(value = "ENV_TYPE_NAME_")
    private String envTypeName;

    //单位符号
    @TableField(value = "ENV_TYPE_SYMBOL_")
    private String envTypeSymbol;

    //环境类型别称
    @TableField(value = "ENV_TYPE_ALIAS_")
    private String envTypeAlias;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //排序
    @TableField(value = "SORT_NUM_")
    private Integer sortNum;

    //0-无效,1-有效
    @TableField(value = "VALID_")
    private Integer valid;

    //是否显示（0：否 1：是）
    @TableField(value = "SHOW_STATUS_")
    private Integer showStatus;

    //创建时间 格式为yyyyMMddHHmmss
    @TableField(value = "CREATION_TIME_")
    private String creationTime;

    //最后更新时间 格式为yyyyMMddHHmmss
    @TableField(value = "MODIFIED_TIME_")
    private String modifiedTime;

    //创建人账号id
    @TableField(value = "CREATOR_")
    private String creator;

    //最后更新账号id
    @TableField(value = "MODIFIER_")
    private String modifier;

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