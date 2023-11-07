package com.redxun.core.entity.alarm;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.HeadFontStyle;
import lombok.Data;
import org.apache.poi.ss.usermodel.Font;

/**
 * 工单记录导出实体
 */
@Data
@HeadFontStyle(color = Font.COLOR_NORMAL)
public class AlarmOrderExcelVO {

    @ExcelProperty(value = "报警时间", index = 1)
    @ColumnWidth(25)
    private String triggerTime;

    @ExcelProperty(value = "子系统", index = 2)
    @ColumnWidth(25)
    private String systemName;

    @ExcelProperty(value = "设备类型", index = 3)
    @ColumnWidth(22)
    private String className;

    @ExcelProperty(value = "设备名称", index = 4)
    @ColumnWidth(22)
    private String objName;

    @ExcelProperty(value = "报警类型", index = 5)
    @ColumnWidth(22)
    private String itemGroupName;

    @ExcelProperty(value = "工单状态", index = 6)
    @ColumnWidth(22)
    private String orderStateDesc;

    @ExcelProperty(value = "执行人", index = 7)
    @ColumnWidth(22)
    private String lead;

    @ExcelProperty(value = "派单时间", index = 8)
    @ColumnWidth(22)
    private String createTime;

    @ExcelProperty(value = "派单说明", index = 9)
    @ColumnWidth(22)
    private String remark;
}
