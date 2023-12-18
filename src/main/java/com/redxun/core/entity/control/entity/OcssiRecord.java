
/**
 * <pre>
 *
 * 描述：开闭店自检记录表实体类定义
 * 表:w_ocssi_record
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
@TableName(value = "w_ocssi_record")
public class OcssiRecord extends BaseExtEntity<String> {

    @JsonCreator
    public OcssiRecord() {
    }

    //主键
    @TableId(value = "ID_",type = IdType.INPUT)
	private String id;

    //自检时间（xxxx年xx月xx日 时:分）
    @TableField(value = "INSPECT_TIME_")
    private String inspectTime;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;

    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //操作员
    @TableField(value = "OPERATOR_")
    private String operator;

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
        this.id=pkId;
    }

}