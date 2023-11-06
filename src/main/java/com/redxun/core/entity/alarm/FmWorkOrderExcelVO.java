package com.redxun.core.entity.alarm;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.HeadFontStyle;
import lombok.Getter;
import lombok.Setter;
import org.apache.poi.ss.usermodel.Font;

/**
 * 传感器数据上传excel解析类
 */
@Getter
@Setter
@HeadFontStyle(color = Font.COLOR_NORMAL)
public class FmWorkOrderExcelVO {

	@ExcelIgnore
	private String orderId;	// 工单ID
	
	@ExcelIgnore
	private String orderFromId;	// 工单来源ID
	
	@ExcelProperty(value = "工单编号", index=0)
	private String woNumber;

	@ExcelProperty(value = "工单名称", index=1)
	private String woName;
	
	@ExcelIgnore
	private String orderType;	// 工单类型ID
	
	@ColumnWidth(30)
	@ExcelProperty(value = "工单类型", index=2)
	private String orderTypeName; 	// 工单类型
	
	@ExcelIgnore
	private String orderState;	// 工单状态ID
	
	@ExcelProperty(value = "工单状态", index=3)
	private String orderStateName;
	
	@ColumnWidth(30)
	@ExcelProperty(value = "工作事项", index=4)
	private String summary; // 工单事项
	
	@ColumnWidth(20)
	@ExcelProperty(value = "创建时间", index=5)
	private String createTime; // 要求开始时间
	
	@ColumnWidth(20)
	@ExcelProperty(value = "要求开始时间", index=6)
	private String askStartTime; // 要求开始时间
	
	@ColumnWidth(20)
	@ExcelProperty(value = "要求完成时间", index=7)
	private String askEndTime;

	@ColumnWidth(20)
	@ExcelProperty(value = "实际完成时间", index=8)
	private String realFinishTime; // 要求开始时间
	
	@ColumnWidth(20)
	@ExcelProperty(value = "执行人", index=9)
	private String executeNames; // 执行人
	
	@ColumnWidth(20)
	@ExcelProperty(value = "持续时间（天）", index=10)
	private double duration; // 持续时间
	
	@ExcelIgnore
	private String workType;	// 工作类型编码
	
	@ExcelIgnore
	private String workTypeName;	// 工作类型名称
}