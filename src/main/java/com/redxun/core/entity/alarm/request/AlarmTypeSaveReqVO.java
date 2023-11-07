package com.redxun.core.entity.alarm.request;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.Set;

/**
 * 批量操作项目级报警类型
 **/
@Data
public class AlarmTypeSaveReqVO {

    @ApiModelProperty(value = "创建人姓名")
    @NotEmpty(message = "创建人姓名不能为空")
    private String createUser;

    @ApiModelProperty(value = "要保存的项目报警类型")
    @NotNull(message = "要保存的项目报警类型不能为空")
    private List<AlarmTypeData> saveList;

    @ApiModelProperty(value = "因为平台报警类型库中不存在要删除的报警类型编码")
    private Set<String> removeList;

    @NotBlank(message = "集团编码不可为空")
    @ApiModelProperty(value = "集团编码", required = true)
    private String groupCode;

    @NotBlank(message = "项目ID不可为空")
    @ApiModelProperty(value = "项目ID", required = true)
    private String projectId;

    @Data
    public static class AlarmTypeData {

        @ApiModelProperty(value = "报警类型编码")
        @NotEmpty(message = "报警类型编码不能为空")
        private String categoryGroupCode;

        @ApiModelProperty(value = "报警类型名称")
        @NotEmpty(message = "报警类型名称不能为空")
        private String categoryGroupName;

        @ApiModelProperty(value = "顺序")
        @NotNull(message = "顺序不能为空")
        private Integer sequence;

        @ApiModelProperty(value = "报警区分")
        @NotNull(message = "报警区分不能为空")
        private Integer classStatus;
    }
}