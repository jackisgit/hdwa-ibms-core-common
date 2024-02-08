package com.redxun.core.feign;

import com.alibaba.fastjson.JSONArray;
import com.redxun.core.entity.DmpInParam;
import com.redxun.core.entity.DmpResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * @author abao
 * @since 2023/8/31
 * DMP静态数据服务接口服务
 */
@FeignClient(name = "hdwa-ibms-dmp")
public interface DmpFeignClient {

    /**
     * 查询类型定义数据列表
     *
     * @param param DmpInParam
     * @return DmpResult<T>
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"condition"：必传，可为空jsonObject</p>
     * <p>"ibms":true：可选，表示是否查询IBMS数据</p>
     * @参数示例 {
     * "groupCode": "WD",
     * "projectId": "Pj1101050001",
     * "condition": {
     * "ibms":true,
     * "ibmsSceneCode": "lzqk",
     * "ibmsClassCode": "lixinji"
     * }
     * }
     */
    @PostMapping("/classDefiner/listClassDefinerFeign")
    DmpResult<JSONArray> listClassDefinerFeign(@RequestBody DmpInParam param);


    /**
     * 根据classCode类型编码查询类型定义数据
     *
     * @param param DmpInParam
     * @return DmpResult
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"ibms":true：可选，表示是否查询IBMS数据</p>
     * <p>"classCode"：必传</p>
     */
    @PostMapping("/classDefiner/getClassDefinerByCodeFeign")
    DmpResult getClassDefinerByCodeFeign(@RequestBody DmpInParam param);


    /**
     * 查询点位定义数据列表
     *
     * @param param DmpInParam
     * @return DmpResult<T>
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"condition"：必传，可为空jsonObject</p>
     * @参数示例 {
     * {
     * "groupCode":"WD",
     * "projectId":"Pj2102110210",
     * "condition": {
     * "classCode": "ACCCCC",
     * "ibmsSceneCode":"lzqk",
     * "ibmsClassCode":"lixinji"
     * }
     * }
     */
    @PostMapping("/pointDefiner/listPointDefinerFeign")
    DmpResult<JSONArray> listPointDefinerFeign(@RequestBody DmpInParam param);


    /**
     * 查询对象数据列表
     *
     * @param param DmpInParam
     * @return DmpResult<T>
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"condition"：必传</p>
     * <p>"criteria"：必传，必须包含其它条件</p>
     * @参数示例 {
     * {
     * "groupCode": "WD",
     * "projectId": "Pj1101050001",
     * "condition": {
     * "criteria": {
     * "classCode": "ACCC"
     * }
     * }
     * }
     */
    @PostMapping("/objectData/listObjectDataFeign")
    DmpResult<JSONArray> listObjectDataFeign(@RequestBody DmpInParam param);

    /**
     * 根据id查询对象数据
     *
     * @param param DmpInParam
     * @return DmpResult
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"id"：必传</p>
     */
    @PostMapping("/objectData/getObjectDataByIdFeign")
    DmpResult getObjectDataByIdFeign(@RequestBody DmpInParam param);


    /**
     * 根据id数组批量查询对象数据
     *
     * @param param DmpInParam
     * @return DmpResult
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"ids"：["id1"]必传</p>
     */
    @PostMapping("/objectData/listObjectDataByIdsFeign")
    DmpResult<JSONArray> listObjectDataByIdsFeign(@RequestBody DmpInParam param);


    /**
     * 根据关系查询对象
     *
     * @param param DmpInParam
     * @return DmpResult<T>
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"condition"：必传</p>
     * <p>"criteria"：必传，必须包含其它条件</p>
     * @参数示例 {
     * "groupCode": "WD",
     * "projectId": "Pj2102110210",
     * "condition": {
     * "criteria": {
     * "relCode": "Eq2Sp",
     * "objTo": "Sp2102110210080bfb5f553443a1800d330a5b3f8f39"
     * }
     * }
     * }
     */
    @PostMapping("/objectData/listObjectDataByRelationFeign")
    DmpResult<JSONArray> listObjectDataByRelationFeign(@RequestBody DmpInParam param);


    /**
     * 查询关系数据列表
     *
     * @param param DmpInParam
     * @return DmpResult<T>
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"condition"：必传</p>
     * <p>"criteria"：必传，必须包含其它条件</p>
     * @参数示例 {
     * {
     * "groupCode": "WD",
     * "projectId": "Pj4401830001",
     * "condition": {
     * "criteria": {
     * "relCode": "Eq2Sp",
     * "graphCode": "MechInArch"
     * }
     * }
     * }
     */
    @PostMapping("/relation/listRelationDataFeign")
    DmpResult<JSONArray> listRelationDataFeign(@RequestBody DmpInParam param);


    /**
     * 消息通知，目前仅提供给monitor，修改完逻辑编组数据后，调用此接口给边端sdk发消息通知下载最新数据
     *
     * @param param DmpInParam
     * @return DmpResult
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     */
    @PostMapping("/message/sendSdkPullDataMgsFeign")
    DmpResult sendSdkPullDataMgsFeign(@RequestBody DmpInParam param);


    /**
     * 根据id数组批量查询照明回路数据，附加配电箱和照明模块关系数据
     *
     * @param param DmpInParam
     * @return DmpResult
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"ids"：["id1"]必传</p>
     */
    @PostMapping("/objectData/listLightingCircuitByIdsFeign")
    DmpResult<JSONArray> listLightingCircuitByIdsFeign(@RequestBody DmpInParam param);

    /**
     * 根据类型查询所有照明回路数据
     *
     * @param param DmpInParam
     * @return DmpResult
     * @参数说明 <p>"groupCode"：可选</p>
     * <p>"projectId"：必传</p>
     * <p>"type"：必传（0公共照明 1夜景照明）</p>
     */
    @PostMapping("/objectData/listLightingCircuitByTypeFeign")
    DmpResult<JSONArray> listLightingCircuitByTypeFeign(@RequestBody DmpInParam param);


    /**
     * 根据名称模糊查询设备数据
     *
     * @param param DmpInParam
     * @return DmpResult
     * @参数说明 <p>"projectId"：必传</p>
     * <p>"localName"：必传</p>
     */
    @PostMapping("/objectData/listObjectDataByNameFeign")
    DmpResult<JSONArray> listObjectDataByNameFeign(@RequestBody DmpInParam param);

}
