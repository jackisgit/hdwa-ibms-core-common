
/**
 * <pre>
 *
 * 描述：报警定义-配置项目报警类型实体类定义
 * 表:w_alarm_item_project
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
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_alarm_item_project")
public class AlarmItemProject extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmItemProject() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //类code
    @TableField(value = "ITEM_CODE_")
    private String itemCode;
    //类型名称
    @TableField(value = "NAME_")
    private String name;
    //报警类型
    @TableField(value = "OBJ_TYPE_")
    private String objType;
    //报警对象类code-关联外键
    @TableField(value = "CLASS_CODE_")
    private String classCode;
    //触发条件-生效日期以及抑制时间均放里面
    @TableField(value = "CONDITION_")
    private String condition;
    //报警等级
    @TableField(value = "LEVEL_")
    private String level;
    //是否重点关注
    @TableField(value = "CONCERN_")
    private Integer concern;
    //屏蔽状态（1：不屏蔽，0：屏蔽）
    @TableField(value = "OPEN_")
    private Integer open;
    //是否自定义
    @TableField(value = "USER_DEFINED_")
    private Integer userDefined;
    //备注
    @TableField(value = "REMARK_")
    private String remark;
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
    //报警分类分组编码
    @TableField(value = "ITEM_GROUP_CODE_")
    private String itemGroupCode;
    //报警分组分类名称
    @TableField(value = "ITEM_GROUP_NAME_")
    private String itemGroupName;
    //排序
    @TableField(value = "SORT_")
    private Integer sort;
    //产品模块名称
    @TableField(value = "IBMS_SCENE_NAME_")
    private String ibmsSceneName;
    //设备类名称
    @TableField(value = "IBMS_CLASS_NAME_")
    private String ibmsClassName;
    //工单类型
    @TableField(value = "WORK_ORDER_TYPE_")
    private String workOrderType;
    //运行报警0 设备报警1
    @TableField(value = "CLASS_STATUS_")
    private Integer classStatus;

    @TableField(exist = false)
    private Integer sequence;
    //公司ID
//    @TableField(value = "COMPANY_ID_")
//    private String companyId;

    /**
     * 报警类型下报警规则的隔离情况
     */
    @TableField(exist = false)
    private String openStatus;

    /**
     * 报警类型下报警规则的自动转工单情况
     */
    @TableField(exist = false)
    private String auto2WorkOrderStatus;

    @TableField(exist = false)
    @ApiModelProperty(value = "总的规则数量")
    private Integer sumRuleNum;

    @TableField(exist = false)
    @ApiModelProperty(value = "隔离的规则数量")
    private Integer openedNum;

    @TableField(exist = false)
    @ApiModelProperty(value = "未隔离的规则数量")
    private Integer noOpenNum;

    @TableField(exist = false)
    @ApiModelProperty(value = "未自动转工单的规则数量")
    private Integer noAuto2WorkOrderNum;

    @TableField(exist = false)
    @ApiModelProperty(value = "自动转工单的规则数量")
    private Integer auto2WorkOrderNum;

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


