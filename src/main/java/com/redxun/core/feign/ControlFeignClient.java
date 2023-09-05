package com.redxun.core.feign;

import com.redxun.core.entity.control.param.WorkCalendarParam;
import com.redxun.common.base.entity.JsonResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.validation.Valid;

/**
 * <p>
 * 云端控制服务feign接口
 * </p>
 *
 * @author chenxin
 * @since 2023/9/4
 */
@FeignClient(name = "hdwa-ibms-control")
public interface ControlFeignClient {

    @PostMapping("/control/core/workCalendarDate/list")
    JsonResult queryWorkCalendarDateList(@RequestBody @Valid WorkCalendarParam param);

}