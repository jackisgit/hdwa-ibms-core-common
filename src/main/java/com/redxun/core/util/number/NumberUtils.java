package com.redxun.core.util.number;

import static java.util.regex.Pattern.compile;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NumberUtils extends org.apache.commons.lang3.math.NumberUtils {
    private static final int     DEF_DIV_SCALE = 10;
    private final static Pattern PATTERN       = compile("^(0.[0-9]{1,2})$|^(([1-9]{1}\\d*)(.[0-9]{1,2})?)$");
    private final static Logger  logger        = LoggerFactory.getLogger(NumberUtils.class);

    private NumberUtils() {
    }

    /**
     * 提供精确的加法运算。
     *
     * @param v1 被加数
     * @param v2 加数
     * @return 两个参数的和
     */
    public static BigDecimal add(BigDecimal v1, BigDecimal v2) {
        BigDecimal sum = new BigDecimal(0);
        // 设一个不为0的值
        if (v1 == null || v2 == null) {
            if (v1 == null && v2 == null) {
                return sum;
            }
            return v1 == null ? v2 : v1;
        }
        BigDecimal b1 = new BigDecimal(Double.toString(v1.doubleValue()));
        BigDecimal b2 = new BigDecimal(Double.toString(v2.doubleValue()));
        return b1.add(b2);
    }

    /**
     * 提供精确的减法运算。
     *
     * @param v1 被减数
     * @param v2 减数
     * @return 两个参数的差
     */
    public static BigDecimal sub(BigDecimal v1, BigDecimal v2) {
        BigDecimal b1 = new BigDecimal("0");
        if (v1 != null) {
            b1 = new BigDecimal(Double.toString(v1.doubleValue()));
        }
        BigDecimal b2 = new BigDecimal("0");
        if (v2 != null) {
            b2 = new BigDecimal(Double.toString(v2.doubleValue()));
        }
        return b1.subtract(b2);
    }

    /**
     * 比较两个数大小
     *
     * @param v1 第一个数字
     * @param v2 第二个数字
     * @return 大于 返回 1 、等于返回 0 、小于 返回 -1
     */
    public static int compare(BigDecimal v1, BigDecimal v2) {
        int intValue = 0;
        Double d1 = v1.doubleValue();
        Double d2 = v2.doubleValue();
        if (d1 > d2) {
            intValue = 1;
        }
        if (d1 == d2) {
            intValue = 0;
        }
        if (d1 < d2) {
            intValue = -1;
        }
        return intValue;
    }

    /**
     * 提供精确的乘法运算。
     *
     * @param v1 被乘数
     * @param v2 乘数
     * @return 两个参数的积
     */
    public static BigDecimal mul(BigDecimal v1, BigDecimal v2) {
        if (v1 == null || v2 == null) {
            return new BigDecimal(0);
        }
        BigDecimal b1 = new BigDecimal(Double.toString(v1.doubleValue()));
        BigDecimal b2 = new BigDecimal(Double.toString(v2.doubleValue()));
        return b1.multiply(b2);
    }

    /**
     * 提供精确的乘法运算。
     *
     * @param v1 被乘数
     * @param v2 乘数
     * @return 两个参数的积
     */
    public static BigDecimal mul(Long v1, BigDecimal v2) {
        if (v1 == null || v2 == null) {
            return new BigDecimal(0);
        }
        BigDecimal b1 = new BigDecimal(Double.toString(v1.doubleValue()));
        BigDecimal b2 = new BigDecimal(Double.toString(v2.doubleValue()));
        return b1.multiply(b2);
    }

    /**
     * 提供（相对）精确的除法运算，当发生除不尽的情况时，精确到 小数点以后10位，以后的数字四舍五入。
     *
     * @param v1 被除数
     * @param v2 除数
     * @return 两个参数的商
     */
    public static BigDecimal div(BigDecimal v1, BigDecimal v2) {
        return div(v1, v2, DEF_DIV_SCALE);
    }

    /**
     * 提供（相对）精确的除法运算。当发生除不尽的情况时，由scale参数指 定精度，以后的数字四舍五入。
     *
     * @param v1 被除数
     * @param v2 除数
     * @param scale 表示表示需要精确到小数点以后几位。
     * @return 两个参数的商
     */
    public static BigDecimal div(BigDecimal v1, BigDecimal v2, int scale) {
        if (scale < 0) {
            throw new IllegalArgumentException("The scale must be a positive integer or zero");
        }
        BigDecimal b1 = new BigDecimal(Double.toString(v1.doubleValue()));
        BigDecimal b2 = new BigDecimal(Double.toString(v2.doubleValue()));
        return b1.divide(b2, scale, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * 提供精确的小数位四舍五入处理。
     *
     * @param v 需要四舍五入的数字
     * @param scale 小数点后保留几位
     * @return 四舍五入后的结果
     */
    public static BigDecimal round(BigDecimal v, int scale) {
        if (scale < 0) {
            throw new IllegalArgumentException("The scale must be a positive integer or zero");
        }
        BigDecimal b = new BigDecimal(Double.toString(v.doubleValue()));
        BigDecimal one = new BigDecimal("1");
        return b.divide(one, scale, BigDecimal.ROUND_HALF_UP);
    }

    public static BigDecimal round(BigDecimal decimal) {
        return new BigDecimal(Math.round(decimal.doubleValue()));
    }

    public static BigDecimal nullToZero(BigDecimal num) {
        if (num == null) {
            return new BigDecimal("0");
        }
        return num;
    }

    public static Long nullToZero(Long num) {
        if (num == null) {
            return new Long("0");
        }
        return num;
    }

    public static BigDecimal nullToZero(String num) {
        if (num == null) {
            return new BigDecimal("0");
        }
        return new BigDecimal(num);
    }

    public static Integer nullToZero(Integer num) {
        if (num == null) {
            return new Integer("0");
        }
        return num;
    }

    public static boolean isNumber(String num) {
        if (num == null) {
            return false;
        }
        Pattern p = compile("\\d+");
        Matcher m = p.matcher(num);
        return m.matches();
    }

    public static boolean isNumberForImport(String num) {
        Pattern p = compile("(\\d+)|(\\d+.{1}\\d+)");
        Matcher m = p.matcher(num);
        if (m.matches()) {
            /** 是小数且小数位不为0 */
            Float fNum = Float.parseFloat(num);
            return fNum.floatValue() == fNum.longValue();
        }
        return false;
    }

    public static boolean isFloat(String num) {
        Pattern p = compile("(\\d+)|(\\d+.{1}\\d+)");
        Matcher m = p.matcher(num);
        return m.matches();
    }

    public static boolean isInteger(String num) {
        Pattern p = compile("(\\d+)");
        Matcher m = p.matcher(num);
        return m.matches();
    }

    /**
     * 有指定小数位
     *
     * @param num
     * @param floatnum
     * @return
     */
    public static boolean isFloat(String num, int floatnum) {
        if (floatnum == 0) {
            return isInteger(num);
        }
        Pattern p = compile("(\\d+)|(\\d+.{1}\\d{0," + floatnum + "})");
        Matcher m = p.matcher(num);
        return m.matches();
    }

    /**
     * 数字、货币格式化
     *
     * @version 2011-9-21 下午09:19:39
     * @param pattern
     * @param number
     * @return
     */
    public static String numberFormat(String pattern, BigDecimal number) {
        String numberStr = null;
        if (number == null) {
            return "";
        }
        try {
            if (pattern == null || pattern.equals("")) {
                numberStr = new DecimalFormat("#0.00##").format(number.doubleValue());
            } else {
                numberStr = new DecimalFormat(pattern).format(number.doubleValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return numberStr;
    }

    /**
     * 精确到小数位后两位
     */
    public static String isDouble(String num) {
        if (num.equals("-") || "".equals(num) || null == num) {
            return "-";
        } else {
            DecimalFormat decimalFormat = new DecimalFormat("#.00");
            return decimalFormat.format(Double.valueOf(num));
        }
    }

    /**
     * 转换成金钱的字符串,带格式
     *
     * @param formatStr 格式(例如: ###.00 元), #占位表示可空,0占位表示少了就补0占位,E占位表示使用科学计数法,格式中加入其它字符就直接显示出来
     *        ,如在前面或者后面加个[元]字.更多的请参考DecimalFormat
     * @param formatStr 使用哪国的数字格式,如美国的千分位来表示数字
     * @return
     * @history
     */
    public static String getFormatMoneyByCent(Long cent, String formatStr) {
        Double doubleAmount = (double) (cent / 100.00);
        // 格式化带两位小数，避免科学计数法
        String amount = String.format("%.2f", doubleAmount);
        Double doubleMoney = Double.parseDouble(amount);
        if (null == formatStr || formatStr.trim().equals("")) {
            formatStr = "￥#,##0.00";
        }
        DecimalFormat df = (DecimalFormat) NumberFormat.getInstance(Locale.US);// 设置使用美国数字格式
        df.applyPattern(formatStr);// 设置应用金额格式
        return df.format(doubleMoney);
    }

    /**
     * 转换成金钱的字符串,带格式
     *
     * @param doubleMoney
     * @param formatStr 格式(例如: ###.00 元), #占位表示可空,0占位表示少了就补0占位,E占位表示使用科学计数法,格式中加入其它字符就直接显示出来
     *        ,如在前面或者后面加个[元]字.更多的请参考DecimalFormat
     * @return
     * @history
     */
    public static String getFormatMoney(Double doubleMoney, String formatStr) {
        if (null == formatStr || formatStr.trim().equals("")) {
            formatStr = "￥#,##0.00";
        }
        DecimalFormat df = (DecimalFormat) NumberFormat.getInstance(Locale.US);// 设置使用美国数字格式
        df.applyPattern(formatStr);// 设置应用金额格式
        return df.format(doubleMoney);
    }

    /**
     * 返回负数
     *
     * @param num
     * @return
     */
    public static BigDecimal negative(BigDecimal num) {
        return NumberUtils.mul(num, new BigDecimal(-1));
    }

    // 二进制转16进制
    public static String binaryString2hexString(String bString) {
        if (bString == null || bString.equals("") || bString.length() % 8 != 0) {
            return null;
        }
        StringBuffer tmp = new StringBuffer();
        int iTmp = 0;
        for (int i = 0; i < bString.length(); i += 4) {
            iTmp = 0;
            for (int j = 0; j < 4; j++) {
                iTmp += Integer.parseInt(bString.substring(i + j, i + j + 1)) << (4 - j - 1);
            }
            tmp.append(Integer.toHexString(iTmp));
        }
        return tmp.toString();
    }

    // 16进制转二进制
    public static String hexString2binaryString(String hexString) {
        if (hexString == null || hexString.length() % 2 != 0) {
            return null;
        }
        String bString = "", tmp;
        for (int i = 0; i < hexString.length(); i++) {
            tmp = "0000" + Integer.toBinaryString(Integer.parseInt(hexString.substring(i, i + 1), 16));
            bString += tmp.substring(tmp.length() - 4);
        }
        return bString;
    }

    /**
     * 平方毫米 ==> 平方米
     *
     * @param mmVal
     * @return
     */
    public static BigDecimal getM2ByMM2(BigDecimal mmVal) {
        return NumberUtils.div(nullToZero(mmVal), new BigDecimal(1000000));
    }

    public static BigDecimal getLicitAmount(String amount) {
        Matcher matcher = PATTERN.matcher(amount);
        if (PATTERN.matcher(amount).find()) {
            return new BigDecimal(amount);
        }
        return null;
    }

    public static double convertB2D(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0d;
        } else {
            return bigDecimal.doubleValue();
        }
    }

    /**
     * 保留指定小数位
     * @param d
     * @param cnt
     * @return
     */
    public static Float formatFloat(Float d, int cnt) {
        if (d == null) {
            return null;
        }
        if (cnt < 1) {
            throw new RuntimeException("至少保留1位小数");
        }
        BigDecimal bd3 = new BigDecimal(d);
        d = bd3.setScale(cnt, BigDecimal.ROUND_HALF_UP).floatValue();
        return d;
    }

    /**
     * 科学计数字符串转数字显示，有小数时需要取整
     * @return
     */
    public static String kxjsToString(String kxjs) {
        if (StringUtils.isEmpty(kxjs)) {
            return "0";
        } else {
            BigDecimal bigDecimal = new BigDecimal(kxjs).multiply(new BigDecimal(100));
            long number = bigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).longValue();
            return String.valueOf(number);
        }
    }

}
