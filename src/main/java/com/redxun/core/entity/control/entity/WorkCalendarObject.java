
/**
 * <pre>
 *
 * 描述：w_work_calendar_object实体类定义
 * 表:w_work_calendar_object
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
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_work_calendar_object")
public class WorkCalendarObject implements Serializable {

    @JsonCreator
    public WorkCalendarObject() {
    }

    //项目ID
    @TableId(value = "PROJECT_ID_", type = IdType.INPUT)
    private String projectId;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //工作历ID
    @TableField(value = "CALENDAR_ID_")
    private String calendarId;

    //操作用户ID
    @TableField(value = "UPDATE_USER_")
    private String updateUser;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //状态
    @TableField(value = "DELETED_")
    private Integer deleted;

    //对象ID
    @TableField(value = "OBJECT_ID_")
    private String objectId;

}