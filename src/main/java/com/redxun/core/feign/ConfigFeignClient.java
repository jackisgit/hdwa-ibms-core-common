package com.redxun.core.feign;

import com.redxun.core.entity.ConfigDictionaryDto;
import com.redxun.core.entity.ConfigSysModuleDto;
import com.redxun.core.entity.GroupProjectParam;
import com.redxun.common.base.entity.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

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



    /*---------------------------新表w_project_relation 原表wdproj_rel_persagyproj-------------------------------------*/

    /**
     * @param
     * @return java.util.HashMap<java.lang.String, java.lang.String>
     * @Description:返回机电项目projectId 与 万达wdProjectid对应关系 map结构
     * @author cgd
     * @date 2023/9/4 8:34 PM
     */
    @GetMapping("/config/core/projectRelation/getProjectMap")
    Map<String, String> getProjectRelationMap();

    /**
     * @param
     * @return java.util.HashMap<java.lang.String, java.lang.String>
     * @Description:返回机电项目projectId 与 工程信息化plazaId对应关系 map结构
     * @author hjb
     * @date 2024/6/5
     */
    @GetMapping("/config/core/projectRelation/getProjectToPlazaMap")
    Map<String, String> getProjectToPlazaMap();

    /**
     * @param
     * @return java.util.HashMap<java.lang.String, java.lang.String>
     * @Description:根据机电项目项目projectId查询单个广场与万达wdProjectid对应关系 map结构
     * @author cgd
     * @date 2023/9/4 8:34 PM
     */
    @GetMapping("/config/core/projectRelation/getProjectInfo")
    Map<String, String> getProjectRelationInfo(@RequestParam(value = "projectId") String projectId);


    /*---------------------------新表w_device_point_relation 原表device_point_relation---------------------------------*/

//    /**
//     * @param
//     * @return java.util.HashMap<java.lang.String, java.lang.String>
//     * @Description:获取设备点位关系列表 w_device_point_relation
//     * @author cgd
//     * @date 2023/9/4 8:34 PM
//     */
//    @GetMapping("/config/core/devicePointRelation/list")
//    List<DevicePointRelationDto> getDevicePointRelationList();
//
//    /**
//     * @param
//     * @return java.util.Map<java.lang.String, java.lang.String>
//     * @Description:设备编码和设备类型编码映射关系
//     * @author cgd
//     * @date 2023/9/5 11:03 AM
//     */
//    @GetMapping(value = "/config/core/devicePointRelation/getDeviceTypeCodeMap")
//    Map<String, String> getDeviceTypeCodeMap();
//

    /*---------------------------新表w_config_sys_module 原表config_module_sys---------------------------------*/

    /**
     * @param groupProjectParam
     * @return java.util.List<com.hdwa.core.entity.ConfigSysModuleDto>
     * @Description:根据参数查询系统产品模块类型
     * @author cgd
     * @date 2023/9/5 9:47 AM
     */
    @PostMapping("/config/core/configSysModule/listByParams")
    List<ConfigSysModuleDto> listProjectModuleByParams(@RequestBody GroupProjectParam groupProjectParam);

    /**
     * @param groupProjectParam
     * @return java.util.List<com.redxun.core.entity.ConfigSysModuleDto>
     * @Description:查询项目最新版本已配置有效产品模块及子集
     * @author cgd
     * @date 2023/10/13 1:47 PM
     */
    @PostMapping("/config/core/configSysModule/treeList/feign")
    List<ConfigSysModuleDto> findConfigSysModuleTreeListFeign(@RequestBody GroupProjectParam groupProjectParam);


    @GetMapping(value = "/config/core/configSysModule/listBySceneCode/{groupCode}/{projectId}/{sceneCode}")
    JsonResult<?> listBySceneCode(@PathVariable("groupCode") String groupCode, @PathVariable("projectId") String projectId, @PathVariable("sceneCode") String sceneCode);
}
