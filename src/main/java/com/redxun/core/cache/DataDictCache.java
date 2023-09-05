//package com.hdwa.core.cache;
//
//import com.alibaba.fastjson.JSONArray;
//import com.google.common.base.Joiner;
//import com.hdwa.core.constant.RedisConstant;
//import com.hdwa.core.dto.InfoPointDictDTO;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.stereotype.Component;
//import org.springframework.util.CollectionUtils;
//
//import java.util.List;
//import java.util.Random;
//import java.util.concurrent.TimeUnit;
//
///**
// * @description: 数据字典缓存
// **/
//@Component
//public class DataDictCache {
//
//    private static final Joiner JOINER = Joiner.on(":").skipNulls();
//    private final static Logger logger = LoggerFactory.getLogger(DataDictCache.class);
//
//    @Autowired
//    private RedisTemplate<String, Object> redisTemplate;
//
//    public List<InfoPointDictDTO> getDataDict(String groupCode, String projectId, String classCode) {
//        try {
//            String key = JOINER.join(RedisConstant.DATA_DICT_PREFIX, groupCode, projectId, classCode);
//            Object object = redisTemplate.opsForValue().get(key);
//            if (object != null) {
//                return JSONArray.parseArray(object.toString()).toJavaList(InfoPointDictDTO.class);
//            }
//        } catch (Exception e) {
//            logger.error("获取数据字典缓存异常", e);
//        }
//        return null;
//    }
//
//    public void putDataDict(String groupCode, String projectId, String classCode, List<InfoPointDictDTO> infoPointDictDTOList) {
//        try {
//            if (!CollectionUtils.isEmpty(infoPointDictDTOList)) {
//                Random random = new Random();
//                String key = JOINER.join(RedisConstant.DATA_DICT_PREFIX, groupCode, projectId, classCode);
//                //随机设定60到120分钟的过期时间
//                redisTemplate.opsForValue().set(key, infoPointDictDTOList, random(random, 120, 60), TimeUnit.MINUTES);
//            }
//        } catch (Exception e) {
//            logger.error("数据字典缓存异常", e);
//        }
//    }
//
//    /**
//     * @description: 产生随机数
//     * @param: random
//     * @param: max 随机数最大值
//     * @param: min 随机数最小值
//     * @return: int
//     */
//    private int random(Random random, int max, int min) {
//        return random.nextInt(max - min + 1) + max;
//    }
//}
