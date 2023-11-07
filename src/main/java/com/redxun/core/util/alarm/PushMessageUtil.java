package com.redxun.core.util.alarm;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.redxun.core.constant.alarm.CommonConstant;
import com.redxun.core.entity.alarm.ConditionVO;
import com.redxun.core.entity.alarm.InfoCodeVO;
import com.redxun.core.entity.alarm.entity.AlarmDefine;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class PushMessageUtil {

    public List<AlarmDefine> getAlarmRuleMessage(Map<String, JSONObject> rwdObjectMap, List<AlarmDefine> alarmDefineList, Map<String, String> calendarTime) {
        List<AlarmDefine> alarmDefines = new ArrayList<>();
        AlarmDefine alarmDefine1 = alarmDefineList.get(0);
        String projectId = alarmDefine1.getProjectId();

        // 规则转换
        int i = 0;
        while (i < alarmDefineList.size()) {
            AlarmDefine alarmDefine = alarmDefineList.get(i);
            ConditionVO conditionVO = JsonUtil.parseJson(alarmDefine.getCondition(), ConditionVO.class);
            if (conditionVO == null) {
                i++;
                continue;
            }
            ConditionVO sendVO = new ConditionVO();
            conditionVO.setConfigs(null);
            //边缘端不需要configs字段
            BeanUtils.copyProperties(conditionVO, sendVO);

            JSONObject eTime = conditionVO.getEffectTime();
            if (eTime == null) {
                i++;
                continue;
            }
            JSONObject perTime = new JSONObject();
            String type = eTime.getString(CommonConstant.TYPE);
            JSONObject period = eTime.getJSONObject(CommonConstant.PERIOD);
            switch (type) {
                case CommonConstant.OPEN_STR:
                    if (calendarTime == null) {
                        i++;
                        continue;
                    }
                    perTime.put(CommonConstant.START_TIME, calendarTime.get(period.getString(CommonConstant.START_TIME)));
                    perTime.put(CommonConstant.END_TIME, calendarTime.get(period.getString(CommonConstant.END_TIME)));
                    break;
                default:
                    perTime.put(CommonConstant.START_TIME, period.getString(CommonConstant.START_TIME));
                    perTime.put(CommonConstant.END_TIME, period.getString(CommonConstant.END_TIME));
                    break;
            }
            JSONObject effTime = new JSONObject();
            effTime.put(CommonConstant.TYPE, CommonConstant.PERIOD);
            effTime.put(CommonConstant.PERIOD, perTime);
            sendVO.setEffectTime(effTime);

            // 报警生效的持续时间，即在多长时间内持续产生了报警，才会真正的触发报警
            int uphold = sendVO.getTriggerUphold();
            String lastTimeUnit = sendVO.getTriggerLastTimeUnit();
            uphold = CommonConstant.H_STR.equals(lastTimeUnit) ? CommonConstant.SIXTY * CommonConstant.SIXTY * uphold : (CommonConstant.M_STR.equals(lastTimeUnit) ? CommonConstant.SIXTY * uphold : uphold);
            sendVO.setTriggerUphold(uphold);

            // 信息点的表号功能号获取
            if (rwdObjectMap != null) {
                JSONObject res = rwdObjectMap.get(alarmDefine.getObjId());
                List<String> infoCodes = sendVO.getInfoCode();
                if (res == null || CollectionUtil.isEmpty(infoCodes)) {
                    i++;
                    continue;
                }
                List<InfoCodeVO> meterFuncid = this.getInfoCodeMeterFuncid(res, infoCodes);
                if (infoCodes.size() != meterFuncid.size()) {
                    log.warn("信息点定义与实际对象的信息点数据不匹配，不进行报警规则的下发，项目：{}，对象：{}", projectId, alarmDefine.getObjId());
                    i++;
                    continue;
                }
                sendVO.setInfoCodes(meterFuncid);
            }

            alarmDefine.setCondition(JsonUtil.toJsonString(sendVO));
            alarmDefines.add(alarmDefine);
            i++;
        }

        return alarmDefines;
    }

    public List<InfoCodeVO> getInfoCodeMeterFuncid(JSONObject object, List<String> infoCodes) {
        List<InfoCodeVO> infoCodeVOList = new ArrayList<>();
        for (String infoCode : infoCodes) {
            String infoCodeValue = object.getString(infoCode);
            if (StrUtil.isNotBlank(infoCodeValue)) {
                String[] split = infoCodeValue.split(CommonConstant.SPLIT_STR2);
                if (split.length > 1) {
                    InfoCodeVO infoCodeVO = new InfoCodeVO(infoCode, split[0], split[1]);
                    infoCodeVOList.add(infoCodeVO);
                }
            }
        }

        return infoCodeVOList;
    }
}
