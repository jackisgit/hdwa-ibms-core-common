
/**
 * <pre>
 *
 * 描述：报警定义实体类定义
 * 表:w_alarm_define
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
@TableName(value = "w_alarm_define")
public class AlarmDefine extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmDefine() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //对象id
    @TableField(value = "OBJ_ID_")
    private String objId;
    //itemId
    @TableField(value = "ITEM_ID_")
    private String itemId;
    //对象类型编码
    @TableField(value = "CLASS_CODE_")
    private String classCode;
    //报警条目编码
    @TableField(value = "ITEM_CODE_")
    private String itemCode;
    //报警分类
    @TableField(value = "OBJ_TYPE_")
    private String objType;
    //严重程度
    @TableField(value = "LEVEL_")
    private String level;
    //备注
    @TableField(value = "REMARK_")
    private String remark;
    //触发条件
    @TableField(value = "CONDITION_")
    private String condition;
    //屏蔽状态（1：不屏蔽，0：屏蔽）
    @TableField(value = "OPEN_")
    private Integer open;
    //是否重点关注
    @TableField(value = "CONCERN_")
    private Integer concern;
    //是否自定义
    @TableField(value = "USER_DEFINED_")
    private Integer userDefined;
    //创建用户
    @TableField(value = "CREATE_USER_")
    private String createUser;
    //更新用户
    @TableField(value = "UPDATE_USER_")
    private String updateUser;
    //删除标记 1:true,0:false
    @TableField(value = "VALID_")
    private Integer valid;
    //对象类型范围查询二级编码
    @TableField(value = "IBMS_CLASS_CODE_")
    private String ibmsClassCode;
    //对象类型范围查询一级编码
    @TableField(value = "IBMS_SCENE_CODE_")
    private String ibmsSceneCode;
    //设备编码
    @TableField(value = "LOCAL_ID_")
    private String localId;
    //设备名称
    @TableField(value = "LOCAL_NAME_")
    private String localName;
    //空间名称
    @TableField(value = "SPACE_NAME_")
    private String spaceName;
    //是否自动转工单（0：否；1：是）
    @TableField(value = "AUTO_TO_WORK_ORDER_")
    private Integer autoToWorkOrder;
    //工单类型
    @TableField(value = "WORK_ORDER_TYPE_")
    private String workOrderType;
    //取消自动转工单的理由
    @TableField(value = "CANCEL_REASON_")
    private String cancelReason;
    //空间ID
    @TableField(value = "SPACE_ID_")
    private String spaceId;
    //报警分类分组编码
    @TableField(value = "ITEM_GROUP_CODE_")
    private String itemGroupCode;
    //报警分组分类名称
    @TableField(value = "ITEM_GROUP_NAME_")
    private String itemGroupName;
    //空间报警的所属楼层
    @TableField(value = "FLOOR_NAME_")
    private String floorName;
    //楼层ID
    @TableField(value = "FLOOR_ID_")
    private String floorId;
    //对象类型范围查询二级编码名称
    @TableField(value = "IBMS_CLASS_NAME_")
    private String ibmsClassName;
    //运行报警0 设备报警1
    @TableField(value = "CLASS_STATUS_")
    private Integer classStatus;
    //公司ID
//    @TableField(value = "COMPANY_ID_")
//    private String companyId;

    @TableField(exist = false)
    private String userId;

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

