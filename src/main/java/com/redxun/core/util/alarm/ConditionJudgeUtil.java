package com.redxun.core.util.alarm;

import com.redxun.core.entity.alarm.ExcelAlarmTriggerVO;
import com.redxun.core.entity.alarm.entity.AlarmTrigger;
import org.apache.commons.lang3.StringUtils;

import java.util.LinkedList;
import java.util.List;

public class ConditionJudgeUtil {

    public static boolean isFlag(List<ExcelAlarmTriggerVO> list, LinkedList<AlarmTrigger> alarmTriggerList, AlarmTrigger last, int i) {
        return alarmTriggerList.size() == 0
                || (StringUtils.isNotBlank(list.get(i).getIbmsSceneCode())
                && StringUtils.isNotBlank(list.get(i).getIbmsClassCode())
                && StringUtils.isNotBlank(list.get(i).getCategoryGroupCode())
                && !(last.getIbmsSceneCode().equals(list.get(i).getIbmsSceneCode())
                && last.getIbmsClassCode().equals(list.get(i).getIbmsClassCode())
                && last.getCategoryGroupCode().equalsIgnoreCase(list.get(i).getCategoryGroupCode())));
    }
}