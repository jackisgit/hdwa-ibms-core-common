package com.redxun.core.util.alarm;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.redxun.core.cache.alarm.AlarmInfoCache;
import com.redxun.core.constant.alarm.LocalCache;
import com.redxun.core.entity.alarm.AlarmDefinePageVO;
import com.redxun.core.entity.alarm.AlarmDefineVO;
import com.redxun.core.entity.alarm.ConditionVO;
import com.redxun.core.entity.alarm.entity.AlarmDefine;
import com.redxun.core.entity.alarm.entity.AlarmItemProject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 报警定义逻辑实现类（项目报警定义全量获取，报警定义添加修改删除同步更新）
 **/
public class AlarmDefineUtil {
    
	public static List<AlarmDefineVO> listAllAlarmDefine(List<AlarmDefineVO> alarmDefineList) {
    	AlarmInfoCache.clearAllAlarmDefine();
        for (AlarmDefineVO alarmDefine : alarmDefineList) {
        	AlarmInfoCache.putAlarmDefinitionById(alarmDefine);
        }
        return alarmDefineList;
    }

    /**
     * 批量修改（添加）报警定义 （根据报警条目+对象Id先删除，再添加）
     */
    public static void listSomeAlarmDefine(List<AlarmDefineVO> alarmDefineList) {
        for (AlarmDefineVO alarmDefine : alarmDefineList) {
        	AlarmInfoCache.clearAlarmDefine(alarmDefine);
        	AlarmInfoCache.putAlarmDefinitionById(alarmDefine);
        }
    }

    /**
     * 根据标号功能号删除报警定义
     */
    public static void deleteAlarmDefine(List<AlarmDefineVO> alarmDefineList) {
        for (AlarmDefineVO alarmDefine : alarmDefineList) {
        	AlarmInfoCache.clearAlarmDefine(alarmDefine);
        }
    }

    /**
     * 更新报警定义，把系统隔离的报警全部移除
     * 因为隔离和屏蔽的报警定义不产生报警，但是要恢复，所以只能实时判断，所有作废
     */
    @Deprecated
    public static void updateAlarmDefine() {
        ConcurrentHashMap<String, AlarmDefineVO> alarmDefineMap = AlarmInfoCache.getAlarmDefineMap();
        if (ObjectUtil.isNotEmpty(alarmDefineMap)) {
            return;
        }
        for (AlarmDefineVO alarmDefine : alarmDefineMap.values()) {
            if (AlarmInfoCache.isolationSystemList.contains(alarmDefine.getSystemCode())) {
            	AlarmInfoCache.clearAlarmDefine(alarmDefine);
            }
        }
    }

	public static void isolationAlarmDefine(List<JSONObject> alarmConfigs) {
		for (JSONObject alarmConfig : alarmConfigs) {
			AlarmInfoCache.isolationAlarmDefinitionById(alarmConfig);
        }
	}

    /**
     * page公共处理
     */
    public static AlarmDefinePageVO convertCommonPage(AlarmDefine alarmDefine, Map<String, String> workOrderTypeMap, AlarmItemProject alarmItem) {
        AlarmDefinePageVO alarmDefinePageVo = new AlarmDefinePageVO();
        BeanUtils.copyProperties(alarmDefine, alarmDefinePageVo);
        alarmDefinePageVo.setCondition(JsonUtil.parseJson(alarmDefine.getCondition(), ConditionVO.class));
        alarmDefinePageVo.setLevelDesc(LocalCache.ALARM_LEVEL_CACHE.get(alarmDefine.getLevel()));
        if (alarmItem != null) {
            ConditionVO itemConditionDto = JsonUtil.parseJson(alarmItem.getCondition(), ConditionVO.class);
            ConditionVO configConditionDto = JsonUtil.parseJson(alarmDefine.getCondition(), ConditionVO.class);
            alarmDefinePageVo.setWhetherUpdateCondition(!Objects.equals(alarmItem.getLevel(), alarmDefine.getLevel()) ||
                    !Objects.equals(alarmItem.getConcern(), alarmDefine.getConcern()) ||
                    !Objects.equals(itemConditionDto.getTrigger(), configConditionDto.getTrigger()) ||
                    !Objects.equals(itemConditionDto.getEffectTime(), configConditionDto.getEffectTime()) ||
                    !Objects.equals(itemConditionDto.getTriggerUphold(), configConditionDto.getTriggerUphold()));
        }
        //根据工单ID获取工单（转译工单类型）
        if (StringUtils.isNotBlank(alarmDefine.getWorkOrderType()) && StringUtils.isNotBlank(workOrderTypeMap.get(alarmDefine.getWorkOrderType()))) {
            alarmDefinePageVo.setWorkOrderTypeName(workOrderTypeMap.get(alarmDefine.getWorkOrderType()));
        }

        return alarmDefinePageVo;
    }
}