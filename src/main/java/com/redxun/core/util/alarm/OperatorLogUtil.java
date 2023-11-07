package com.redxun.core.util.alarm;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.redxun.core.constant.alarm.*;
import com.redxun.core.dto.SystemOperationLogSaveDto;
import com.redxun.core.entity.alarm.*;
import com.redxun.core.entity.alarm.entity.AlarmInfo;
import com.redxun.core.entity.alarm.entity.AlarmItemProject;
import com.redxun.core.entity.alarm.request.ConditionReqVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.Map;
import java.util.UUID;

@Component
public class OperatorLogUtil {

    public static SystemOperationLogSaveDto fillLogDto(String groupCode, String projectId, String userId, LogSourceEnum logSource, SystemTypeEnum systemType, ModuleEnum module, String details) {
        HttpServletRequest request = null;
        try {
            request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        } catch (Exception e) {
        }

        return new SystemOperationLogSaveDto(request, groupCode, projectId, userId, logSource.name(), systemType.name(), module.name(), details);
    }

    public static SystemOperationLogSaveDto setIBMSValue(SystemOperationLogSaveDto systemOperationLogSaveDto, String ibmsClassCode, String ibmsClassName, String ibmsSceneCode, String ibmsSceneName) {
        systemOperationLogSaveDto.setIbmsClassCode(ibmsClassCode);
        systemOperationLogSaveDto.setIbmsClassName(ibmsClassName);
        systemOperationLogSaveDto.setIbmsSceneCode(ibmsSceneCode);
        systemOperationLogSaveDto.setIbmsSceneName(ibmsSceneName);

        return systemOperationLogSaveDto;
    }

    public static PushBigDataAlarmVO getPushBigDataUntreatedAlarmVO(AlarmInfo alarmInfo, String formatDateStr, String operaiontime, String remark, Map<String, String> projectMap, String pointCodeXk) {
        PushBigDataAlarmVO pushBigDataAlarmVO = PushBigDataAlarmVO.builder()
                .buildingCode(projectMap.get(alarmInfo.getProjectId()))
                .alarmID(alarmInfo.getId())
                .paramEnName(pointCodeXk)
                .deviceUID(alarmInfo.getObjId())
                .deviceCnName(alarmInfo.getObjName())
                .deviceType(pointCodeXk.substring(0, pointCodeXk.lastIndexOf("_")))
                .alarmTime(formatDateStr)
                .alarmLevel(ConvertUtil.convertAlarmLevel(alarmInfo.getLevel()))
                .alarmDes(remark)
                .alarmType(ConvertUtil.convertAlarmClassStatus(alarmInfo.getClassStatus()))
                .operationTime(operaiontime)
                .msgID(UUID.randomUUID().toString().replaceAll("-", StringUtils.EMPTY))
                .sendTime(ConvertUtil.getNewDateTime())
                .msgType("ALARM")
                .version("v1.0")
                .secondParamEnName(StringUtils.EMPTY)
                .secondDeviceUID(StringUtils.EMPTY)
                .thirdParamEnName(StringUtils.EMPTY)
                .thirdDeviceUID(StringUtils.EMPTY)
                .state("UNTREATED")
                .alarmClass("UNSORTED")
                .CTX("NULL")
                .note("NULL")
                .build();
        return pushBigDataAlarmVO;
    }

    public static PushBigDataAlarmVO getPushBigDataAutomaticRecoveryAlarmVO(AlarmInfo alarmInfo, String state, String nature, String uuid, String formatDateStr, String operaiontime, String userId, String content, String remark, Map<String, String> projectMap, String pointCodeXk) {
        return PushBigDataAlarmVO.builder()
                .msgID(uuid)
                .sendTime(DateUtil.getNowDateTime(DateUtil.date_format_show))
                .buildingCode(projectMap.get(alarmInfo.getProjectId()))
                .msgType("ALARM")
                .version("v1.0")
                .alarmID(alarmInfo.getId())
                .paramEnName(pointCodeXk)
                .deviceUID(alarmInfo.getObjId())
                .deviceCnName(alarmInfo.getObjName())
                .deviceType(pointCodeXk.substring(0, pointCodeXk.lastIndexOf("_")))
                .secondParamEnName(StringUtils.EMPTY)
                .secondDeviceUID(StringUtils.EMPTY)
                .thirdParamEnName(StringUtils.EMPTY)
                .thirdDeviceUID(StringUtils.EMPTY)
                .alarmTime(formatDateStr)
                .alarmLevel(ConvertUtil.convertAlarmLevel(alarmInfo.getLevel()))
                .alarmDes(remark)
                .alarmType(ConvertUtil.convertAlarmClassStatus(alarmInfo.getClassStatus()))
                .state(state)
                .alarmClass(nature)
                .operationTime(operaiontime)
                .CTX(userId)
                .note(content)
                .build();
    }

