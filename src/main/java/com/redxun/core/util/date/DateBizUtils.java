package com.redxun.core.util.date;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

/**
 * 业务-日期工具类
 * @author: zhenhua.xu
 * @date: 2019/11/6 11:48
 * @Description:
 */
public class DateBizUtils {

    private static final String YYYY_MM_DD_HH_MM = "yyyy-MM-dd HH:mm";

    private static final String MM_DD_HH_MM      = "MM-dd HH:mm";

    private DateBizUtils() {
    }

    public static final String HH_MM = "HH:mm";

    public static final String  FMT_YYYY_CN_MM_CN_DD_CN_HH_MM = "yyyy年MM月dd日 HH:mm";

    /**
     * 帖子/活动 发布时间 显示处理
     * @param date
     * @return
     */
    public static String dateChange(Long date, String format) {

        return getStringDate(DateUtils.timestamp2Date(date), HH_MM, format);
    }

    /**
     * 帖子/评论 发布时间 显示处理
     * @param date
     * @return
     */
    public static String calc(Date date) {
        // bs 一直修改需求的 产品人
        return getStringDate(date, HH_MM, YYYY_MM_DD_HH_MM);
    }

    static String getStringDate(Date date, String yyyyMmDdHhMm, String yyyyMmDdHhMm2) {
        if (date == null) {
            return "";
        }
        LocalDateTime now = LocalDateTime.now();

        LocalDateTime time = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

        Duration duration = Duration.between(time, now);

        long minutes = duration.toMinutes();
        if (minutes <= 60) {
            return (minutes <= 0 ? 1 : minutes) + "分钟前";
        }
        LocalDateTime beginTime = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);

        if (beginTime.isBefore(time)) {
            return "今天 " + time.format(DateTimeFormatter.ofPattern(yyyyMmDdHhMm));
        }
        Duration between = Duration.between(time, beginTime);

        if (between.toMinutes() < 24 * 60) {
            return "昨天 " + time.format(DateTimeFormatter.ofPattern(yyyyMmDdHhMm));
        }
        if (24 * 60 <= between.toMinutes() && between.toMinutes() < 24 * 60 * 365) {
            Calendar dateTime = Calendar.getInstance();
            dateTime.setTime(date);
            if (now.getYear() < dateTime.get(Calendar.YEAR)) {
                return time.format(DateTimeFormatter.ofPattern(MM_DD_HH_MM));
            } else {
                return time.format(DateTimeFormatter.ofPattern(yyyyMmDdHhMm2));
            }
        } else {
            return time.format(DateTimeFormatter.ofPattern(yyyyMmDdHhMm2));
        }
    }

}
