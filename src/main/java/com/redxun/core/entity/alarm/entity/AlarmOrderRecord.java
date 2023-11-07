
/**
 * <pre>
 *
 * 描述：报警转工单记录表实体类定义
 * 表:w_alarm_order_record
 * 作者：xzw
 * 邮箱:
 * 日期:2023-07-20 11:20:47
 * 版权：万达
 * </pre>
 */
package com.redxun.core.entity.alarm.entity;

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
@TableName(value = "w_alarm_order_record")
public class AlarmOrderRecord extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmOrderRecord() {
    }

    //工单id，主键ID
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //报警id
    @TableField(value = "ALARM_ID_")
    private String alarmId;
    //对象id
    @TableField(value = "OBJ_ID_")
    private String objId;
    //itemId
    @TableField(value = "ITEM_ID_")
    private String itemId;
    //工单类型ID
    @TableField(value = "ORDER_TYPE_")
    private String orderType;
    //工单状态
    @TableField(value = "ORDER_STATE_")
    private String orderState;
    //工单状态描述
    @TableField(value = "ORDER_STATE_DESC_")
    private String orderStateDesc;
    //工单来源
    @TableField(value = "ORDER_SOURCE_")
    private String orderSource;
    //转工单描述
    @TableField(value = "REMARK_")
    private String remark;
    //责任人
    @TableField(value = "LEAD__")
    private String lead;
    //子系统code
    @TableField(value = "SYSTEM_CODE_")
    private String systemCode;
    //报警触发时间
    @TableField(value = "TRIGGER_TIME_")
    private String triggerTime;
    //设备类型code
    @TableField(value = "CLASS_CODE_")
    private String classCode;
    //报警类型code
    @TableField(value = "ITEM_GROUP_CODE_")
    private String itemGroupCode;
    //报警类型名称
    @TableField(value = "ITEM_GROUP_NAME_")
    private String itemGroupName;
    //设备类型名称
    @TableField(value = "CLASS_NAME_")
    private String className;
    //系统名称
    @TableField(value = "SYSTEM_NAME_")
    private String systemName;
    //对象名称
    @TableField(value = "OBJ_NAME_")
    private String objName;

    @TableField(exist = false)
    private String synState;

    //公司ID
//    @TableField(value = "COMPANY_ID_")
//    private String companyId;


    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id = pkId;
    }

    /**
     生成子表属性的Array List
     */

}



