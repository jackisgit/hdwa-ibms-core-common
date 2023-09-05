package com.redxun.core.util.common;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * json转换工具类
 * </p>
 *
 * @author chenxin
 * @since 2023/8/2
 */
@Slf4j
public class ItvJsonUtil {
    /**
     * 将json数据转换成pojo对象list
     *
     * @param content
     * @param t
     * @param <T>
     * @return
     */
    public static <T> List<T> jsonToList(String content, Class<T> t) {
        if (StringUtils.isNotBlank(content)) {
            // 把字符串转成json对象
            return JSONArray.parseArray(content, t);
        }
        return new ArrayList<T>();
    }

    /**
     * 将json字符串反序列号成对象
     *
     * @param <T>
     * @param json
     * @param clazz
     * @return
     */
    public static <T> T readValue(String json, Class<T> clazz) throws Exception {
        if (StringUtils.isNotBlank(json)) {
            return JSONObject.parseObject(json, clazz);
        }
        return clazz.newInstance();
    }

    /**
     * @param json
     * @param type
     * @return
     * @Title: readValue
     * @return: T
     */
    public static <T> T parseObject(String json, TypeReference<T> type) {
        return JSONObject.parseObject(json, type);
    }

    /**
     * 将对象序列号json字符串
     *
     * @param obj
     * @return
     */
    public static String writeValue(Object obj) {
        return JSONObject.toJSONString(obj);
    }

}