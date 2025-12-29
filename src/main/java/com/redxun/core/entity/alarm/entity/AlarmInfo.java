
/**
 * <pre>
 *
 * 描述：报警记录实体类定义
 * 表:w_alarm_record
 * 作者：xzw
 * 邮箱:
 * 日期:2023-07-20 11:20:47
 * 版权：万达
 * </pre>
 */
package com.redxun.core.entity.alarm.entity;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.redxun.common.base.entity.BaseExtEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.List;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_alarm_record")
public class AlarmInfo extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmInfo() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //报警条目编码
    @TableField(value = "ITEM_CODE_")
    private String itemCode;
    //对象id
    @TableField(value = "OBJ_ID_")
    private String objId;
    //itemId
    @TableField(value = "ITEM_ID_")
    private String itemId;
    //对象类型编码
    @TableField(value = "CLASS_CODE_")
    private String classCode;
    //严重程度
    @TableField(value = "LEVEL_")
    private String level;
    //报警描述
    @TableField(value = "REMARK_")
    private String remark;
    //报警名称
    @TableField(value = "NAME_")
    private String name;
    //报警分类
    @TableField(value = "OBJ_TYPE_")
    private String objType;
    //是否重点关注
    @TableField(value = "CONCERN_")
    private Integer concern;
    //报警状态
    @TableField(value = "STATE_")
    private Integer state;
    //报警性质
    @TableField(value = "NATURE_")
    private Integer nature;
    //处理方式
    @TableField(value = "TREAT_MODE_")
    private Integer treatMode;
    //处理状态
    @TableField(value = "TREAT_STATE_")
    private Integer treatState;
    //触发和恢复条件
    @TableField(value = "CONDITION_")
    private String condition;
    //触发值信息
    @TableField(value = "TRIGGER_INFO_")
    private String triggerInfo;
    //恢复值信息
    @TableField(value = "END_INFO_")
    private String endInfo;
    //报警触发时间
    @TableField(value = "TRIGGER_TIME_")
    //@JSONField(format = "yyyyMMddHHmmss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime triggerTime;
    //恢复时间
    @TableField(value = "END_TIME_")
    //@JSONField(format = "yyyyMMddHHmmss")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;
    //补充说明
    @TableField(value = "SUPPLEMENT_")
    private String supplement;
    //批注
    @TableField(value = "COMMENT_")
    private String comment;
    //创建用户
    @TableField(value = "CREATE_USER_")
    private String createUser;
    //更新用户
    @TableField(value = "UPDATE_USER_")
    private String updateUser;
    //删除标记 1:true,0:false
    @TableField(value = "VALID_")
    private Integer valid;
    //对象编号
    @TableField(value = "OBJ_CODE_")
    private String objCode;
    //对象名称
    @TableField(value = "OBJ_NAME_")
    private String objName;
    //对象类型范围查询二级编码
    @TableField(value = "IBMS_CLASS_CODE_")
    private String ibmsClassCode;
    //对象类型范围查询一级编码
    @TableField(value = "IBMS_SCENE_CODE_")
    private String ibmsSceneCode;
    //空间名称
    @TableField(value = "SPACE_NAME_")
    private String spaceName;
    //空间ID
    @TableField(value = "SPACE_ID_")
    private String spaceId;
    //报警来源，0-本方，1-三方
    @TableField(value = "ALARM_SOURCE_")
    private Integer alarmSource;
    //报警分类分组编码
    @TableField(value = "ITEM_GROUP_CODE_")
    private String itemGroupCode;
    //报警分类分组名称，新版中也是itemName
    @TableField(value = "ITEM_GROUP_NAME_")
    private String itemGroupName;
    //报警图片
    @TableField(value = "ALARM_IMAGE_")
    private String alarmImage;
    //报警视频
    @TableField(value = "ALARM_VIDEO_")
    private String alarmVideo;
    //楼层ID
    @TableField(value = "FLOOR_ID_")
    private String floorId;
    //楼层名称
    @TableField(value = "FLOOR_NAME_")
    private String floorName;
    //运行报警0 设备报警1
    @TableField(value = "CLASS_STATUS_")
    private Integer classStatus;
    //公司ID
//    @TableField(value = "COMPANY_ID_")
//    private String companyId;
    //业务单位
    @TableField(value = "BUSINESS_UNIT_")
    private String businessUnit;
    @TableField(exist = false)
    private String orderSource; // 工单来源

    @TableField(exist = false)
    private String orderState; // 工单状态

    @TableField(exist = false)
    private String orderStateDesc; // 工单状态描述

    @TableField(exist = false)
    private JSONObject selfRecovery;

    /**
     * 7日内累计自恢复数量（包含历史的），仅自恢复状态下返回
     */
    @TableField(exist = false)
    private Long alarmCount;

    /**
     * 此报警记录对应的工单详情
     */
    @TableField(exist = false)
    private JSONArray orderList;

    @TableField(exist = false)
    private Integer pushType;

    @TableField(exist = false)
    private Integer oldState;

    @TableField(exist = false)
    private Integer oldNature;

    @TableField(exist = false)
    private Integer oldTreatMode;

    @TableField(exist = false)
    private Integer oldTreatState;

    // 工单ID
    @TableField(exist = false)
    private String orderId;

    /**
     * 动态表名
     */
    @TableField(exist = false)
    private String tableName;

    /**
     * 统计数量
     */
    @TableField(exist = false)
    private Integer num;

    /**
     * 类对象id集合
     */
    @TableField(exist = false)
    private List<String> objIds;

    @TableField(exist = false)
    public String itemName;

    /**
     * 报警定义ID
     */
    @TableField(exist = false)
    private String configId;

    @TableField(exist = false)
    private String orderType; // 工单类型ID

    /**
     * 产品模块名称
     */
    @TableField(exist = false)
    private String sceneName;

    /**
     * 设备类型名称
     */
    @TableField(exist = false)
    private String className;

    /**
     * 所属系统名称
     */
    @TableField(exist = false)
    private String systemName;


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