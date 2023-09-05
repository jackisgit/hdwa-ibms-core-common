package com.redxun.core.util.common;

import java.io.UnsupportedEncodingException;
import java.util.Base64;

/**
 * @description: base64工具类
 * @author cgd
 * @date 2019-07-24 19:42 
 */
public class Base64Util {

    /**
     * 解码
     * @param encodedText
     * @return
     */
    public static byte[] decode(String encodedText) {
        final Base64.Decoder decoder = Base64.getDecoder();
        return decoder.decode(encodedText);
    }

    /**
     * 编码
     * @param data
     * @return
     */
    public static String encode(byte[] data) {
        final Base64.Encoder encoder = Base64.getEncoder();
        return encoder.encodeToString(data);
    }

    /**
     * @description: 解码返回string
     * @author cgd
     * @date 2019-10-12 16:49 
     */
    public static String decodeToString(String content) throws UnsupportedEncodingException {
        final Base64.Decoder decoder = Base64.getDecoder();
        return new String(decoder.decode(content), "UTF-8");
    }

    /**
     * 编码
     * @param content
     * @return string
     */
    public static String encode(String content) {
        final Base64.Encoder encoder = Base64.getEncoder();
        return encoder.encodeToString(content.getBytes());
    }

}
