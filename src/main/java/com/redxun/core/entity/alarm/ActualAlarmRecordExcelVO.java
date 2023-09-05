package com.redxun.core.entity.alarm;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.HeadFontStyle;
import lombok.Getter;
import lombok.Setter;
import org.apache.poi.ss.usermodel.Font;

/**
 * 实时报警导出
 */
@Getter
@Setter
@HeadFontStyle(color = Font.COLOR_NORMAL)
public class ActualAlarmRecordExcelVO {

    @ExcelProperty(value = "报警对象名称", index = 1)
    @ColumnWidth(25)
    private String objName;

    @ExcelProperty(value = "报警对象编码", index = 2)
    @ColumnWidth(25)
    private String objCode;

    @ExcelProperty(value = "报警类型", index = 3)
    @ColumnWidth(22)
    private String itemName;

    @ExcelProperty(value = "报警对象所在空间", index = 4)
    @ColumnWidth(22)
    private String spaceName;

    @ExcelProperty(value = "报警性质", index = 5)
    @ColumnWidth(22)
    private String nature;

    @ExcelProperty(value = "报警批注", index = 6)
    @ColumnWidth(40)
    private String comment;

    @ExcelProperty(value = "是否转工单", index = 7)
    @ColumnWidth(22)
    private String workorder;
    ;

    @ExcelProperty(value = "工单状态", index = 8)
    @ColumnWidth(15)
    private String orderStateDesc;

    @ExcelProperty(value = "报警状态", index = 9)
    @ColumnWidth(15)
    public String stateName;

    @ExcelProperty(value = "报警级别", index = 10)
    @ColumnWidth(13)
    private String levelName;

    @ExcelProperty(value = "是否重点关注", index = 11)
    @ColumnWidth(20)
    private String concernDesc;

    @ExcelProperty(value = "30天内累计", index = 12)
    @ColumnWidth(25)
    public Long alarmCount;

    //报警处理状态
    @ExcelIgnore
    private String treatStateName;

    //报警开始时间
    @ExcelIgnore
    private String triggerTime;

    //持续持续时间
    @ExcelIgnore
    private String durationTime;

}
