
/**
 * <pre>
 *
 * 描述：报警推荐触发配置实体类定义
 * 表:w_alarm_trigger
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
@TableName(value = "w_alarm_trigger")
public class AlarmTrigger extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmTrigger() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //产品模块编码
    @TableField(value = "IBMS_SCENE_CODE_")
    private String ibmsSceneCode;
    //产品模块名称
    @TableField(value = "IBMS_SCENE_NAME_")
    private String ibmsSceneName;
    //系统编码
    @TableField(value = "IBMS_SYS_CODE_")
    private String ibmsSysCode;
    //系统名称
    @TableField(value = "IBMS_SYS_NAME_")
    private String ibmsSysName;
    //设备类型编码
    @TableField(value = "IBMS_CLASS_CODE_")
    private String ibmsClassCode;
    //设备类型名称
    @TableField(value = "IBMS_CLASS_NAME_")
    private String ibmsClassName;
    //设备类型缩写编码
    @TableField(value = "CLASS_CODE_")
    private String classCode;
    //报警类型分组编码
    @TableField(value = "CATEGORY_GROUP_CODE_")
    private String categoryGroupCode;
    //报警类型分组名称
    @TableField(value = "CATEGORY_GROUP_NAME_")
    private String categoryGroupName;
    //前置条件
    @TableField(value = "PRECONDITION_")
    private String precondition;
    //运行参数
    @TableField(value = "RUN_PARAM_")
    private String runParam;
    //是否有效（0：无效 1：有效）
    @TableField(value = "VALID_")
    private Integer valid;
    //版本维护表ID
    @TableField(value = "VERSION_ID_")
    private String versionId;
    //序号
    @TableField(value = "SEQUENCE_")
    private Integer sequence;
    //设备报警0 运行报警1
    @TableField(value = "CLASS_STATUS_")
    private Integer classStatus;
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



