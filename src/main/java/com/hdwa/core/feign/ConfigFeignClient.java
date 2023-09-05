package com.hdwa.core.feign;

import com.hdwa.core.entity.ConfigDictionaryDto;
import com.hdwa.core.entity.ConfigSysModuleDto;
import com.hdwa.core.entity.DevicePointRelationDto;
import com.hdwa.core.entity.GroupProjectParam;
import com.redxun.common.base.entity.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    /**
     * @param
     * @return java.util.HashMap<java.lang.String, java.lang.String>
     * @Description:返回机电项目projectId 与 万达wdProjectid对应关系 map结构
     * @author cgd
     * @date 2023/9/4 8:34 PM
     */
    @PostMapping("/config/core/projectRelation/getProjectMap")
    Map<String, String> getProjectRelationMap();

    /**
     * @param
     * @return java.util.HashMap<java.lang.String, java.lang.String>
     * @Description:根据机电项目项目projectId查询单个广场与万达wdProjectid对应关系 map结构
     * @author cgd
     * @date 2023/9/4 8:34 PM
     */
    @PostMapping("/config/core/projectRelation/getProjectMap")
    Map<String, String> getProjectRelationInfo(@RequestParam(value = "projectId") String projectId);


    /**
     * @param
     * @return java.util.HashMap<java.lang.String, java.lang.String>
     * @Description:获取设备点位关系列表 w_device_point_relation
     * @author cgd
     * @date 2023/9/4 8:34 PM
     */
    @PostMapping("/config/core/devicePointRelation/list")
    List<DevicePointRelationDto> getDevicePointRelationList();


    /**
     * @param groupProjectDto
     * @return java.util.List<com.hdwa.core.entity.ConfigSysModuleDto>
     * @Description:根据参数查询系统产品模块类型
     * @author cgd
     * @date 2023/9/5 9:47 AM
     */
    @PostMapping("/config/core/devicePointRelation/list")
    List<ConfigSysModuleDto> listProjectModuleByParams(@RequestBody GroupProjectParam groupProjectDto);

}
