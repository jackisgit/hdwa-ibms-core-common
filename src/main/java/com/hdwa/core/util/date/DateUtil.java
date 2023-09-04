package com.hdwa.core.util.date;

import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

/**
 *  时间与时间戳互相转化
 */
public class DateUtil {
    /**
     * 将时间戳转化为时间格式  格式: yyyy-MM-dd HH:mm:ss
     * @param timestampes  1555053010000L
     * @return
     */
   public static Date TimestampToDate(Long timestampes){
       String result = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(timestampes);
       return DateFormatUtil.parseDateTime(result);
    }

    /**
     * 将时间转为时间戳  毫秒 13位
     * @param date  2018-06-30 20:00:00
     * @return
     */
    public static Long DateToTimestamp(Date date){
        String dateStr = DateFormatUtil.formatDateTime(date);
        long timestamp = (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).parse(dateStr, new ParsePosition(0)).getTime();
        return timestamp;
    }

//    public static void main(String[] args) {
//        System.out.println(DateUtil.TimestampToDate(1555053010000L));
//        System.out.println(LocalDateTime.now());
//        System.out.println(new Date());
//        System.out.println(DateUtil.DateToTimestamp(new Date()));
//    }

}
