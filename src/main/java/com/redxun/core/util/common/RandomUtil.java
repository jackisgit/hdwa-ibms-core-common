package com.redxun.core.util.common;

import java.security.SecureRandom;
import java.util.Random;

/**
 * @description: 获取随机数工具类
 * @author cgd
 * @date 2019-11-28 16:31 
 */
public class RandomUtil {

    private static final String SYMBOLS = "0123456789";
    private static final Random RANDOM  = new SecureRandom();

    public static String getRandomCode(int length) {
        if (length == 0) {
            return "";
        }
        try {
            char[] nonceChars = new char[length];
            for (int index = 0; index < nonceChars.length; ++index) {
                nonceChars[index] = SYMBOLS.charAt(RANDOM.nextInt(SYMBOLS.length()));
            }
            return new String(nonceChars);
        } catch (Exception e) {
            return "";
        }
    }

}
