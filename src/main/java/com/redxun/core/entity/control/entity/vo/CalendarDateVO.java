package com.redxun.core.entity.control.entity.vo;

import cn.hutool.core.collection.CollectionUtil;
import com.redxun.core.entity.control.entity.WorkCalendarDate;
import lombok.Data;
import org.apache.commons.lang.StringUtils;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
public class CalendarDateVO implements Serializable {

    // 周几
    private String week;

    // 第几天
    private Integer date;

    // 年月日 yyyyMMdd
    private String workDate;

    // 是否是工作日
    private boolean workday = true;

    // 工作历ID
    private String calendarId;

    private List<WorkCalendarDateVo> timeTable;

    @Data
    public static class WorkCalendarDateVo {

        private String id = "";

        private String calendarId;

        private String calendarName;

        private String calendarDesc;

        private String projectId;

        private String customFlag;

        private String dictCode;

        private String dictType;

        private String ruleId;

        private String workDate;

        private String workTime;

    }

    public void setTimeTable(List<WorkCalendarDate> timeTable) {
        this.timeTable = new ArrayList<WorkCalendarDateVo>() {{
            if (CollectionUtil.isNotEmpty(timeTable)) {
                timeTable.forEach(calendarDate -> {
                    WorkCalendarDateVo vo = new WorkCalendarDateVo();
                    vo.setId(StringUtils.isBlank(calendarDate.getId()) ? "" : calendarDate.getId());
                    vo.setCalendarId(calendarDate.getCalendarId());
                    vo.setCalendarName(calendarDate.getCalendarName());
                    vo.setCalendarDesc(calendarDate.getCalendarDesc());
                    vo.setProjectId(calendarDate.getProjectId());
                    vo.setCustomFlag(calendarDate.getCustomFlag());
                    vo.setDictCode(calendarDate.getDictCode());
                    vo.setDictType(calendarDate.getDictType());
                    vo.setRuleId(calendarDate.getRuleId());
                    vo.setWorkDate(calendarDate.getWorkDate());
                    vo.setWorkTime(calendarDate.getWorkTime());
                    add(vo);
                });
            }
        }};
    }
}