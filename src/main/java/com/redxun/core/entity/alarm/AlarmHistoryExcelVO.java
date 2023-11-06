package com.redxun.core.entity.alarm;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.HeadFontStyle;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import org.apache.poi.ss.usermodel.Font;

import java.io.Serializable;

/**
 * 历史报警存ES，实时报警不会存，后续若有需要在设计
 */
@Getter
@Setter
@HeadFontStyle(color = Font.COLOR_NORMAL)
public class AlarmHistoryExcelVO implements Serializable {

	private static final long serialVersionUID = 9029390042389810192L;

    @ExcelProperty(value = "报警对象名称",index = 0)
    @ApiModelProperty(value = "报警对象名称")
    @ColumnWidth(25)
    private String objName;

    /** 对象本地编码 */
    @ExcelProperty(value = "报警对象编码",index = 1)
    @ApiModelProperty(value = "报警对象编码")
    @ColumnWidth(25)
    private String objCode;

    /**
     * 类型名称
     */
    @ExcelProperty(value = "报警类型", index = 2)
    @ApiModelProperty(value = "报警类型")
    @ColumnWidth(25)
    private String itemName;

    /*    */
    /**
     * 空间名称
     *//*
    @ExcelProperty(value = "报警对象所在空间",index = 3)
    @ApiModelProperty(value = "报警对象所在空间")
    @ColumnWidth(25)
    private String spaceName;*/

    @ExcelProperty(value = "报警开始时间", index = 3)
    @ApiModelProperty(value = "报警开始时间")
    @ColumnWidth(25)
    private String triggerTime;

    @ExcelProperty(value = "报警结束时间", index = 4)
    @ApiModelProperty(value = "报警结束时间")
    @ColumnWidth(25)
    private String endTime;

    @ExcelProperty(value = "报警持续时间", index = 5)
    @ApiModelProperty(value = "报警持续时间")
    @ColumnWidth(20)
    private String durationTime;

/*    @ExcelProperty(value = "报警状态", index = 7)
    @ApiModelProperty(value = "报警状态")
    @ColumnWidth(20)
    private String stateName;*/

    @ExcelProperty(value = "报警性质", index = 6)
    @ApiModelProperty(value = "报警性质")
    @ColumnWidth(20)
    private String natureName;

    /**
     * 批注
     */
    @ExcelProperty(value = "报警批注", index = 7)
    @ApiModelProperty(value = "报警批注")
    @ColumnWidth(50)
    private String comment;

    @ExcelProperty(value = "是否转工单", index = 8)
    @ApiModelProperty(value = "是否转工单")
    @ColumnWidth(20)
    private String autoToWorkOrderName;

    @ExcelProperty(value = "报警级别", index = 9)
    @ApiModelProperty(value = "报警级别")
    @ColumnWidth(20)
    private String levelName;

    @ExcelProperty(value = "报警来源", index = 10)
    @ApiModelProperty(value = "报警来源")
    @ColumnWidth(20)
    private String alarmSourceDesc;

    @ExcelProperty(value = "是否重点关注", index = 11)
    @ApiModelProperty(value = "是否重点关注")
    @ColumnWidth(20)
    private String concernName;

    @ExcelProperty(value = "30天内累计", index = 12)
    @ApiModelProperty(value = "30天内累计")
    @ColumnWidth(20)
    private Long alarmInfoCount;
}