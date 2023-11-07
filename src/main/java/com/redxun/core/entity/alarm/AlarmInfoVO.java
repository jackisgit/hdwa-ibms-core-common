package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
@ToString
@ApiModel(description = "报警消息")
public class AlarmInfoVO {
    /*
     * 报警信息id
     */
    // @NotBlank(message = "报警id不能为空")
    @ApiModelProperty(name = "id", value = "报警id", required = true)
    private String id;

    /*
     * 报警对象(设备)id
     */
    //  @NotBlank(message = "报警对象id不能为空")
    @ApiModelProperty(name = "objId", value = "报警对象id", required = true)
    private String objId;

    /*
     * 报警对象(设备)名称
     */
    // @NotBlank(message = "报警对象名称不能为空")
    @ApiModelProperty(name = "objName", value = "报警对象名称", required = true)
    private String objName;

    /*
     * 报警对象(设备)类
     */
    //  @NotBlank(message = "报警对象类不能为空")
    @ApiModelProperty(name = "classCode", value = "报警对象类", required = true)
    private String classCode;

    /*
     * 报警对象编码
     */
    //  @NotBlank(message = "报警对象编码不能为空")
    @ApiModelProperty(name = "localId", value = "报警对象编码", required = true)
    private String localId;

    /*
     * 报警对象(设备)类型
     */
    // @NotBlank(message = "报警对象类型不能为空")
    @ApiModelProperty(name = "category", value = "报警对象类型", required = true)
    private String category;

    /*
     * 报警对象所属的系统编码
     */
    @ApiModelProperty(name = "systemCode", value = "报警对象所属的系统编码", required = true)
    private String systemCode;

    /*
     * 报警对象所属的系统名称
     */
    @ApiModelProperty(name = "systemName", value = "报警对象所属的系统名称", required = true)
    private String systemName;

    /*
     * 报警对象所属的专业编码
     */
    @ApiModelProperty(name = "majorCode", value = "报警对象所属的专业编码", required = true)
    private String majorCode;

    /*
     * 报警对象所属的专业名称
     */
    // @NotBlank(message = "报警对象所属的专业名称")
    @ApiModelProperty(name = "majorName", value = "报警对象所属的专业名称", required = true)
    private String majorName;

    /*
     * 报警对象位置--空间id
     */
    // @NotBlank(message = "报警对象所属的空间id不能为空")
    @ApiModelProperty(name = "spaceId", value = "报警对象所属的空间id", required = true)
    private String spaceId;

    /*
     * 报警对象位置--空间名称
     */
    @NotBlank(message = "报警对象所属的空间名称不能为空")
    @ApiModelProperty(name = "spaceName", value = "报警对象所属的空间名称", required = true)
    private String spaceName;

    /*
     * 报警对象位置--建筑id
     */
    // @NotBlank(message = "报警对象id不能为空")
    @ApiModelProperty(name = "buildId", value = "报警对象所属的建筑id", required = true)
    private String buildId;

    /*
     * 报警对象位置--建筑名称
     */
    @NotBlank(message = "报警对象所属的建筑名称不能为空")
    @ApiModelProperty(name = "buildName", value = "报警对象所属的建筑名称", required = true)
    private String buildName;

    /*
     * 报警对象位置--楼层id
     */
    // @NotBlank(message = "报警对象所属的楼层id不能为空")
    @ApiModelProperty(name = "floorId", value = "报警对象所属的楼层id", required = true)
    private String floorId;

    /*
     * 报警对象位置--楼层名称
     */
    // @NotBlank(message = "报警对象所属的楼层名称不能为空")
    @ApiModelProperty(name = "floorName", value = "报警对象所属的楼层名称", required = true)
    private String floorName;

    /*
     * 报警级别,S：严重；A：较重；B：一般
     */
    // @NotBlank(message = "报警级别不能为空")
    @ApiModelProperty(name = "level", value = "报警级别", required = true)
    private String level;

    /*
     * 报警描述
     */
    //  @NotBlank(message = "报警描述不能为空")
    @ApiModelProperty(name = "remark", value = "报警描述", required = true)
    private String remark;

    /*
     *  报警名称
     */
    // @NotBlank(message = "报警名称不能为空")
    @ApiModelProperty(name = "name", value = "报警名称", required = true)
    private String name;

    /*
     * 报警开始时间（格式：1604242511000）
     */
    private String triggerTime;

    /*
     * 报警结束时间（格式：1604242511000）
     */
    private String endTime;

    /*
     * 有效期结束时间（格式：1604242511000）
     */
    private String effectEndTime;

    /*
     * 是否重点关注，0：
     */
    //  @NotBlank(message = "是否重点关注不能为空")
    @ApiModelProperty(name = "concern", value = "是否重点关注", required = true)
    private String concern;

    /*
     * 报警参数
     */
    private String alarmParam;

    /*
     * 报警触发条件
     */
    private ConditionVO condition;

    /*
     * 报警性质, 1：误报；2：真实报警；3：测试报警；
     */
    // @NotBlank(message = "报警性质不能为空")
    @ApiModelProperty(name = "nature", value = "报警性质", required = true)
    private String nature;

    /*
     * 报警状态,1：未恢复；2：已恢复；3：已过期
     */
    //  @NotBlank(message = "报警状态不能为空")
    @ApiModelProperty(name = "state", value = "报警状态", required = true)
    private String state;

    /*
     * 报警处理状态,1：未处理；2：处理中；3：处理完成
     */
    //  @NotBlank(message = "报警处理状态不能为空")
    @ApiModelProperty(name = "treatState", value = "报警处理状态", required = true)
    private String treatState;

    /*
     * 报警处理方式,1：忽略；2：转工单；3：关闭报警
     */
    //  @NotBlank(message = "报警处理方式不能为空")
    @ApiModelProperty(name = "treatMode", value = "报警处理方式", required = true)
    private String treatMode;

    /*
     * 报警描述
     */
    //  @NotBlank(message = "报警描述不能为空")
    @ApiModelProperty(name = "alarmDescribe", value = "报警描述", required = true)
    private String alarmDescribe;

    @ApiModelProperty(name = "itemName", value = "报警类型")
    private String itemName;

    /*
     * 项目id
     */
    @NotBlank(message = "项目id不能为空")
    @ApiModelProperty(name = "projectId", value = "项目id", required = true)
    private String projectId;

    /*
     * 用户id
     */
    //@NotBlank(message = "用户id不能为空")
    @ApiModelProperty(name = "userId", value = "用户id", required = true)
    private String userId;

    /*
     * 集团编码
     */
    @NotBlank(message = "集团编码不能为空")
    @ApiModelProperty(name = "groupCode", value = "集团编码", required = true)
    private String groupCode;

    /*
     * 应用id
     */
    // @NotBlank(message = "用户id不能为空")
    @ApiModelProperty(name = "appId", value = "应用id", required = true)
    private String appId;
}
