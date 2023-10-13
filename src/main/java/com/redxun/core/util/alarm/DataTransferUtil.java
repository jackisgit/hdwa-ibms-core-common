package com.redxun.core.util.alarm;

import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import com.alibaba.fastjson.JSONObject;
import com.redxun.common.base.db.BaseService;
import com.redxun.core.constant.alarm.AlarmTreatModeEnum;
import com.redxun.core.constant.alarm.CommonConstant;
import com.redxun.core.constant.alarm.LocalCache;
import com.redxun.core.entity.alarm.AlarmHistoryExcelVO;
import com.redxun.core.entity.alarm.HistoryAlarmVO;
import com.redxun.core.entity.alarm.entity.AlarmDefine;
import com.redxun.core.entity.alarm.entity.AlarmInfo;
import com.redxun.core.entity.alarm.entity.AlarmOrderRecord;
import com.redxun.core.entity.alarm.request.AlarmRecordPageReqVO;
import com.redxun.core.entity.alarm.response.AlarmRecordPageResVO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.aggregation.AggregatedPage;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.apache.commons.lang3.math.NumberUtils.*;

@Slf4j
@Component
public class DataTransferUtil {

    @Autowired
    private WorkCalendarUtil workCalendarUtil;

    @Autowired
    private LambdaQueryWrapperUtil lambdaQueryWrapperUtil;

    public List<AlarmHistoryExcelVO> dataTransfer(DateTimeFormatter df, AggregatedPage<HistoryAlarmVO> alarmHistory) {
        List<AlarmHistoryExcelVO> records;
        records = alarmHistory.getContent().stream().map(record -> {
            AlarmHistoryExcelVO vo = new AlarmHistoryExcelVO();
            BeanUtils.copyProperties(record, vo);
            vo.setComment(ToolsUtil.convertComment2Str(record.getComment()));
            vo.setTriggerTime(LocalDateTime.parse(record.getTriggerTime(), df).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            vo.setEndTime(record.getEndTime() == null ? null : LocalDateTime.parse(record.getEndTime(), df).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
            vo.setDurationTime(ToolsUtil.getDateStr(record.getDuration() * CommonConstant.ONE_THOUSAND));
            if (record.getAlarmInfoCount() == null) {
                vo.setAlarmInfoCount(0L);
            }
            return vo;
        }).collect(Collectors.toList());

        return records;
    }

    public JSONObject convertAlarmCondition(String groupCode, String projectId, String workDate, Map<String, String> calendarTime, JSONObject effectTime) {
        Map<String, Object> map = new HashMap<>();
        JSONObject res = effectTime.getJSONObject(CommonConstant.PERIOD);
        if (CommonConstant.OPEN_STR.equals(effectTime.getString(CommonConstant.TYPE))) {
            if (calendarTime == null) {
                calendarTime = workCalendarUtil.queryCurrentCalendarTime(groupCode, projectId, workDate);
                if (calendarTime == null) {
                    log.warn("警告！！！ {}不存在开闭店时间，请优先设置开闭店时间", workDate);
                    return effectTime;
                }
            }
            map.put(CommonConstant.START_TIME, calendarTime.get(res.getString(CommonConstant.START_TIME)));
            map.put(CommonConstant.END_TIME, calendarTime.get(res.getString(CommonConstant.END_TIME)));
        } else {
            map.put(CommonConstant.START_TIME, res.getString(CommonConstant.START_TIME));
            map.put(CommonConstant.END_TIME, res.getString(CommonConstant.END_TIME));
        }
        JSONObject time = new JSONObject();
        time.put(CommonConstant.TYPE, CommonConstant.PERIOD);
        time.put(CommonConstant.PERIOD, new JSONObject(map));

        return time;
    }

    public AlarmDefine setAlarmConfigInfo(BaseService<AlarmDefine> defineService, AlarmInfo alarmInfo, AlarmDefine alarmDefine) {
        if (alarmDefine == null) {
            alarmDefine = this.lambdaQueryWrapperUtil.getAlarmDefine(defineService, alarmInfo.getItemId(), alarmInfo.getObjId());
        }

        alarmInfo.setConfigId(alarmDefine.getId());
        alarmInfo.setItemName(alarmDefine.getItemGroupName());
        alarmInfo.setItemGroupCode(alarmDefine.getItemGroupCode());
        alarmInfo.setItemGroupName(alarmDefine.getItemGroupName());
        alarmInfo.setSpaceId(alarmDefine.getSpaceId());
        alarmInfo.setSpaceName(alarmDefine.getSpaceName());
        alarmInfo.setFloorId(alarmDefine.getFloorId());
        alarmInfo.setOrderType(alarmDefine.getWorkOrderType());
        alarmInfo.setClassStatus(alarmDefine.getClassStatus());

        return alarmDefine;
    }

    public HistoryAlarmVO convertAlarmHistory(Pair<JSONObject, JSONObject> categoryData, String ibmsClassName, HistoryAlarmVO historyAlarmVO) {
        historyAlarmVO.setSystemName(categoryData.getLeft().getString(CommonConstant.LOCAL_NAME));
        historyAlarmVO.setClassName(categoryData.getRight().getString(CommonConstant.NAME_STR));
        // 获取设备类型名称
        historyAlarmVO.setIbmsClassName(ibmsClassName);

        return historyAlarmVO;
    }
}