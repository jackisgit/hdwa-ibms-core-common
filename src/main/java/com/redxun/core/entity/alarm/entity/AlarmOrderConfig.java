
/**
 * <pre>
 *
 * 描述：报警转工单项目对应工单类型配置实体类定义
 * 表:w_alarm_order_config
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
@TableName(value = "w_alarm_order_config")
public class AlarmOrderConfig extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmOrderConfig() {
    }

    //主键id
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //工单系统类型，fm：FM，fmc：FMC，wanda：万达工程信息化，paixun：派巡，haitian：海天物业
    @TableField(value = "WORKER_ORDER_TYPE_")
    private String workerOrderType;
    //工单系统的URL
    @TableField(value = "BASE_URL_")
    private String baseUrl;
    //工单系统的事件类型id
    @TableField(value = "EVENT_TYPE_ID_")
    private String eventTypeId;
    //工单系统的事件来源id
    @TableField(value = "EVENT_SOURCE_ID_")
    private String eventSourceId;
    //工单系统的问题类型id
    @TableField(value = "PROBLEM_TYPE_ID_")
    private String problemTypeId;
     //0-非标准工单接口，1-标准工单接口
    @TableField(value = "STANDARD_WORK_ORDER_")
    private Integer standardWorkOrder;
    //工单图片上传的地址
    @TableField(value = "FM_IMAGE_SERVICE_")
    private String fmImageService;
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



