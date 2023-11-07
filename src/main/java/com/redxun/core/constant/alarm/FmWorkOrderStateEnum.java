package com.redxun.core.constant.alarm;

import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 工单状态枚举
 */
@Getter
@AllArgsConstructor
public enum FmWorkOrderStateEnum {

    IN_POOL("2", "抢单中"),
    ASSIGN("3", "指派中"),
    INIT("4", "未开始"),
    EXECUTE("5", "执行中"),
    CHECK("6", "审核中"),
    EXPIRES_COMP("7", "延期完成"),
    NORMAL_COMP("8", "正常完成"),
    UNNORMAL_COMP("9", "异常结束"),
    DELETE("10", "已删除");

    private String type;
    private String desc;
    
    /**
     * 获取状态描述
     */
    public static String getOrderStateDesc(String orderState) {
    	if (StrUtil.isBlank(orderState)) {
    		return StrUtil.EMPTY;
		}
    	FmWorkOrderStateEnum[] values = FmWorkOrderStateEnum.values();
    	for (FmWorkOrderStateEnum fmWorkOrderStateEnum : values) {
    		if (fmWorkOrderStateEnum.getType().equals(orderState)) {
				return fmWorkOrderStateEnum.getDesc();
			}
		}
    	
    	return StrUtil.EMPTY;
    }
}