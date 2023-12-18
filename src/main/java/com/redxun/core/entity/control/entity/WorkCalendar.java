/**
 * <pre>
 *
 * 描述：工作历主表实体类定义
 * 表:w_work_calendar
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
@TableName(value = "w_work_calendar")
public class WorkCalendar implements BaseEntity<String> {

    @JsonCreator
    public WorkCalendar() {
    }

    //主键ID
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id;

    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //同一PROJECT_ID下唯一，代码判断
    @TableField(value = "CALENDAR_NAME_")
    private String calendarName;

    //工作历描述
    @TableField(value = "CALENDAR_DESC_")
    private String calendarDesc;

    //操作用户ID
    @TableField(value = "UPDATE_USER_")
    private String updateUser;

    //0-正常；1-删除
    @TableField(value = "DEL_FLAG_")
    private String delFlag;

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