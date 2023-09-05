package com.redxun.core.util.beanUtil;

import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.sf.cglib.beans.BeanCopier;

/**
 * 使用了cglib下的BeanCopier进行property复制,使用了缓存,性能接近set/get
 */
public class BeanUtils {

    static Logger logger = LoggerFactory.getLogger(BeanUtils.class);

    private static ConcurrentHashMap<String, BeanCopier> BC_MAP = new ConcurrentHashMap();

    public static void copy(Object source, Object target) {
        if (source != null) {
            createBeanCopier(source.getClass(), target.getClass()).copy(source, target, null);
        }
    }

    private static BeanCopier createBeanCopier(Class source, Class target) {
        String key = source.getName() + ":" + target.getName();

        if (BC_MAP.containsKey(key)) {
            return BC_MAP.get(key);
        } else {
            BeanCopier beanCopier = BeanCopier.create(source, target, false);
            BC_MAP.put(key, beanCopier);
            logger.debug(key);
            return beanCopier;
        }
    }

}
