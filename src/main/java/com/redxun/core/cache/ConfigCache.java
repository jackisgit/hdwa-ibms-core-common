package com.redxun.core.cache;//package com.hdwa.core.cache;

import com.alibaba.fastjson.JSON;
import com.redxun.core.entity.DevicePointRelationDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author cgd
 * @Description:统一配置服务缓存
 * @date 2023/9/5 2:55 PM
 */
@Component
@Slf4j
public class ConfigCache {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    public List<DevicePointRelationDto> getDevicePointRelation() {
        try {
            Object value = redisTemplate.opsForValue().get("DEVICE_POINT_RELATION");
            if (value != null) {
                return JSON.parseArray(JSON.toJSONString(value), DevicePointRelationDto.class);
            }
        } catch (Exception e) {
            log.error("获取设备点位数据全量数据异常:{}", e);
        }
        return null;
    }


}