    public static PushBigDataAlarmVO getPushBigDataAutomaticRecoveryAlarmVO2(AlarmInfo alarmInfo, String uuid, String formatDateStr, String operaiontime, Map<String, String> projectMap, String pointCodeXk, String remark) {
        PushBigDataAlarmVO build = PushBigDataAlarmVO.builder()
                .msgID(uuid)
                .sendTime(DateUtil.getNowDateTime(DateUtil.date_format_show))
                .buildingCode(projectMap.get(alarmInfo.getProjectId()))
                .msgType("ALARM")
                .version("v1.0")
                .alarmID(alarmInfo.getId())
                .paramEnName(pointCodeXk)
                .deviceUID(alarmInfo.getObjId())
                .deviceCnName(alarmInfo.getObjName())
                .deviceType(pointCodeXk.substring(0, pointCodeXk.lastIndexOf("_")))
                .secondParamEnName(StringUtils.EMPTY)
                .secondDeviceUID(StringUtils.EMPTY)
                .thirdParamEnName(StringUtils.EMPTY)
                .thirdDeviceUID(StringUtils.EMPTY)
                .alarmTime(formatDateStr)
                .alarmLevel(ConvertUtil.convertAlarmLevel(alarmInfo.getLevel()))
                .alarmDes(remark)
                .alarmType(ConvertUtil.convertAlarmClassStatus(alarmInfo.getClassStatus()))
                .state("RECOVERED")
                .alarmClass("AUTORECOVER")
                .operationTime(operaiontime)
                .CTX("SYSTEM")
                .note("NULL")
                .build();
        return build;
    }

