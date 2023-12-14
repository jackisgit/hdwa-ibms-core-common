/**
 * <pre>
 *
 * 描述：工作历作息时间表，此表只有新增，无修改[新版]实体类定义
 * 表:w_work_calendar_date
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
@TableName(value = "w_work_calendar_date")
public class WorkCalendarDate implements BaseEntity<String> {

    @JsonCreator
    public WorkCalendarDate() {
    }

    //ID
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id;

    //规则ID
    @TableField(value = "RULE_ID_")
    private String ruleId;

    //工作历ID
    @TableField(value = "CALENDAR_ID_")
    private String calendarId;

    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //工作历名称
    @TableField(value = "CALENDAR_NAME_")
    private String calendarName;

    //工作历描述
    @TableField(value = "CALENDAR_DESC_")
    private String calendarDesc;

    //字典类型
    @TableField(value = "DICT_TYPE_")
    private String dictType;

    //字典数据的code
    @TableField(value = "DICT_CODE_")
    private String dictCode;

    //新版YYYYMMDD，新版中和规则同步；老版YYYYMMDDHHMMSS,老版中和规则没有关系
    @TableField(value = "WORK_DATE_START_")
    private String workDateStart;

    //新版YYYYMMDD，新版中和规则同步；老版YYYYMMDDHHMMSS,老版中和规则没有关系
    @TableField(value = "WORK_DATE_END_")
    private String workDateEnd;

    //具体执行日期，新接口YYYYMMDD
    @TableField(value = "WORK_DATE_")
    private String workDate;

    //具体时间段
    @TableField(value = "WORK_TIME_")
    private String workTime;

    //操作用户ID
    @TableField(value = "UPDATE_USER_")
    private String updateUser;

    //0-非自定义；1-自定义，默认0
    @TableField(value = "CUSTOM_FLAG_")
    private String customFlag;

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