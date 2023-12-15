
/**
 * <pre>
 *
 * 描述：日历与模式绑定关系表实体类定义
 * 表:w_calendar_model_relation
 * 作者：chenxin
 * 邮箱: 
 * 日期:2023-07-28 13:59:53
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
import java.util.ArrayList;
import java.util.List;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_calendar_model_relation")
public class CalendarModelRelation extends BaseExtEntity<Long> {

    @JsonCreator
    public CalendarModelRelation() {
    }

    //id，主键
    @TableId(value = "ID_",type = IdType.INPUT)
	private Long id;

    //yyyyMMdd
    @TableField(value = "DATE_")
    private String date;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //tab页id
    @TableField(value = "TAB_ID_")
    private Integer tabId;

    //模式id
    @TableField(value = "MODEL_ID_")
    private String modelId;

    //是否生效 true/false
    @TableField(value = "VALID_")
    private Integer valid;

    //模式数据版本
    @TableField(value = "MODEL_DATA_VERSION_")
    private Integer modelDataVersion;

    //模式名称(用于历史查询)
    @TableField(value = "MODEL_NAME_")
    private String modelName;

    //模式颜色(用于历史查询)
    @TableField(value = "MODEL_COLOR_")
    private String modelColor;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //状态
    @TableField(value = "DELETED_")
    private Integer deleted;



    @Override
    public Long getPkId() {
        return id;
    }

    @Override
    public void setPkId(Long pkId) {
        this.id=pkId;
    }

}