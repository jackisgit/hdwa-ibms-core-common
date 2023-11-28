package com.redxun.core.entity.control.entity.param;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.redxun.core.entity.control.param.BaseParam;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import javax.validation.constraints.NotNull;
import java.util.List;


@Data
@ApiModel
public class OcssiConfigequonlineStatusParam extends BaseParam {

    @JsonCreator
    public OcssiConfigequonlineStatusParam() {
    }

    //主键
    @ApiModelProperty(value = "主键")
	private String id;


    @NotNull(message = "集团编码不能为空")
    @ApiModelProperty(value = "集团编码")
    private String groupCode;

    @ApiModelProperty(value = "创建人")
    private String creator;

    @ApiModelProperty(value = "ID")
    private String ctrlId;

    @ApiModelProperty(value = "排序")
    private Integer sortNum;

    @ApiModelProperty(value = "设备类型")
    private List<JSONObject> equipTypeList;


}