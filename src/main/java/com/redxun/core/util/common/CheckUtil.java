package com.redxun.core.util.common;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author zhaozhx
 * @description: 校验工具类
 * @date 2019-05-23
 */
public class CheckUtil {

    private static final String MOBILE_REG = "^((13[0-9])|(14[579])|(15([0-3,5-9]))|(16[56])|(17[0135678])|(18[0-9]|19[189]))\\d{8}$";
    // 身份证每位加权因子
    private static int power[] = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};

    /**
     * 手机号校验
     * @param mobile 手机号
     * @return tue:合法手机号 false:非法手机号
     */
    public static boolean chkMobile(String mobile) {
        String regex2 = "^((13[0-9])|(14[579])|(15([0-3,5-9]))|(16[56])|(17[0135678])|(18[0-9]|19[189]))\\d{8}$";
        Pattern p = Pattern.compile(regex2);
        Matcher m = p.matcher(mobile);
        return m.matches();
    }

    public static void main(String[] args) {
        System.out.println(chkMobile("18p00001111"));
        System.out.println(chkMobile("15600001111",MOBILE_REG));
    }

    /**
     *  手机号校验
     * @param mobile
     * @param reg
     * @return
     */
    public static boolean chkMobile(String mobile, String reg) {
        if (StringUtils.isEmpty(mobile)) {
            return false;
        }
        String regex = StringUtils.isEmpty(reg) ? MOBILE_REG : reg;
        return check(mobile, regex);
    }

    /**
     *  校验
     * @param tag
     * @param reg
     * @return
     */
    public static boolean check(String tag,String reg) {
        Pattern p = Pattern.compile(reg);
        Matcher m = p.matcher(tag);
        return m.matches();
    }

    /**
     *  校验APP版本号
     * @param tag
     * @return
     */
    public static boolean checkAppVersion(String tag) {
        String reg = "^([1-9]\\d|[1-9])(\\.([1-9]\\d|\\d)){2}$";
        Pattern p = Pattern.compile(reg);
        Matcher m = p.matcher(tag);
        return m.matches();
    }

    /**
     * 校验身份证号格式是否正确
     * @param identityNo
     * @return
     */
    public static boolean checkIdentityNo(String identityNo) {
        if (identityNo.length() == 15) {
            identityNo = convertSocialIdBy15bit(identityNo);
        }
        return isValidate18SocialId(identityNo);
    }

    private static boolean isValidate18SocialId(String identityNo) {
        // 非18位为假
        if (identityNo.length() != 18) {
            return false;
        }
        // 获取前17位
        String idcard17 = identityNo.substring(0, 17);
        // 获取第18位
        String idcard18Code = identityNo.substring(17, 18);
        char c[] = null;
        String checkCode = "";
        // 是否都为数字
        if (isDigital(idcard17)) {
            c = idcard17.toCharArray();
        } else {
            return false;
        }

        if (null != c) {
            int bit[] = new int[idcard17.length()];

            bit = convertCharToInt(c);

            int sum17 = 0;

            sum17 = getPowerSum(bit);

            // 将和值与11取模得到余数进行校验码判断
            checkCode = getCheckCodeBySum(sum17);
            if (null == checkCode) {
                return false;
            }
            // 将身份证的第18位与算出来的校码进行匹配，不相等就为假
            if (!idcard18Code.equalsIgnoreCase(checkCode)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 15位身份证号转换18位
     * @param identityNo
     * @return
     */
    private static String convertSocialIdBy15bit(String identityNo) {
        String idcard17 = null;
        // 非15位身份证
        if (identityNo.length() != 15) {
            return null;
        }

        if (isDigital(identityNo)) {
            // 获取出生年月日
            String birthday = identityNo.substring(6, 12);
            Date birthdate = null;
            try {
                birthdate = new SimpleDateFormat("yyMMdd").parse(birthday);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            Calendar cday = Calendar.getInstance();
            cday.setTime(birthdate);
            String year = String.valueOf(cday.get(Calendar.YEAR));

            idcard17 = identityNo.substring(0, 6) + year + identityNo.substring(8);

            char c[] = idcard17.toCharArray();
            String checkCode = "";

            if (null != c) {
                int bit[] = new int[idcard17.length()];

                // 将字符数组转为整型数组
                bit = convertCharToInt(c);
                int sum17 = 0;
                sum17 = getPowerSum(bit);

                // 获取和值与11取模得到余数进行校验码
                checkCode = getCheckCodeBySum(sum17);
                // 获取不到校验位
                if (null == checkCode) {
                    return null;
                }

                // 将前17位与第18位校验码拼接
                idcard17 += checkCode;
            }
        } else { // 身份证包含数字
            return null;
        }
        return idcard17;
    }
    private static boolean isDigital(String str) {
        return str == null || "".equals(str) ? false : str.matches("^[0-9]*$");
    }
    private static int[] convertCharToInt(char[] c) throws NumberFormatException {
        int[] a = new int[c.length];
        int k = 0;
        for (char temp : c) {
            a[k++] = Integer.parseInt(String.valueOf(temp));
        }
        return a;
    }
    /**
     * 将身份证的每位和对应位的加权因子相乘之后，再得到和值
     *
     * @param bit
     * @return
     */
    private static int getPowerSum(int[] bit) {

        int sum = 0;

        if (power.length != bit.length) {
            return sum;
        }

        for (int i = 0; i < bit.length; i++) {
            for (int j = 0; j < power.length; j++) {
                if (i == j) {
                    sum = sum + bit[i] * power[j];
                }
            }
        }
        return sum;
    }

    /**
     * 将和值与11取模得到余数进行校验码判断
     *
     * @param sum17
     * @return 校验位
     */
    private static String getCheckCodeBySum(int sum17) {
        String checkCode = null;
        switch (sum17 % 11) {
            case 10:
                checkCode = "2";
                break;
            case 9:
                checkCode = "3";
                break;
            case 8:
                checkCode = "4";
                break;
            case 7:
                checkCode = "5";
                break;
            case 6:
                checkCode = "6";
                break;
            case 5:
                checkCode = "7";
                break;
            case 4:
                checkCode = "8";
                break;
            case 3:
                checkCode = "9";
                break;
            case 2:
                checkCode = "x";
                break;
            case 1:
                checkCode = "0";
                break;
            case 0:
                checkCode = "1";
                break;
        }
        return checkCode;
    }
}
