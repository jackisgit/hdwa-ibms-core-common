package com.redxun.core.util.alarm;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.redxun.common.base.entity.JsonResult;
import com.redxun.core.constant.alarm.SystemConstant;
import com.redxun.core.entity.control.param.WorkCalendarParam;
import com.redxun.core.feign.ControlFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class WorkCalendarUtil {

	@Autowired
    private ControlFeignClient controlFeignClient;

	public Map<String, String> queryCurrentCalendarTime(String groupCode, String projectId, String workDate) {
		List<?> timeTables = this.queryTimeTables(groupCode, projectId, workDate);
		if (timeTables == null || timeTables.size() == 0) {
			return null;
		}

		Map<String, String> result = new HashMap<>();
		for (Object table : timeTables) {
			Map<?, ?> timeTable = (Map<?, ?>) table;
			String dictCode = (String) timeTable.get("dictCode");
			result.put(dictCode, (String) timeTable.get("workTime"));
		}

		return result;
	}

	/**
	 * 获取此日的作息时间数据
	 */
	private List<?> queryTimeTables(String groupCode, String projectId, String workDate) {
		workDate = StrUtil.isBlank(workDate) ? DateUtil.format(new Date(), "yyyyMMdd") : workDate;

		WorkCalendarParam workCalendarParam = new WorkCalendarParam();
		workCalendarParam.setUserId(SystemConstant.SYSTEM_ID);
		workCalendarParam.setGroupCode(groupCode);
		workCalendarParam.setProjectId(projectId);
		workCalendarParam.setDictType("shop");
		workCalendarParam.setWorkDateStart(workDate);
		workCalendarParam.setWorkDateEnd(workDate);

		JsonResult<?> result = this.controlFeignClient.queryWorkCalendarDateList(workCalendarParam);
		if (!result.getSuccess()) {
			return null;
		}
		List<?> data = (List<?>) result.getData();
		if (data.size() == 0) {
			return null;
		}
		Map<?, ?> calendarDate =  (Map<?, ?>)data.get(0);

		return (List<?>)calendarDate.get("timeTable");
	}
}