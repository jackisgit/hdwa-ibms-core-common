package com.redxun.core.util.date;

import org.apache.commons.lang3.StringUtils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * 日期工具类
 */
public class DateUtils {

    public static final String FMT_YYYY_MM_DD_HH_MM_SS = "yyyy-MM-dd HH:mm:ss";
    public static final String FMT_YYYY_I_MM_I_DD_HH_MM_SS = "yyyy/MM/dd HH:mm:ss";
    public static final String FMT_YYYY_CN_MM_CN_DD_CN_HH_MM = "yyyy年MM月dd日 HH:mm";
    public static final String FMT_YYYY_CN_MM_CN_DD_CN = "yyyy年MM月dd日";
    public static final String FMT_HH_MM_SS = "HH:mm:ss";
    public static final String FMT_YYYY_MM_DD_HH_MM = "yyyy-MM-dd HH:mm";
    public static final String FMT_YYYY = "yyyy";
    public static final String FMT_MMDD = "MMDD";
    public static final String FMT_MM_DD = "MM-DD";
    public static final String FMT_YYYYMMDD = "yyyyMMdd";
    public static final String FMT_YYYYMM = "yyyyMM";
    public static final String FMT_YYYY_MM_DD = "yyyy-MM-dd";
    public static final String FMT_YYYYMMDDHHMM = "yyyyMMddHHmm";
    public static final String FMT_YYYYMMDDHHMMSS = "yyyyMMddHHmmss";

    // 日期格式化
    private static DateFormat dateFormat = null;

    // 时间格式化
    private static DateFormat dateTimeFormat = null;

    // 时间格式化
    private static DateFormat dateTimeFullFormat = null;

    private static DateFormat timeFormat = null;

    private static Calendar gregorianCalendar = null;

    /**
     * 中国实行夏令时的开始时间1986504
     */
    private static final Long startDayLightTime = 515433600000L;
    /**
     * 中国实行夏令时的结束时间19910914
     */
    private static final Long endDayLightTime = 684860400000L;

    /**
     * 夏令时偏移时间 1 小时
     */
    private static final Long dayLightOffsetTime = 60 * 60 * 1000L;

    static {
        dateFormat = new SimpleDateFormat(FMT_YYYY_MM_DD);
        dateTimeFormat = new SimpleDateFormat(FMT_YYYY_MM_DD_HH_MM_SS);
        dateTimeFullFormat = new SimpleDateFormat(FMT_YYYYMMDDHHMMSS);
        timeFormat = new SimpleDateFormat(FMT_HH_MM_SS);
        gregorianCalendar = new GregorianCalendar();
    }

    /**
     * 返回当前周的开始时间
     *
     * @return Date
     */
    public static Date getCurrentWeekDateBegin(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int dateBegin = calendar.getActualMinimum(Calendar.DAY_OF_WEEK);
        calendar.set(Calendar.DAY_OF_WEEK, dateBegin);
        return calendar.getTime();
    }

    /**
     * 返回当前周的结束时间
     *
     * @return Date
     */
    public static Date getCurrentWeekDateEnd(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int dateEnd = calendar.getActualMaximum(Calendar.DAY_OF_WEEK);
        calendar.set(Calendar.DAY_OF_WEEK, dateEnd);
        return calendar.getTime();
    }

