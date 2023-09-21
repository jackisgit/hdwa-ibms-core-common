/**
 * <pre>
 *
 * 描述：要下发的定时指令、手动指令及结果实体类定义
 * 表:w_control_command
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
@TableName(value = "w_control_command")
public class ControlCommand extends BaseExtEntity<String> {

    @JsonCreator
    public ControlCommand() {
    }

    //主键id
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id = UUID.randomUUID().toString().replace("-", "");

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //对象id
    @TableField(value = "OBJECT_ID_")
    private String objectId;

    //功能号
    @TableField(value = "FUNC_ID_")
    private String funcId;

    //表号id
    @TableField(value = "METER_ID_")
    private String meterId;

    //执行指令的时间，手动时为空
    @TableField(value = "COMMAND_TIME_")
    private String commandTime;

    //信息点要执行的指令
    @TableField(value = "POINT_ACTION_")
    private String pointAction;

    //指令执行结果,0-发送给项目成功；1-发送给项目失败；2-发送给IOT成功；3-发送给IOT失败,当是手动指令时，0-发送给iot成功，1-发送给iot失败
    @TableField(value = "COMMAND_RESULT_")
    private Integer commandResult;

    //扩展字段
    @TableField(value = "REMARK_")
    private String remark;

    //是否是虚点，0（或空）-实点；1-虚点
    @TableField(value = "IS_VIRTUAL_")
    private Integer isVirtual;

    //产品模块编码
    @TableField(value = "IBMS_SCENE_CODE_")
    private String ibmsSceneCode;

    //ibms类型编码
    @TableField(value = "IBMS_CLASS_CODE_")
    private String ibmsClassCode;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //状态
    @TableField(value = "DELETED_")
    private Short deleted;

    /**
     * 设备手自动状态key
     */
    @TableField(exist = false)
    private String manualAutoSet;


    /**
     * 模式id
     */
    @TableField(exist = false)
    private String modelId;

    /**
     * 模式名称
     */
    @TableField(exist = false)
    private String modelName;

    /**
     * 日程/日程详情名称
     */
    @TableField(exist = false)
    private String planName;

    /**
     * 设备名称
     */
    @TableField(exist = false)
    private String objName;

//    /**
//     * 设备编码
//     */
//    @TableField(exist = false)
//    private String localId;

    /**
     * 逻辑编组名称
     */
    @TableField(exist = false)
    private String logicalGroupingName;

    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id = pkId;
    }

}