    public static AlarmPushMessageVO getAlarmPushMessageVO(Map<String, String> projectMap, Map.Entry<String, String> project, Integer batchNo, AlarmItemListVO item, AlarmDefinePageVO alarmDefinePageVO, String wdCode, JSONObject jsonObject) {
        AlarmPushMessageVO alarmPushMessage = AlarmPushMessageVO
                .builder()
                .msgID(UUID.randomUUID().toString())
                .sendTime(cn.hutool.core.date.DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"))
                .buildingCode(projectMap.get(project.getKey()))
                .operationType("I")
                .msgType("ALARMDEF")
                .version("v1.0")
                .batchNo(batchNo)
                .operationTime(cn.hutool.core.date.DateUtil.format(new Date(), "yyyy-MM-dd HH:mm:ss"))
                .alarmDefID(alarmDefinePageVO.getId())
                .alarmDefCnName(item.getName())
                .alarmLevel(AlarmConstant.levelMap.get(alarmDefinePageVO.getLevel()))
                .alarmType("Eq".equals(item.getObjType()) ? "DEVICEALARM" : "RUNALARM")
                .alarmDes(alarmDefinePageVO.getLevelDesc())
                .isApplied("YES")
                .isImportant(item.getConcern() == 0 ? "NO" : "YES")
                .deviceUID(alarmDefinePageVO.getLocalId())
                .deviceCnName(alarmDefinePageVO.getLocalName())
                .systemCode(AlarmConstant.deviceSystemMap.get(wdCode))
                .deviceType(wdCode)
                .secondDeviceUID(org.apache.commons.lang3.StringUtils.EMPTY)
                .secondDeviceType(org.apache.commons.lang3.StringUtils.EMPTY)
                .secondParamEnName(org.apache.commons.lang3.StringUtils.EMPTY)
                .secondUpLimit(org.apache.commons.lang3.StringUtils.EMPTY)
                .secondDownLimit(org.apache.commons.lang3.StringUtils.EMPTY)
                .secondTriggerValue(org.apache.commons.lang3.StringUtils.EMPTY)
                .paramEnName(wdCode.concat("_").concat(alarmDefinePageVO.getCondition().getInfoCode().get(0).substring(0, 1).toUpperCase() + alarmDefinePageVO.getCondition().getInfoCode().get(0).substring(1)))
                .upLimit(org.apache.commons.lang3.StringUtils.EMPTY)
                .downLimit(org.apache.commons.lang3.StringUtils.EMPTY)
                .triggerValue(org.apache.commons.lang3.StringUtils.EMPTY)
                .duration(alarmDefinePageVO.getCondition().getTriggerUphold())
                .startTime(jsonObject.getString("startTime").substring(0, 2) + ":" + jsonObject.getString("startTime").substring(2, 4))
                .endTime(jsonObject.getString("endTime").substring(0, 2) + ":" + jsonObject.getString("endTime").substring(2, 4))
                .secondParamEnable("NO")
                .thirdDeviceUID(org.apache.commons.lang3.StringUtils.EMPTY)
                .thirdDeviceType(org.apache.commons.lang3.StringUtils.EMPTY)
                .thirdParamEnName(org.apache.commons.lang3.StringUtils.EMPTY)
                .thirdUpLimit(org.apache.commons.lang3.StringUtils.EMPTY)
                .thirdDownLimit(org.apache.commons.lang3.StringUtils.EMPTY)
                .thirdTriggerValue(org.apache.commons.lang3.StringUtils.EMPTY)
                .thirdParamEnable("NO")
                .FBParamEnName(org.apache.commons.lang3.StringUtils.EMPTY)
                .build();

        return alarmPushMessage;
    }

    public static com.redxun.core.dto.SystemOperationLogSaveDto getSystemOperationLogSaveDto(ConditionReqVO conditionCreateDto, AlarmItemProject alarmItem) {
        //解析条件
        String userLog = StrUtil.format("user新增自定义报警：【{}】【{}】【{}】，设定报警级别为：【{}】；是否重点关注报警：【{}】",
                alarmItem.getIbmsSceneName(),
                alarmItem.getIbmsClassName(),
                alarmItem.getName(),
                "1".equals(conditionCreateDto.getLevel()) ? "严重" : "2".equals(conditionCreateDto.getLevel()) ? "较重" : "一般",
                conditionCreateDto.getConcern() == 0 ? "否" : "是"
        );

        ConditionVO conditionVO = JsonUtil.parseJson(alarmItem.getCondition(), ConditionVO.class);
        //报警规则
        StringBuilder sb = new StringBuilder("，报警规则：");
        conditionVO.getConfigs().getLeftcondition().forEach(trigger -> {
            sb.append(trigger.getInfoCodeDesc()).append("；");
        });

        //有效时间段
        sb.append("报警定义有效时间段：");
        if (conditionVO.getEffectTime().get(CommonConstant.PERIOD) != null) {
            JSONObject jsonObject = (JSONObject) conditionVO.getEffectTime().get(CommonConstant.PERIOD);
            StringBuilder s = new StringBuilder(jsonObject.get(CommonConstant.START_TIME).toString());
            StringBuilder e = new StringBuilder(jsonObject.get(CommonConstant.END_TIME).toString());
            sb.append("【").append(s.insert(2, ":").delete(4, 6)).append("】-");
            sb.append("【").append(e.insert(2, ":").delete(4, 6)).append("】，");
        }

        //持续时间
        sb.append("持续时间大于：【").append(conditionVO.getTriggerUphold()).append("】");
        sb.append("s".equals(conditionVO.getTriggerLastTimeUnit()) ? "秒" : "m".equals(conditionVO.getTriggerLastTimeUnit()) ? "分" : "时");
        userLog += sb.toString();

        com.redxun.core.dto.SystemOperationLogSaveDto systemOperationLogSaveDto = OperatorLogUtil.fillLogDto(conditionCreateDto.getGroupCode(), conditionCreateDto.getProjectId(), conditionCreateDto.getUserId(), LogSourceEnum.user, SystemTypeEnum.XZBJDY, ModuleEnum.alarmdefinition, userLog);
        systemOperationLogSaveDto.setIbmsClassCode(alarmItem.getIbmsClassCode());
        systemOperationLogSaveDto.setIbmsClassName(alarmItem.getIbmsClassName());
        systemOperationLogSaveDto.setIbmsSceneCode(alarmItem.getIbmsSceneCode());
        systemOperationLogSaveDto.setIbmsSceneName(alarmItem.getIbmsSceneName());

        return systemOperationLogSaveDto;
    }
}