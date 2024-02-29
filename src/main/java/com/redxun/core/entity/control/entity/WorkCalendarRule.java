/**
 * <pre>
 *
 * 描述：工作历规则表实体类定义
 * 表:w_work_calendar_rule
 * 作者：chenxin
 * 邮箱:
 * 日期:2023-08-30 10:19:27
 * 版权：万达
 * </pre>
 */
package com.redxun.core.entity.control.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.redxun.common.base.entity.BaseEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_work_calendar_rule")
public class WorkCalendarRule implements BaseEntity<String> {

    @JsonCreator
    public WorkCalendarRule() {
    }

    //规则ID
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //工作历ID
    @TableField(value = "CALENDAR_ID_")
    private String calendarId;

    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //字典类型
    @TableField(value = "DICT_TYPE_")
    private String dictType;

    //日期类型
    @TableField(value = "DATE_TYPE_")
    private String dateType;

    //字典数据的code
    @TableField(value = "DICT_CODE_")
    private String dictCode;

    //规则生效的开始日期YYYYMMDD
    @TableField(value = "RULE_DATE_START_")
    private String ruleDateStart;

    //规则生效的结束日期YYYYMMDD
    @TableField(value = "RULE_DATE_END_")
    private String ruleDateEnd;

    //规则生效的具体时间点HHMMSS
    @TableField(value = "RULE_TIME_")
    private String ruleTime;

    //最后操作者ID
    @TableField(value = "UPDATE_USER_")
    private String updateUser;

    //0-正常；1-删除
    @TableField(value = "DEL_FLAG_")
    private String delFlag;

    @TableField(value = "RULE_FLAG_")
    private String ruleFlag;

    @TableField(value = "VALUE_")
    private String value;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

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
        this.id = pkId;
    }

}