    /**
     * 日期格式化yyyy-MM-dd
     *
     * @param date
     * @return
     */
    public static Date formatDate(String date, String format) {
        try {
            return new SimpleDateFormat(format).parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 日期格式化yyyy-MM-dd
     *
     * @param date
     * @return
     */
    public static String getDateFormat(Date date) {
        return dateFormat.format(date);
    }

    /**
     * 日期格式化yyyy-MM-dd HH:mm:ss
     *
     * @param date
     * @return
     */
    public static String getDateTimeFormat(Date date) {
        return dateTimeFormat.format(date);
    }

    /**
     * 日期格式化yyyyMMddHHmmss
     *
     * @param date
     * @return
     */
    public static String getDateTimeFULLFormat(Date date) {
        return dateTimeFullFormat.format(date);
    }

    /**
     * 时间格式化
     *
     * @param date
     * @return HH:mm:ss
     */
    public static String getTimeFormat(Date date) {
        return timeFormat.format(date);
    }

    /**
     * 日期格式化
     *
     * @param date
     * @param
     * @return
     */
    public static String getDateFormat(Date date, String formatStr) {
        if (StringUtils.isNotBlank(formatStr)) {
            return new SimpleDateFormat(formatStr).format(date);
        }
        return null;
    }

    /**
     * 日期格式化
     *
     * @param date
     * @return
     */
    public static Date getDateFormat(String date) {
        try {
            return dateFormat.parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 时间格式化
     *
     * @param date
     * @return
     */
    public static Date getDateTimeFormat(String date) {
        try {
            return dateTimeFormat.parse(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 获取当前日期(yyyy-MM-dd)
     *
     * @param
     * @return
     */
    public static Date getNowDate() {
        return DateUtils.getDateFormat(dateFormat.format(new Date()));
    }

    /**
     * 获取当前日期星期一日期
     *
     * @return date
     */
    public static Date getFirstDayOfWeek() {
        gregorianCalendar.setFirstDayOfWeek(Calendar.MONDAY);
        gregorianCalendar.setTime(new Date());
        gregorianCalendar.set(Calendar.DAY_OF_WEEK, gregorianCalendar.getFirstDayOfWeek()); // Monday
        return gregorianCalendar.getTime();
    }

    /**
     * 获取当前日期星期日日期
     *
     * @return date
     */
    public static Date getLastDayOfWeek() {
        gregorianCalendar.setFirstDayOfWeek(Calendar.MONDAY);
        gregorianCalendar.setTime(new Date());
        gregorianCalendar.set(Calendar.DAY_OF_WEEK, gregorianCalendar.getFirstDayOfWeek() + 6); // Monday
        return gregorianCalendar.getTime();
    }

    /**
     * 获取日期星期一日期
     *
     * @param
     * @return date
     */
    public static Date getFirstDayOfWeek(Date date) {
        if (date == null) {
            return null;
        }
        gregorianCalendar.setFirstDayOfWeek(Calendar.MONDAY);
        gregorianCalendar.setTime(date);
        gregorianCalendar.set(Calendar.DAY_OF_WEEK, gregorianCalendar.getFirstDayOfWeek()); // Monday
        return gregorianCalendar.getTime();
    }

    /**
     * 获取日期星期一日期
     *
     * @param
     * @return date
     */
    public static Date getLastDayOfWeek(Date date) {
        if (date == null) {
            return null;
        }
        gregorianCalendar.setFirstDayOfWeek(Calendar.MONDAY);
        gregorianCalendar.setTime(date);
        gregorianCalendar.set(Calendar.DAY_OF_WEEK, gregorianCalendar.getFirstDayOfWeek() + 6); // Monday
        return gregorianCalendar.getTime();
    }

    /**
     * 获取当前月的第一天
     *
     * @return date
     */
    public static Date getFirstDayOfMonth() {
        gregorianCalendar.setTime(new Date());
        gregorianCalendar.set(Calendar.DAY_OF_MONTH, 1);
        return gregorianCalendar.getTime();
    }

    /**
     * 获取月份的第一天
     *
     * @param date
     * @return
     */
    public static Long getBeginningDayOfMonth(Long date) {
        if (date == null || date <= 0) {
            return null;
        }
        Calendar time = Calendar.getInstance();
        time.setTimeInMillis(date);
        time.set(Calendar.DAY_OF_MONTH, 1);
        time.set(Calendar.HOUR_OF_DAY, 0);
        time.set(Calendar.MINUTE, 0);
        time.set(Calendar.SECOND, 0);
        time.set(Calendar.MILLISECOND, 0);
        return time.getTimeInMillis();
    }

    /**
     * 获取月份的最后一天的最后时刻23：59：59
     *
     * @param date
     * @return
     */
    public static Long getLastSecondDayOfMonth(Long date) {
        if (date == null || date <= 0) {
            return null;
        }
        Calendar time = Calendar.getInstance();
        time.setTimeInMillis(date);
        time.set(Calendar.DAY_OF_MONTH, 1);
        time.add(Calendar.MONTH, 1);
        time.add(Calendar.DAY_OF_MONTH, -1);
        time.set(Calendar.HOUR_OF_DAY, 23);
        time.set(Calendar.MINUTE, 59);
        time.set(Calendar.SECOND, 59);
        time.set(Calendar.MILLISECOND, 0);
        return time.getTimeInMillis();
    }

    /**
     * 获取当前月的最后一天
     *
     * @return
     */
    public static Date getLastDayOfMonth() {
        gregorianCalendar.setTime(new Date());
        gregorianCalendar.set(Calendar.DAY_OF_MONTH, 1);
        gregorianCalendar.add(Calendar.MONTH, 1);
        gregorianCalendar.add(Calendar.DAY_OF_MONTH, -1);
        return gregorianCalendar.getTime();
    }

    /**
     * 获取指定月的第一天
     *
     * @param date
     * @return
     */
    public static Date getFirstDayOfMonth(Date date) {
        gregorianCalendar.setTime(date);
        gregorianCalendar.set(Calendar.DAY_OF_MONTH, 1);
        return gregorianCalendar.getTime();
    }

    public static Date getFirstDayOfYear(Date date) {
        gregorianCalendar.setTime(date);
        gregorianCalendar.set(Calendar.DAY_OF_YEAR, 1);
        return gregorianCalendar.getTime();
    }

    /**
     * 获取指定月的最后一天
     *
     * @param date
     * @return
     */
    public static Date getLastDayOfMonth(Date date) {
        gregorianCalendar.setTime(date);
        gregorianCalendar.set(Calendar.DAY_OF_MONTH, 1);
        gregorianCalendar.add(Calendar.MONTH, 1);
        gregorianCalendar.add(Calendar.DAY_OF_MONTH, -1);
        return gregorianCalendar.getTime();
    }

    /**
     * 获取日期前一天
     *
     * @param date
     * @return
     */
    public static Date getDayBefore(Date date) {
        gregorianCalendar.setTime(date);
        int day = gregorianCalendar.get(Calendar.DATE);
        gregorianCalendar.set(Calendar.DATE, day - 1);
        return gregorianCalendar.getTime();
    }

    /**
     * 获取日期后一天
     *
     * @param date
     * @return
     */
    public static Date getDayAfter(Date date) {
        gregorianCalendar.setTime(date);
        int day = gregorianCalendar.get(Calendar.DATE);
        gregorianCalendar.set(Calendar.DATE, day + 1);
        return gregorianCalendar.getTime();
    }

    /**
     * 获取当前年
     *
     * @return
     */
    public static int getNowYear() {
        Calendar d = Calendar.getInstance();
        return d.get(Calendar.YEAR);
    }

    /**
     * 获取当前月份
     *
     * @return
     */
    public static int getNowMonth() {
        Calendar d = Calendar.getInstance();
        return d.get(Calendar.MONTH) + 1;
    }

    /**
     * 获取当月天数
     *
     * @return
     */
    public static int getNowMonthDay() {
        Calendar d = Calendar.getInstance();
        return d.getActualMaximum(Calendar.DATE);
    }

    /**
     * 获取时间段的每一天
     *
     * @param startDate
     * @param endDate
     * @return 日期列表
     * @code 如果endDate的小时数 <  startDate的小时数，endDate所在的日期就不会在List中
     */
    public static List<Date> getEveryDay(Date startDate, Date endDate) {
        if (startDate == null || endDate == null) {
            return null;
        }
        // 格式化日期(yy-MM-dd)
        startDate = DateUtils.getDateFormat(DateUtils.getDateFormat(startDate));
        endDate = DateUtils.getDateFormat(DateUtils.getDateFormat(endDate));
        List<Date> dates = new ArrayList<Date>();
        gregorianCalendar.setTime(startDate);
        dates.add(gregorianCalendar.getTime());
        while (gregorianCalendar.getTime().compareTo(endDate) < 0) {
            // 加1天
            gregorianCalendar.add(Calendar.DAY_OF_MONTH, 1);
            dates.add(gregorianCalendar.getTime());
        }
        return dates;
    }

    /**
     * 获取时间段的每一天第一秒
     *
     * @param startDate
     * @param endDate
     * @return 日期列表
     */
    public static List<Date> getFirstSecondOfEveryDay(Long startDate, Long endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(startDate);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);

        List<Date> dates = new ArrayList<Date>();
        gregorianCalendar.setTimeInMillis(cal.getTimeInMillis());
        while (gregorianCalendar.getTimeInMillis() < endDate) {
            dates.add(gregorianCalendar.getTime());
            // 加1天
            gregorianCalendar.add(Calendar.DAY_OF_MONTH, 1);
        }
        return dates;
    }


    /**
     * 获取时间段内每一天的数据
     *
     * @param startDate
     * @param endDate
     * @return
     */
    public static List<Long> getEveryDayOfTime(Long startDate, Long endDate) {
        if (startDate == null || endDate == null) {
            return new ArrayList<>();
        }
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(startDate);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        List<Long> dates = new ArrayList<Long>();
        while (cal.getTimeInMillis() < endDate) {
            dates.add(cal.getTimeInMillis());
            // 加1天
            cal.add(Calendar.DAY_OF_MONTH, 1);
        }
        return dates;
    }


    /**
     * 获取提前多少个月
     *
     * @param monty
     * @return
     */
    public static Date getFirstMonth(int monty) {
        Calendar c = Calendar.getInstance();
        c.add(Calendar.MONTH, -monty);
        return c.getTime();
    }

    /**
     * 获取当天剩余秒数
     *
     * @return
     */
    public static int getTodaySurplusSeconds() {
        Calendar curDate = Calendar.getInstance();
        Calendar tommorowDate = new GregorianCalendar(curDate
                .get(Calendar.YEAR), curDate.get(Calendar.MONTH), curDate
                .get(Calendar.DATE) + 1, 0, 0, 0);
        return (int) (tommorowDate.getTimeInMillis() - curDate.getTimeInMillis()) / 1000;
    }

    /**
     * 供 oc OrderInServiceImpl#generateQueryNewestOrderRsp 使用
     * 获取两个时间戳相隔天数，不足整天按照向上取整
     *
     * @param beginMilliseconds
     * @param endMilliseconds
     * @return 相差天数
     */
    public static int betweenDays(long beginMilliseconds, long endMilliseconds) {
        long betweenDate = endMilliseconds - beginMilliseconds;
        long millisecondsPerDay = 1000 * 60 * 60 * 24;
        long days = betweenDate / millisecondsPerDay;
        if (betweenDate % millisecondsPerDay > 0) {
            days += 1;
        }
        return (int) days;
    }


    /**
     * 获取两个时间戳相隔效时数
     *
     * @param beginMilliseconds
     * @param endMilliseconds
     */
    public static long betweenHours(long beginMilliseconds, long endMilliseconds) {
        Instant begin = new Date(beginMilliseconds).toInstant();
        Instant end = new Date(endMilliseconds).toInstant();
        Duration duration = Duration.between(begin, end);
        return duration.toHours();
    }

    /**
     * 获取两个时间戳相隔小时数
     *
     * @param begin
     * @param end
     * @return
     */
    public static int daysBetween(long begin, long end) {
        int days = Integer.valueOf(String.valueOf(((end / 1000) - (begin / 1000)) / 60 / 60));
        return days;
    }

    /**
     * 获取两个时间戳相隔分钟数
     *
     * @param begin
     * @param end
     * @return
     */
    public static int minutesBetween(long begin, long end) {
        long minutes = (end / 1000) - (begin / 1000);
        minutes = minutes % 60 > 0 ? (minutes / 60 + 1) : minutes / 60;
        return (int) minutes;
    }

    /**
     * 将时间戳转换为时间,不满一分钟算一分钟
     */
    public static String stampToDate(long s) {
        String res;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date(s);
        res = simpleDateFormat.format(date);
        return res;
    }

    /**
     * 将时间戳转换为时间（通用）
     */
    public static String stampToDateByYearDayMon(long s, String format) {
        String res;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(format);
        Date date = new Date(s);
        res = simpleDateFormat.format(date);
        return res;
    }

    /**
     * 将时间转换成时间戳
     *
     * @return
     */
    public static Long dateToStamp(String time) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date dateStart = null;
        try {
            dateStart = simpleDateFormat.parse(time);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return dateStart.getTime();
    }

    /**
     * 返回data所在天的最后一秒的时间
     *
     * @param data
     * @return
     */
    public static long getLastSecondOneDay(long data) {
        long result = 0L;
        String res;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = new Date(data);
        res = simpleDateFormat.format(date);
        res = res + " 23:59:59";
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            Date date2 = simpleDateFormat2.parse(res);
            result = date2.getTime();
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return result;
    }

    public static long getFirstSecondOneDay(long data) {
        Calendar cal = Calendar.getInstance();
        //使用时间戳，如果使用Date 1970年以前的日期会有问题
        cal.setTimeInMillis(data);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    /**
     * 获取一天的最开始时间00：00：00
     *
     * @param dateStamp
     * @return
     */
    public static Date getBeginingOfDateByTimeMillis(long dateStamp) {
        Calendar cal = Calendar.getInstance();
        //使用时间戳，如果使用Date 1970年以前的日期会有问题
        cal.setTimeInMillis(dateStamp);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /**
     * common→smop (待办任务计算截止时间使用)
     *
     * @param timeInMillis 时间戳
     * @return 下一个小时的第一秒
     * @author: liuxinaghua
     * @date: 2019-07-07 14:43
     */
    public static long getFirstSecondNextHour(long timeInMillis) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(timeInMillis);
        cal.add(Calendar.HOUR_OF_DAY, 1);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    public static String addDateMinutes(Date date, int x) {
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");// 24小时制
        if (date == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.MINUTE, x);// 24小时制
        date = cal.getTime();
        cal = null;
        return format.format(date);
    }

    public static Long addDateMinutes(Long date, int x) {
        if (date == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(date);
        cal.add(Calendar.MINUTE, x);// 24小时制
        return cal.getTimeInMillis();
    }

    public static Long addDateDays(Date date, int x) {
        SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHHmmss");// 24小时制
        if (date == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        cal.add(Calendar.DAY_OF_YEAR, x);
        return cal.getTimeInMillis();
    }

    /**
     * 给日期加/减天数
     *
     * @param date
     * @param x
     * @return
     */
    public static Long addDays(Long date, int x) {
        if (date == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(date);
        cal.add(Calendar.DAY_OF_YEAR, x);
        return cal.getTimeInMillis();
    }

    public static Long addDateHours(Date date, int x) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.HOUR_OF_DAY, x);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        cal.add(Calendar.DAY_OF_YEAR, 0);
        return cal.getTimeInMillis();
    }

    /**
     * 判断该日期是否是该月的第一天
     *
     * @param date 需要判断的日期
     * @return
     */
    public static boolean isFirstDayOfMonth(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        System.out.println(calendar.get(Calendar.MONTH));
        return calendar.get(Calendar.DAY_OF_MONTH) == 1;
    }

    /**
     * 字符创时间转毫秒
     *
     * @param strDate
     * @param format
     * @return
     */
    public static long fromDateStringToLong(String strDate, String format) {
        Date date = null;   //定义时间类型
        SimpleDateFormat inputFormat = new SimpleDateFormat(format);
        try {
            date = inputFormat.parse(strDate); //将字符型转换成日期型
        } catch (Exception e) {
            e.printStackTrace();
        }
        return date.getTime();   //返回毫秒数
    }

    /**
     * 获取两个日期相差时间（天、小时、分钟）
     *
     * @param start
     * @param end
     * @return
     */
    public static String timesBetween(Date start, Date end) {
        long l = end.getTime() - start.getTime();
        long day = l / (24 * 60 * 60 * 1000);
        long hour = (l / (60 * 60 * 1000) - day * 24);
        long min = ((l / (60 * 1000)) - day * 24 * 60 - hour * 60);
        return day + "天" + hour + "小时" + min + "分钟";
    }


    /**
     * 获取两个日期相差时间（天、小时、分钟）为0不显示
     *
     * @param start
     * @param end
     * @return
     */
    public static String timesBetweenNotNull(Date start, Date end) {
        long l = end.getTime() - start.getTime();
        long day = l / (24 * 60 * 60 * 1000);
        long hour = (l / (60 * 60 * 1000) - day * 24);
        long min = ((l / (60 * 1000)) - day * 24 * 60 - hour * 60);
        //只有0天0时0分用 忽略day\hour\min不为0的情况
        long second = l / 1000;
        String overTime = "";
        if (day != 0 && hour != 0 && min != 0)
            overTime = day + "天" + hour + "小时" + min + "分钟";
        if (day == 0)
            overTime = hour + "小时" + min + "分钟";
        if (hour == 0)
            overTime = day + "天" + min + "分钟";
        if (min == 0)
            overTime = day + "天" + hour + "小时";
        if (day == 0 && hour == 0)
            overTime = min + "分钟";
        if (day == 0 && min == 0)
            overTime = hour + "小时";
        if (hour == 0 && min == 0)
            overTime = day + "天";
        if (day == 0 && hour == 0 && min == 0 && second != 0) {
            overTime = second + "秒";
        }
        return overTime;
    }

    /**
     * 获取两个日期相差时间 (小时,分钟) 为0不显示
     *
     * @param start
     * @param end
     * @return
     */
    public static String getHoursMin(Long start, Long end) {
        int minutes = DateUtils.minutesBetween(start, end);
        int hour = minutes / 60;
        int min = minutes - hour * 60;
        String overTime = "";
        if (hour != 0 && min != 0)
            overTime = hour + "小时" + min + "分钟";
        if (hour == 0)
            overTime = min + "分钟";
        if (min == 0)
            overTime = hour + "小时";
        if (hour == 0 && min == 0)
            overTime = "1分钟";
        return overTime;
    }

    /**
     * 根据当前时间 获取前一天或后一天具体时间 时间戳
     *
     * @param i    //当前日期    1.前一天；2.后一天
     * @param now  当前时间
     * @param time H       范围起/止
     * @return
     */
    public static Long getBeOrAfterByTime(int i, Long now, String time) {

        String nightTimeYear = DateUtils.stampToDate(now).substring(0, 4);//年
        String nightTimeStrM = DateUtils.stampToDate(now).substring(5, 7);//月
        String nightTime = DateUtils.stampToDate(now).substring(8, 10);
        ;//日

        int moth = Integer.valueOf(nightTimeStrM);
        int day1 = Integer.valueOf(nightTime);
        String day = "";
        String mmonth = "";

        if (i == 1) { //前一天
            if (day1 <= 1) {
                day1 = 31;
                if (moth <= 1) {//月-1
                    moth = 12;
                } else {
                    moth -= 1;
                }
            } else {
                day1 -= 1;
            }
        } else if (i == 2) { //后一天
            if (day1 >= 31) {
                day1 = 01;
                if (moth >= 12) {//月+1
                    moth = 1;
                } else {
                    moth += 1;
                }
            } else {
                day1 += 1;
            }
        }

        if (day1 < 10) {
            day = "0" + String.valueOf(day1);
        } else {
            day = String.valueOf(day1);
        }
        if (moth < 10) {
            mmonth = "0" + String.valueOf(moth);
        } else {
            mmonth = String.valueOf(moth);
        }
        nightTime = nightTimeYear + "-" + mmonth + "-" + day + " " + time + ":00"; // 获得前一天/后一天夜间服务时间范围（起/止）
        return DateUtils.dateToStamp(nightTime);
    }


    public static String date2Str(Date date, String format) {

        return date2Str(LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault()), format);
    }

    public static String date2Str(LocalDateTime localDateTime, String format) {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return localDateTime.format(formatter);
    }

    public static Date timestamp2Date(Long timestamp) {

        if (timestamp == null) {
            return null;
        }
        return new Date(timestamp);
    }

    /**
     * 获取今年第一天
     */
    public static Long getCurrentYearFirstDay() {
        Calendar currCal = Calendar.getInstance();
        int currentYear = currCal.get(Calendar.YEAR);
        currCal.clear();
        currCal.set(Calendar.YEAR, currentYear);
        return DateUtil.DateToTimestamp(currCal.getTime());
    }


    /**
     * 判断夏令时，只针对中国实行开始时间和结束时间
     *
     * @param time
     * @return
     */
    private static Long getDayLightTime(Long time) {
        if (time < startDayLightTime) {
            return time;
        }
        if (time > endDayLightTime) {
            return time;
        }
        //设置时区为CST,因为GMT+8:00已取消了夏令时，通过api判断不了夏令时
        TimeZone cstTime = TimeZone.getTimeZone("CST");
        Calendar cstCal = Calendar.getInstance(cstTime);
        Date date = new Date(time);
        boolean isDayLight = cstTime.useDaylightTime() && cstTime.inDaylightTime(date);
        //如果是夏令时，时间会比当前时间晚1个小时
        if (isDayLight) {
            return time + dayLightOffsetTime;
        }
        return time;
    }

    /**
     * 获取一天的最开始时间00：00：00
     *
     * @param dateStamp
     * @return
     */
    public static Date getStartOfDateByDayLight(long dateStamp) {
        Calendar cal = Calendar.getInstance();
        //使用时间戳，如果使用Date 1970年以前的日期会有问题
        Long convertTime = getDayLightTime(dateStamp);
        cal.setTimeInMillis(convertTime);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    /**
     * 将字符串转换成时间戳
     *
     * @return
     */
    public static Long stringToStamp(String time) {
        if (StringUtils.isNotEmpty(time)) {
            SimpleDateFormat simpleDateFormat = null;
            if (time.length() == FMT_YYYY_MM_DD_HH_MM_SS.length()) {
                simpleDateFormat = new SimpleDateFormat(FMT_YYYY_MM_DD_HH_MM_SS);
            }
            if (time.length() == FMT_YYYY_MM_DD.length()) {
                simpleDateFormat = new SimpleDateFormat(FMT_YYYY_MM_DD);
            }
            try {
                return simpleDateFormat.parse(time).getTime();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }


    /**
     * 威助手用
     * 判断当天是否是工作时间 工作时间 8：00-17：30
     *
     * @param date 时间
     * @return 非工作时间：false;工作时间：true
     */
    public static boolean isWorkTime(Date date) {
        boolean result = false;

        Calendar c = Calendar.getInstance();
        c.setTime(date);
        //周末直接为非工作时间
//        if (c.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY || c.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
//            return false;
//        } else {//周内9点到17:30为工作时间
        int hour = c.get(Calendar.HOUR_OF_DAY);
        int minute = c.get(Calendar.MINUTE);
        if (hour < 8 || (hour == 17 && minute > 30) || hour >= 18) {
            return false;
        } else {
            return true;
        }
//        }
    }

    /**
     * 威助手用
     * 非工作时间获取最近的工作时间 工作时间 8：00-17：30
     *
     * @param date 时间
     * @return 返回处理后时间，格式：yyyy-MM-dd HH:mm:ss
     */
    public static Date getWorkTime(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        if (isWorkTime(date)) {
            return date;
        }
//        //如果是周日最近的工作日为周五，日期减去2
//        if (c.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
//            c.add(Calendar.DAY_OF_MONTH, -2);
//        }
//        //如果是周六最近的工作日为周五，日期减去1
//        else if (c.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
//            c.add(Calendar.DAY_OF_MONTH, -1);
//        }
//        //如果是周一，并且为早上9点之前，最近的工作日为周五，日期减去3
//        else if (c.get(Calendar.DAY_OF_WEEK) == Calendar.MONDAY) {
//            int hour = c.get(Calendar.HOUR_OF_DAY);
//            if (hour < 9) {
//                c.add(Calendar.DAY_OF_MONTH, -3);
//            }
//        }else{
//            int hour = c.get(Calendar.HOUR_OF_DAY);
//            if (hour < 9) {
//                c.add(Calendar.DAY_OF_MONTH, -1);
//            }
//        }

        int hour = c.get(Calendar.HOUR_OF_DAY);
        if (hour <= 8 && hour >= 0) {
            c.add(Calendar.DAY_OF_MONTH, 0);
        } else {
            c.add(Calendar.DAY_OF_MONTH, 1);
        }

        c.set(Calendar.HOUR_OF_DAY, 8);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        return c.getTime();
    }

    /**
     * 2020-11-06 17:05:00
     * 截取日期的 时：分：秒
     */
    public static String dateToString(String date) {
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date d1 = null;
        try {
            d1 = sdf2.parse(date);
            String[] strNow3 = new SimpleDateFormat("HH:mm:ss").format(d1).toString().split(":");
            return strNow3[0] + ":" + strNow3[1];
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String dateTimeToHourMin(String dateTime) {
        return dateTime.substring(0, 2) + ":" + dateTime.substring(2, 4);
    }

    // 获取当前时间的指定格式
    public static String formatNow(String pattern) {
        return format(LocalDateTime.now(), pattern);
    }

    /**
     * 格式化LocalDateTime为指定格式 字符串
     *
     * @param pattern 格式
     * @return 日期字符串
     */
    public static String format(LocalDateTime time, String pattern) {
        return time.format(DateTimeFormatter.ofPattern(pattern));
    }

    public static String formatDateToStr(Integer minutes, String dateTime, String fromDateFormat, String toDateFormat) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(fromDateFormat);
        LocalDateTime localDateTime = LocalDateTime.parse(dateTime, formatter);
        if (minutes != null && minutes != 0) {
            localDateTime = localDateTime.plusMinutes(minutes);
        }
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern(toDateFormat);
        return formatter1.format(localDateTime);
    }

    public static boolean isAfter(String data, String afterData, String format) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(format);
        LocalDateTime localDate = LocalDateTime.parse(data, dateTimeFormatter);
        LocalDateTime afterDate = LocalDateTime.parse(afterData, dateTimeFormatter);
        return localDate.isAfter(afterDate);
    }

    public static boolean isBefore(String data, String before, String format) {
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(format);
        LocalDateTime localDate = LocalDateTime.parse(data, dateTimeFormatter);
        LocalDateTime afterDate = LocalDateTime.parse(before, dateTimeFormatter);
        return localDate.isBefore(afterDate);
    }

    public static Date parseDate(String pattern, String str) throws ParseException {
        Date date = (new SimpleDateFormat(pattern)).parse(str);
        return date;
    }

    public static String formatStr(String pattern, Date date) {
        String str = (new SimpleDateFormat(pattern)).format(date);
        return str;
    }

//    public static void main(String [] args) {
////        gregorianCalendar.setTimeInMillis(System.currentTimeMillis());
////        System.out.println(gregorianCalendar.getTime());
////        gregorianCalendar.add(Calendar.DAY_OF_MONTH,22);
////        System.out.println(gregorianCalendar.getTime());
////        gregorianCalendar.add(Calendar.DAY_OF_MONTH,1);
////        System.out.println(gregorianCalendar.getTime());
//
////        System.out.println(stringToStamp("2020-02-20 10:10:99"));
//        System.out.println(getWorkTime(new Date(stringToStamp("2020-02-29 18:10:99"))));
//    }

}