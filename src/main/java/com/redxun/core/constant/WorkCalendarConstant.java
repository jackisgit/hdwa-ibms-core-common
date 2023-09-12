package com.redxun.core.constant;

import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * 工作历常量类
 * </p>
 *
 * @author chenxin
 * @since 2023/9/6
 */
public class WorkCalendarConstant {

    /**
     * day of week
     */
    public static final Map<Integer, String> DAY_OF_WEEK = new HashMap<>();

    static {
        DAY_OF_WEEK.put(1, "一");
        DAY_OF_WEEK.put(2, "二");
        DAY_OF_WEEK.put(3, "三");
        DAY_OF_WEEK.put(4, "四");
        DAY_OF_WEEK.put(5, "五");
        DAY_OF_WEEK.put(6, "六");
        DAY_OF_WEEK.put(7, "日");
    }

}