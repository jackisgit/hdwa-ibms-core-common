package com.redxun.core.feign;

import com.redxun.core.entity.ProjectDeviceDto;
import com.redxun.core.entity.ProjectPointDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;
import java.util.List;

@FeignClient(name = "hdwa-ibms-monitor")
public interface DatacenterFeignClient {

    /*---------------------------新表w_device_point_relation 原表device_point_relation---------------------------------*/

    /**
     * @param projectDeviceDto
     * @return java.util.List<com.redxun.core.entity.ProjectPointDto>
     * @Description:查询设备点位的实时数据
     * @author cgd
     * @date 2023/9/12 5:02 PM
     */
    @PostMapping("/monitor/device/findPointValueListFeign")
    List<ProjectPointDto> findDevicePointListFeign(@Valid @RequestBody ProjectDeviceDto projectDeviceDto);

    /**
     * @Description:查询设备点位的实时数据 influxDB
     * @param projectDeviceDto
     * @return
     */
    @PostMapping("/monitor/device/findPointValueListFeignInfluxDB")
    List<ProjectPointDto> findPointValueListFeignInfluxDB(@Valid @RequestBody ProjectDeviceDto projectDeviceDto);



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


}
