package com.redxun.core.entity.alarm;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;

/**
 * excel导入
 **/
@Data
public class ImportAlarmAdviceTriggerExcelVO {

    @NotBlank(message = "用户名不可为空")
    @ApiModelProperty(value = "用户名", required = true)
    private String userName;

    @NotBlank(message = "文件不可为空")
    @ApiModelProperty(value = "file", required = true)
    private MultipartFile file;

    @NotBlank(message = "修改内容说明不可为空")
    @ApiModelProperty(value = "修改内容说明", required = true)
    private String modifyContent;

    @ApiModelProperty(value = "备注信息", required = true)
    private String remark;
}