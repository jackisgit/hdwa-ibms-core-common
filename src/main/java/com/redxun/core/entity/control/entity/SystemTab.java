
/**
 * <pre>
 *
 * 描述：中控产品-控制系统-标签库实体类定义
 * 表:w_system_tab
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
@TableName(value = "w_system_tab")
public class SystemTab extends BaseExtEntity<Integer> {

    @JsonCreator
    public SystemTab() {
    }

    //主键，自增
    @TableId(value = "ID_", type = IdType.INPUT)
    private Integer id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //标签id，1：暖通空调；2：公共照明；3：夜景照明
    @TableField(value = "TAB_ID_")
    private Integer tabId;

    //父场景id
    @TableField(value = "PARENT_TAB_ID_")
    private Integer parentTabId;

    //标签名称
    @TableField(value = "NAME_")
    private String name;

    //设备类型
    @TableField(value = "CLASS_CODE_")
    private String classCode;


    //手否手动显示
    @TableField(value = "IS_MANUAL_")
    private Integer isManual;

    //是否自动显示
    @TableField(value = "IS_AUTO_")
    private Integer isAuto;

    //是否编组显示
    @TableField(value = "IS_GROUP_")
    private Integer isGroup;

    //标签顺序
    @TableField(value = "TAB_ORDER_")
    private Integer tabOrder;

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