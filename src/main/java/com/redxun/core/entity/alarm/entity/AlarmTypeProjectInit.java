
/**
 * <pre>
 *
 * 描述：报警类型项目维护-新广场初始化表实体类定义
 * 表:w_alarm_type_project_init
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
@TableName(value = "w_alarm_type_project_init")
public class AlarmTypeProjectInit extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmTypeProjectInit() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //报警类型分组编码
    @TableField(value = "CATEGORY_GROUP_CODE_")
    private String categoryGroupCode;
    //报警类型分组名称
    @TableField(value = "CATEGORY_GROUP_NAME_")
    private String categoryGroupName;
    //创建人
    @TableField(value = "CREATE_USER_")
    private String createUser;
    //更新人
    @TableField(value = "UPDATE_USER_")
    private String updateUser;
    //顺序
    @TableField(value = "SEQUENCE_")
    private Integer sequence;
    //是否有效（0：无效 1：有效）
    @TableField(value = "VALID_")
    private Integer valid;
    //平台报警类型库的版本号
    @TableField(value = "VERSION_NUM_")
    private Integer versionNum;
    //运行报警0 设备报警1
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



