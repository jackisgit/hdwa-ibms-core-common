package com.redxun.core.constant.alarm;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 错误的excel文件名类型
 */
@AllArgsConstructor
@Getter
public enum ErrorExcelTypeEnum {

    IMPORT_ALARM_RULE_ERROR(0, "平台报警规则库验错文件"),
    IMPORT_ALARM_TYPE_ERROR(1, "平台报警类型库验错文件");

    private Integer numValue;
    private String nameValue;
}