
/**
 * <pre>
 *
 * 描述：模式自动控制下--模式的设备类型自动控制信息点表实体类定义
 * 表:w_tab_equip_type_info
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
@TableName(value = "w_tab_equip_type_info")
public class TabEquipTypeInfo extends BaseExtEntity<Long> {

    @JsonCreator
    public TabEquipTypeInfo() {
    }

    //设备类型关联信息点表唯一标识
    @TableId(value = "ID_", type = IdType.INPUT)
    private Long id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //对象编码
    @TableField(value = "CLASS_CODE_")
    private String classCode;

    //ibms场景编码
    @TableField(value = "IBMS_SCENE_CODE_")
    private String ibmsSceneCode;

    //ibms设备类型编码
    @TableField(value = "IBMS_CLASS_CODE_")
    private String ibmsClassCode;

    //信息点编码
    @TableField(value = "INFO_CODE_")
    private String infoCode;

    //标记是否为自控虚点
    @TableField(value = "IS_VIRTUAL_")
    private Integer isVirtual;

    //是否展示(0:否 1:是)
    @TableField(value = "IS_SHOW_")
    private Integer isShow;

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