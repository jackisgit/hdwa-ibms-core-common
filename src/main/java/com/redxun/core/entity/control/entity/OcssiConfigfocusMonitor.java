
/**
 * <pre>
 *
 * 描述：开闭店自检重点监控配置表实体类定义
 * 表:w_ocssi_configfocus_monitor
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
@TableName(value = "w_ocssi_configfocus_monitor")
public class OcssiConfigfocusMonitor extends BaseExtEntity<String> {

    @JsonCreator
    public OcssiConfigfocusMonitor() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
	private String id;

    //前端面板控制表ID
    @TableField(value = "CTRL_ID_")
    private String ctrlId;

    //设备id
    @TableField(value = "EQUIP_ID_")
    private String equipId;

    //设备编码
    @TableField(value = "EQUIP_CODE_")
    private String equipCode;

    //设备名称
    @TableField(value = "EQUIP_NAME_")
    private String equipName;

    //设备别称
    @TableField(value = "EQUIP_ALIAS_")
    private String equipAlias;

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

    //更新时间 格式为yyyyMMddHHmmss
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