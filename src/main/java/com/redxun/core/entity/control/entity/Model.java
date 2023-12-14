
/**
 * <pre>
 *
 * 描述：自动控制模式表实体类定义
 * 表:w_model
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

import java.util.UUID;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_model")
public class Model extends BaseExtEntity<String> {

    @JsonCreator
    public Model() {
    }

    //模式id
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id = UUID.randomUUID().toString().replace("-", "");

    //模式名称
    @TableField(value = "NAME_")
    private String name;

    //模式前端展示颜色
    @TableField(value = "COLOR_")
    private String color;

    //标签库id
    @TableField(value = "TAB_ID_")
    private Integer tabId;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //模式顺序
    @TableField(value = "MODEL_ORDER_")
    private Integer modelOrder;

    //有效状态
    @TableField(value = "VALID_")
    private Integer valid;

    //数据版本
    @TableField(value = "DATA_VERSION_")
    private Integer dataVersion;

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