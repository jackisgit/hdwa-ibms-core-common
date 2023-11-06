package com.redxun.core.entity.alarm;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ContentFontStyle;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.annotation.write.style.HeadFontStyle;
import com.alibaba.excel.annotation.write.style.HeadStyle;
import com.alibaba.excel.enums.poi.BorderStyleEnum;
import com.alibaba.excel.enums.poi.FillPatternTypeEnum;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import com.alibaba.excel.enums.poi.VerticalAlignmentEnum;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 全量报警类型导入dto
 **/
@Data
// 头背景色  IndexedColors.LIGHT_BLUE.getIndex() 水平垂直居中 边框
@HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = 48,
        horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER,
        borderBottom = BorderStyleEnum.THIN, borderLeft = BorderStyleEnum.THIN, borderRight = BorderStyleEnum.THIN, borderTop = BorderStyleEnum.THIN)
// 头字体
@HeadFontStyle(fontHeightInPoints = 14)
// 内容的背景色 IndexedColors.WHITE.getIndex()
@ContentStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = 9,
        horizontalAlignment = HorizontalAlignmentEnum.CENTER, verticalAlignment = VerticalAlignmentEnum.CENTER,
        borderBottom = BorderStyleEnum.THIN, borderLeft = BorderStyleEnum.THIN, borderRight = BorderStyleEnum.THIN, borderTop = BorderStyleEnum.THIN)
// 内容字体
@ContentFontStyle(fontHeightInPoints = 14)
public class ExcelFullAlarmTypeVO {

    @ExcelProperty(index = 0, value = "序号")
    @ApiModelProperty(value = "序号")
    private String sequence;

    @ExcelProperty(index = 1, value = "报警类型分组")
    @ApiModelProperty(value = "报警类型分组")
    private String categoryGroupName;

    @ExcelProperty(index = 2, value = "报警类型分组编码")
    @ApiModelProperty(value = "报警类型分组编码")
    private String categoryGroupCode;

    @ExcelProperty(index = 3, value = "报警类型区分（0：运行报警；1：设备报警）")
    @ApiModelProperty(value = "报警类型区分（0：运行报警；1：设备报警）")
    private Integer classStatus;
}