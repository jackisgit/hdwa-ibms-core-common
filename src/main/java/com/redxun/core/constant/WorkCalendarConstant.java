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
     * 日期正则表达式，格式：yyyyMMdd
     */
    public static final String DATE_REG_YYYYMMDD = "(([0-9]{3}[1-9]|[0-9]{2}[1-9][0-9]{1}|[0-9]{1}[1-9][0-9]{2}|[1-9][0-9]{3})(((0[13578]|1[02])(0[1-9]|[12][0-9]|3[01]))|((0[469]|11)(0[1-9]|[12][0-9]|30))|(02(0[1-9]|[1][0-9]|2[0-8]))))|((([0-9]{2})(0[48]|[2468][048]|[13579][26])|((0[48]|[2468][048]|[3579][26])00))0229)";

    /**
     * 日期正则表达式，格式：hhmmss
     */
    public static final String DATE_REG_HHMMSS = "[0-2][0-9][0-6][0-9][0-6][0-9]";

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