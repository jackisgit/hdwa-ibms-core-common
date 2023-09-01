package com.hdwa.core.feign;

import com.hdwa.core.entity.ConfigDictionaryDto;
import com.redxun.common.base.entity.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;

@FeignClient(name = "hdwa-ibms-config")
public interface ConfigFeignClient {


    /**
     * @param configDictionaryDto
     * @return com.redxun.common.base.entity.JsonResult
     * @Description:根据字典类型查询字典列表，树形结构
     * @author cgd
     * @date 2023/9/1 3:19 PM
     */
    @PostMapping("/config/core/dictionary/queryByType")
    JsonResult queryByType(@RequestBody ConfigDictionaryDto configDictionaryDto);

    /**
     * @param configDictionaryDto
     * @return java.util.HashMap<java.lang.String, java.lang.String>
     * @Description:根据字典类型查询字典返回map<code,name>结构
     * @author cgd
     * @date 2023/9/1 3:18 PM
     */
    @PostMapping("/config/core/dictionary/queryConfigMapByType")
    HashMap<String, String> queryConfigMapByType(@RequestBody ConfigDictionaryDto configDictionaryDto);

}
