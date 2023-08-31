package com.hdwa.core.feign;

import com.alibaba.fastjson.JSONArray;
import com.hdwa.core.entity.DmpInParam;
import com.hdwa.core.entity.DmpResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "hdwa-ibms-dmp")
public interface DmpFeignClient {

    /**
     * 查询类型定义数据列表
     * @param param
     * @return
     */
    @PostMapping("/classDefiner/listClassDefinerFeign")
    DmpResult<JSONArray> listClassDefinerFeign(@RequestBody DmpInParam param);


    /**
     * 查询点位定义数据列表
     * @param param
     * @return
     */
    @PostMapping("/pointDefiner/listPointDefiner")
    DmpResult<JSONArray> loadPointDefinerFeign(@RequestBody DmpInParam param);

}
