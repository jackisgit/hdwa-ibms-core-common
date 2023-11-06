
/**
 * <pre>
 *
 * 描述：平台级全量信息点版本维护表实体类定义
 * 表:w_config_excel_version
 * 作者：xzw
 * 邮箱: 
 * 日期:2023-07-28 15:16:38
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
@TableName(value = "w_config_excel_version")
public class ConfigExcelVersion  extends BaseExtEntity<String> {

    @JsonCreator
    public ConfigExcelVersion() {
    }

    //主键
    @TableId(value = "ID_",type = IdType.ASSIGN_UUID)
	private String id;

    //导入的excel文件名称
    @TableField(value = "FILE_NAME_")
    private String fileName;
    //提交时间
    @TableField(value = "SUBMIT_TIME_")
    private java.util.Date submitTime;
    //修改内容
    @TableField(value = "MODIFY_CONTENT_")
    private String modifyContent;
    //备注
    @TableField(value = "REMARK_")
    private String remark;
    //版本号（每次导入excel时自增）
    @TableField(value = "VERSION_AUTO_INCREMENT_")
    private Integer versionAutoIncrement;
    //业务表名称
    @TableField(value = "TABLE_NAME_")
    private String tableName;
    //文件流
    @TableField(value = "FILE_STREAM_")
    private byte[] fileStream;
    //启用状态（1：启用中 0：未启用）
    @TableField(value = "ENABLE_STATUS_")
    private Integer enableStatus;
    //启用时间
    @TableField(value = "ENABLE_TIME_")
    private java.util.Date enableTime;
    //启用人
    @TableField(value = "ENABLE_USER_")
    private String enableUser;
    //公司ID
//    @TableField(value = "COMPANY_ID_")
//    private String companyId;



    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id=pkId;
    }


    /**
    生成子表属性的Array List
    */

}



