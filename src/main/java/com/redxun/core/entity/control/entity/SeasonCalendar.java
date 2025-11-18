/**
 * <pre>
 *
 * 描述：日历365天季节颜色详情实体类定义
 * 表:w_season_calendar
 * 作者：chenxin
 * 邮箱:
 * 日期:2024-02-20 10:14:00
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
@TableName(value = "w_season_calendar")
public class SeasonCalendar extends BaseExtEntity<String> {

    @JsonCreator
    public SeasonCalendar() {
    }

    //主键ID
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //字典类型
    @TableField(value = "DICT_TYPE_")
    private String dictType;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //颜色
    @TableField(value = "LABEL_COLOR_")
    private String labelColor;

    //所属日期
    @TableField(value = "LABEL_DATE_")
    private String labelDate;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    /***
     * 所属季节ID（关联 w_seasons）
     */
    @TableField(value = "SEASON_ID_")
    private String seasonId;


    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id=pkId;
    }

}