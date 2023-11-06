package com.redxun.core.entity.alarm.request;

import com.redxun.core.entity.alarm.BaseVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Getter
@Setter
@ToString
@ApiModel(description = "id集合")
public class IdsReqVO extends BaseVO {

    /*
     * id集合
     */
    @NotEmpty(message = "id集合不能为空")
    @ApiModelProperty(name = "ids", value = "id集合", required = true)
    private List<String> ids;
}