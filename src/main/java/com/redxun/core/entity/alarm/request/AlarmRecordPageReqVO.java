package com.redxun.core.entity.alarm.request;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.redxun.core.entity.alarm.entity.AlarmInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@ToString(callSuper = true)
@ApiModel(value = "报警记录分页vo")
public class AlarmRecordPageReqVO extends Page<AlarmInfo> {

    @ApiModelProperty(value = "queryId")
    private String queryId;

    /** 项目id */
    @ApiModelProperty(value = "项目id",required = true)
    @NotBlank(message = "projectId不能为空")
    private String projectId;

    /** 用户id */
    @ApiModelProperty(value = "用户id",required = true)
    @NotBlank(message = "userId不能为空")
    private String userId;

    /** 集团编号 */
    @ApiModelProperty(value = "集团编号",required = true)
    @NotBlank(message = "groupCode不能为空")
    private String groupCode;

    /** 报警类型分组编码 */
    @ApiModelProperty(value = "报警类型分组编码")
    private String itemGroupCode;

    /** 是否重点关注 0:不重点关注 1:重点关注 */
    @ApiModelProperty(value = "是否重点关注 0:不重点关注 1:重点关注")
    private Integer concern;

    /** 关键字 报警名称，描述 */
    @ApiModelProperty(value = "关键字 报警名称，描述,设备名称，设备编号")
    private String keyWord;

    /** 开始时间 */
    @ApiModelProperty(value = "开始时间：yyyyMMddHHmmss")
    private String startTime;

    /** 结束时间*/
    @ApiModelProperty(value = "结束时间：yyyyMMddHHmmss")
    private String endTime;

    /** 是否自动转工单（0：否；1：是） */
    @ApiModelProperty(value = "是否自动转工单")
    private Integer autoToWorkOrder;

    /** 工单状态--对应最新工单的工单状态 */
    @ApiModelProperty(value = "工单状态")
    private String orderState;

    /** 处理状态 */
    private Integer treatState;

    /** 报警处理方式
     *  0: 未处理、未恢复；1-处理中；2-未处理、已恢复
     * */
    @ApiModelProperty(value = "处理方式")
    private Integer treatMode;

    /** 报警级别 */
    @ApiModelProperty(value = "报警级别")
    private String level;

    /** 报警性质 */
    @ApiModelProperty(value = "报警性质")
    private Integer nature;

    @ApiModelProperty(value = "1-未恢复，2-已恢复，3-已过期")
    private Integer state;

    /** 0 实体报警  1，历史报警 */
    @ApiModelProperty(value = "0-实时报警  1-历史报警")
    private Integer dealType = 0;

    /** 报警来源 0-平台  1-接入 */
    @ApiModelProperty(value = "0-平台  1-接入")
    private Integer alarmSource;

    @ApiModelProperty(value = "设备id用于精确查询")
    private String objId;

    @ApiModelProperty(value = "报警类型ID")
    private String itemId;

    @ApiModelProperty(value = "实时报警状态，0-未处理，1-处理中，2-自恢复，只有在查询实时报警时有效")
    private Integer realState;

    @ApiModelProperty(value = "报警分类")
    private Integer classStatus;

    /**
     * 报警对象类范围所需的1级code
     */
    private String ibmsSceneCode;
    /**
     * 报警对象类范围所需的2级code
     */
    private String ibmsClassCode;
    /**
     * 报警对象类code-中台的对象类code
     */
    private String classCode;

    /**
     * 处理方法
     */
    @ApiModelProperty(value = "处理方法")
    private Integer treatMethod;

}