
/**
 * <pre>
 *
 * 描述：报警隔离详情实体类定义
 * 表:w_alarm_segregate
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
@TableName(value = "w_alarm_segregate")
public class AlarmSegregate extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmSegregate() {
    }

    //报警定义的ID
    @TableId(value = "ID_", type = IdType.ASSIGN_ID)
    private String id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //itemId
    @TableField(value = "ITEM_ID_")
    private String itemId;
    //对象id
    @TableField(value = "OBJ_ID_")
    private String objId;
    //开始时间，yyyyMMddHHmm
    @TableField(value = "START_TIME_")
    private String startTime;
    //结束时间，yyyyMMddHHmm
    @TableField(value = "END_TIME_")
    private String endTime;
    //操作用户
    @TableField(value = "OPER_USER_")
    private String operUser;
    //操作时间
    @TableField(value = "OPER_TIME_")
    private java.util.Date operTime;
    //隔离原因
    @TableField(value = "REMARK_")
    private String remark;
    //0-未生效，1-生效中
    @TableField(value = "VALID_")
    private Integer valid;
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



