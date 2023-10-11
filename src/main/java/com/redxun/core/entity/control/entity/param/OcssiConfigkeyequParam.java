package com.redxun.core.entity.control.entity.param;

import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * <p>
 * 开闭店设备状态查询参数
 * </p>
 *
 * @author chenxin
 * @since 2023/9/13
 */
@Data
@ApiModel
public class OcssiConfigkeyequParam extends BaseParam {

    @NotNull(message = "集团编码不能为空")
    @ApiModelProperty(value = "集团编码")
    private String groupCode;

    public OcssiConfigkeyequParam() {
    }

    public OcssiConfigkeyequParam(String groupCode, String projectId) {
        this.setGroupCode(groupCode);
        this.setProjectId(projectId);
    }

}