
/**
 * <pre>
 *
 * 描述：中控产品-控制系统-标签对应的设备类型库实体类定义
 * 表:w_tab_equip_type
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


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_tab_equip_type")
public class TabEquipType extends BaseExtEntity<Integer> {

    @JsonCreator
    public TabEquipType() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.INPUT)
    private Integer id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //设备类型id和信息点组成的唯一标识,如ACATAH&InstallType=1
    @TableField(value = "CLASS_CODE_")
    private String classCode;

    //ibms场景编码
    @TableField(value = "IBMS_SCENE_CODE_")
    private String ibmsSceneCode;

    //ibms设备类型编码
    @TableField(value = "IBMS_CLASS_CODE_")
    private String ibmsClassCode;

    //设备类型名称
    @TableField(value = "NAME_")
    private String name;

    //场景编码
    @TableField(value = "TAB_ID_")
    private Integer tabId;

    //是否手动显示
    @TableField(value = "IS_MANUAL_")
    private Integer isManual;

    //是否自动显示
    @TableField(value = "IS_AUTO_")
    private Integer isAuto;

    //是否编组显示
    @TableField(value = "IS_GROUP_")
    private Integer isGroup;

    //设备类顺序
    @TableField(value = "EQUIP_TYPE_ORDER_")
    private Integer equipTypeOrder;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //状态
    @TableField(value = "DELETED_")
    private Integer deleted;


    @Override
    public Integer getPkId() {
        return id;
    }

    @Override
    public void setPkId(Integer pkId) {
        this.id = pkId;
    }

}