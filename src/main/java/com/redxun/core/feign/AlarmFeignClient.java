package com.redxun.core.feign;

import com.redxun.common.base.entity.JsonResult;
import com.redxun.core.entity.alarm.request.AlarmRecordReqVO;
import com.redxun.core.entity.control.param.WorkCalendarParam;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;

/**
 * 云端报警控制服务feign接口
 */
@FeignClient(name = "hdwa-ibms-alarm")
public interface AlarmFeignClient {

    @PostMapping("/alarm/core/alarmInfo/totalGroup")
    JsonResult totalGroup(@RequestBody AlarmRecordReqVO alarmInfoReqVO);
}