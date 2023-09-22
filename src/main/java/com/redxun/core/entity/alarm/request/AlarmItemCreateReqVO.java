package com.redxun.core.entity.alarm.request;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 新增报警类型与报警对象的关系入参
 */
@Data
public class AlarmItemCreateReqVO {

    @ApiModelProperty(value = "集团编码")
    @NotBlank(message = "集团编码不可为空")
    private String groupCode;

    @ApiModelProperty(value = "项目ID")
    @NotBlank(message = "项目ID不可为空")
    private String projectId;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    @ApiModelProperty(value = "报警对象类code-中台的对象类code")
    @NotBlank(message = "中台的对象类code不可为空")
    private String classCode;

    @ApiModelProperty(value = "产品模块编码")
    @NotBlank(message = "产品模块编码不可为空")
    private String ibmsSceneCode;

    @ApiModelProperty(value = "产品模块名称")
    @NotBlank(message = "产品模块名称不可为空")
    private String ibmsSceneName;

    @ApiModelProperty(value = "设备类编码")
    @NotBlank(message = "设备类编码不可为空")
    private String ibmsClassCode;

    @ApiModelProperty(value = "设备类名称")
    @NotBlank(message = "设备类名称不可为空")
    private String ibmsClassName;

    @ApiModelProperty(value = "报警类型")
    private List<AlarmItemVO> itemGroupList;

    @ApiModelProperty(value = "要删除的报警类型ID")
    private List<String> deleteIds;


    /**
     * 新增报警类型与报警对象的关系入参Dto
     */
    @Data
    public static class AlarmItemVO {
        @ApiModelProperty(value = "报警类型分组编码")
        @NotBlank(message = "报警类型编码不可为空")
        private String itemGroupCode;

        @ApiModelProperty(value = "报警类型分组名称")
        @NotBlank(message = "报警类型名称不可为空")
        private String itemGroupName;

        @ApiModelProperty(value = "排序")
        @NotNull(message = "排序不可为空")
        private Integer sort;

        @ApiModelProperty(value = "报警区分")
        @NotNull(message = "报警区分不能为空")
        private Integer classStatus;
    }
}