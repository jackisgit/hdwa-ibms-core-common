package com.redxun.core.feign;

import com.redxun.common.base.entity.JsonResult;
import com.redxun.core.dto.QueryReportHistoryCurveAvgDTO;
import com.redxun.core.dto.SystemOperationLogSaveDto;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * 系统日志接口服务
 */
@FeignClient(name = "hdwa-ibms-monitor")
public interface SystemLogFeignClient {

    @PostMapping(value = "/monitor/core/systemOperationLog/insertBatch", produces = "application/json")
    JsonResult insertBatch(@RequestBody List<SystemOperationLogSaveDto> logSaveDtoList);

    @PostMapping(value = "/monitor/core/systemOperationLog/insert", produces = "application/json")
    JsonResult insert(@RequestBody SystemOperationLogSaveDto logSaveDto);

    @ApiOperation(value = "环境品质平均历史曲线图", notes = "环境品质平均历史曲线图")
    @PostMapping(value = "/monitor/core/reportForm/curveAvg", produces = "application/json")
    JsonResult queryReportHistoryCureAvg(@RequestBody QueryReportHistoryCurveAvgDTO queryReportHistoryCurveDto);

}