package com.redxun.core.util.alarm;

import org.springframework.stereotype.Component;

/**
 * 正则校验工具类
 **/
@Component
public class RegularCheckUtil {

    final static String REGEX_NUM_AND_LETTER = "^[A-Za-z0-9]+$"; // 只能是数字或字母
    final static String REGEX_LENGTH_30 = "^.{1,30}$"; // 长度只能1到30
    final static String REGEX_LENGTH_100 = "^.{1,100}$"; // 长度只能1到100
    final static String REGEX_PURE_NUM = "^[0-9]*$"; // 只能是数字

    /**
     * 只能是数字或字母
     *
     * @param str 需要校验的字符串
     * @return boolean
     */
    public static boolean onlyNumAndLetter(String str) {
        return str.matches(REGEX_NUM_AND_LETTER);
    }

    /**
     * 仅数字
     *
     * @param str 需要校验的字符串
     * @return boolean
     */
    public static boolean isPureNum(String str) {
        return str.matches(REGEX_PURE_NUM);
    }

    /**
     * 长度只能1到30
     *
     * @param str 需要校验的字符串
     * @return boolean
     */
    public static boolean limit30(String str) {
        return str.matches(REGEX_LENGTH_30);
    }

    /**
     * 长度只能1到100
     *
     * @param str 需要校验的字符串
     * @return boolean
     */
    public static boolean limit100(String str) {
        return str.matches(REGEX_LENGTH_100);
    }
}