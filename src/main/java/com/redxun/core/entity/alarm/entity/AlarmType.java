
/**
 * <pre>
 *
 * 描述：报警类型全量表实体类定义
 * 表:w_alarm_type
 * 作者：xzw
 * 邮箱:
 * 日期:2023-07-20 11:20:47
 * 版权：万达
 * </pre>
 */
package com.redxun.core.entity.alarm.entity;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelTarget;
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
@TableName(value = "w_alarm_type")
@ExcelTarget("AlarmType")
public class AlarmType extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmType() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;
    //报警类型分组名称
    @Excel(name = "报警类型分组", fixedIndex = 0, orderNum = "0")
    @TableField(value = "CATEGORY_GROUP_NAME_")
    private String categoryGroupName;
    //报警类型分组编码
    @Excel(name = "报警类型分组编码", fixedIndex = 1, orderNum = "1")
    @TableField(value = "CATEGORY_GROUP_CODE_")
    private String categoryGroupCode;
    //运行报警0 设备报警1
    @Excel(name = "报警类型区分（0：运行报警；1：设备报警）", fixedIndex = 2, orderNum = "2")
    @TableField(value = "CLASS_STATUS_")
    private Integer classStatus;
    //是否有效（0：无效 1：有效）
    @TableField(value = "VALID_")
    private Integer valid;
    //顺序
    @TableField(value = "SEQUENCE_")
    private Integer sequence;
    //版本维护表ID
    @TableField(value = "VERSION_ID_")
    private String versionId;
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



