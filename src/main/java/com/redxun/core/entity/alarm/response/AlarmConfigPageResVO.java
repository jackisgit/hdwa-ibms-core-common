package com.redxun.core.entity.alarm.response;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.fastjson.annotation.JSONField;
import com.redxun.core.entity.alarm.ConditionVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.Date;

@ApiModel(value = "报警定义列表vo")
@Data
public class AlarmConfigPageResVO {

    @ApiModelProperty(value = "报警定义id")
    private String id;
    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称")
    private String localName;

    /**
     * 类型id
     */
    @ApiModelProperty(value = "设备编码")
    private String itemId;
    /**
     * 对象id
     */
    @ApiModelProperty(value = "对象id")
    private String objId;
    /**
     * 类型id
     */
    @ApiModelProperty(value = "设备编码id")
    private String localId;
    /**
     * 类型编码
     */
    @ApiModelProperty(value = "类型编码")
    private String itemCode;
    /**
     * 报警类型
     */
    @ApiModelProperty(value = "报警类型")
    private String objType;
    /**
     * 触发条件
     */
    @ApiModelProperty(value = "触发条件")
    private ConditionVO condition;
    /**
     * 报警等级
     */
    @ApiModelProperty(value = "报警等级")
    private String level;
    /**
     * 报警等级描述
     */
    @ApiModelProperty(value = "报警等级描述")
    private String levelDesc;
    /**
     * 是否重点关注 0:不重点关注 1:重点关注
     */
    @ApiModelProperty(value = "是否重点关注 0:不重点关注 1:重点关注")
    private Integer concern;
    /**
     * 屏蔽状态（0：不屏蔽，1：屏蔽）
     */
    @ApiModelProperty(value = "屏蔽状态（0：屏蔽，1：不屏蔽）")
    private Integer open;
    /**
     * 是否自定义
     */
    @ApiModelProperty(value = "是否自定义")
    private String userDefined;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 楼层ID
     */
    private String floorId;

    @ApiModelProperty(value = "空间报警的所属楼层")
    private String floorName;

    @ApiModelProperty(value = "是否修改过规则 false没修改，true修改过")
    private Boolean whetherUpdateCondition;

    @ApiModelProperty(value = "记录修改的时间")
    @JSONField(format = "yyyyMMddHHmmss")
    private Date updateTime;

    @ApiModelProperty(value = "工单类型Id")
    private String workOrderType;


    @ApiModelProperty(value = "工单类型")
    private String workOrderTypeName;


    @ApiModelProperty(value = "空间名称")
    private String spaceName;

    @ApiModelProperty(value = "空间ID")
    private String spaceId;


    @ApiModelProperty(value = "是否自动转工单（0：否；1：是）")
    private Integer autoToWorkOrder;

    @ApiModelProperty(value = "取消自动装工单的理由")
    private String cancelReason;

    /**
     * 报警对象类范围所需的1级code
     */
    @ExcelProperty(index = 8)
    @ApiModelProperty(value = "报警对象类范围所需的一级编码")
    private String ibmsSceneCode;
    /**
     * 报警对象类范围所需的2级code
     */
    @ExcelProperty(index = 9)
    @ApiModelProperty(value = "报警对象类范围所需的二级编码")
    private String ibmsClassCode;

    /**
     * 报警对象类范围所需的2级code名称
     */
    @ExcelProperty(index = 10)
    @ApiModelProperty(value = "报警对象类范围所需的二级编码名称")
    private String ibmsClassName;

    /**
     * 报警对象类code-中台的对象类code
     */
    @ExcelProperty(index = 5)
    @ApiModelProperty(value = "对象类编号")
    private String classCode;

    /**
     * 报警类型分组编码
     */
    @ExcelIgnore
    @ApiModelProperty(value = "报警类型分组编码")
    private String itemGroupCode;
    /**
     * 报警类型分组名称
     */
    @ExcelIgnore
    @ApiModelProperty(value = "报警类型分组名称")
    private String itemGroupName;

    /**
     * 项目id
     */
    @ExcelProperty(index = 0)
    @ApiModelProperty(value = "项目id",required = true)
    @NotBlank(message = "projectId不能为空")
    private String projectId;
    /**
     * 用户id
     */
    @ExcelProperty(index = 1)
    @ApiModelProperty(value = "用户id",required = true)
    @NotBlank(message = "userId不能为空")
    private String userId;

    /**
     * 用户id
     */
    @ExcelIgnore
    @ApiModelProperty(value = "用户名",required = true)
    private String userName;

    /**
     * 集团编号
     */
    @ExcelProperty(index = 2)
    @ApiModelProperty(value = "集团编号",required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;
}
