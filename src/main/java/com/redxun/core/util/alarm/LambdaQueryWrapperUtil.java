package com.redxun.core.util.alarm;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.google.common.collect.Lists;
import com.redxun.common.base.db.BaseService;
import com.redxun.core.constant.alarm.AlarmStateEnum;
import com.redxun.core.constant.alarm.AlarmTreatModeEnum;
import com.redxun.core.constant.alarm.AlarmTreatStateEnum;
import com.redxun.core.constant.alarm.SystemConstant;
import com.redxun.core.entity.alarm.entity.AlarmDefine;
import com.redxun.core.entity.alarm.entity.AlarmInfo;
import com.redxun.core.entity.alarm.entity.AlarmOrderRecord;
import com.redxun.core.entity.alarm.request.AlarmConfigPageReqVO;
import com.redxun.core.entity.alarm.request.AlarmRecordPageReqVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.List;

import static org.apache.commons.lang3.math.NumberUtils.INTEGER_ONE;

@Component
public class LambdaQueryWrapperUtil {

    public LambdaQueryWrapper<AlarmDefine> getAlarmDefineLambdaQueryWrapper(AlarmConfigPageReqVO alarmConfigPageReqVO) {
        //需要查找里面是否有修改过的规则
        LambdaQueryWrapper<AlarmDefine> queryCondition = Wrappers.<AlarmDefine>lambdaQuery()
                .eq(StrUtil.isNotBlank(alarmConfigPageReqVO.getIbmsSceneCode()), AlarmDefine::getIbmsSceneCode, alarmConfigPageReqVO.getIbmsSceneCode())
                .eq(StrUtil.isNotBlank(alarmConfigPageReqVO.getIbmsClassCode()), AlarmDefine::getIbmsClassCode, alarmConfigPageReqVO.getIbmsClassCode())
                .eq(StrUtil.isNotBlank(alarmConfigPageReqVO.getItemId()), AlarmDefine::getItemId, alarmConfigPageReqVO.getItemId())
                .eq(StrUtil.isNotBlank(alarmConfigPageReqVO.getObjId()), AlarmDefine::getObjId, alarmConfigPageReqVO.getObjId())
                .eq(alarmConfigPageReqVO.getOpen() != null, AlarmDefine::getOpen, alarmConfigPageReqVO.getOpen())
                .eq(StrUtil.isNotBlank(alarmConfigPageReqVO.getFloorId()), AlarmDefine::getFloorId, alarmConfigPageReqVO.getFloorId())
                .eq(alarmConfigPageReqVO.getConcern() != null, AlarmDefine::getConcern, alarmConfigPageReqVO.getConcern())
                .eq(StrUtil.isNotBlank(alarmConfigPageReqVO.getLevel()), AlarmDefine::getLevel, alarmConfigPageReqVO.getLevel())
                .eq(alarmConfigPageReqVO.getAutoToWorkOrder() != null, AlarmDefine::getAutoToWorkOrder, alarmConfigPageReqVO.getAutoToWorkOrder())
                .eq(StringUtils.isNotBlank(alarmConfigPageReqVO.getWorkOrderType()), AlarmDefine::getWorkOrderType, alarmConfigPageReqVO.getWorkOrderType())
                //没有配置工单类型
                .and((alarmConfigPageReqVO.getIsWorkOrderType() != null && alarmConfigPageReqVO.getIsWorkOrderType() == 0), orderWrapper -> orderWrapper.eq(AlarmDefine::getWorkOrderType, "").or().isNull(AlarmDefine::getWorkOrderType))
                //配置了工单类型
                .and((alarmConfigPageReqVO.getIsWorkOrderType() != null && alarmConfigPageReqVO.getIsWorkOrderType() == 1), orderWrapper2 -> orderWrapper2.ne(AlarmDefine::getWorkOrderType, "").isNotNull(AlarmDefine::getWorkOrderType))
                .and(StrUtil.isNotBlank(alarmConfigPageReqVO.getNameOrCode()), queryWrapper -> queryWrapper
                        .like(AlarmDefine::getLocalName, alarmConfigPageReqVO.getNameOrCode())
                        .or()
                        .like(AlarmDefine::getLocalId, alarmConfigPageReqVO.getNameOrCode()))
                .orderByAsc(AlarmDefine::getOpen);

        return queryCondition;
    }

    public boolean existsAlarmOrder(BaseService<AlarmOrderRecord> alarmOrderRecordService, String projectId, String alarmId) {
        AlarmOrderRecord alarmOrderRecord = alarmOrderRecordService.lambdaQuery()
                .eq(AlarmOrderRecord::getProjectId, projectId)
                .eq(AlarmOrderRecord::getAlarmId, alarmId)
                .last(SystemConstant.LIMIT)
                .one();

        return alarmOrderRecord != null;
    }

    public AlarmOrderRecord getNewestOrderState(BaseService<AlarmOrderRecord> alarmOrderRecordService, String projectId, String alarmId) {
        return alarmOrderRecordService.lambdaQuery()
                .eq(AlarmOrderRecord::getProjectId, projectId)
                .eq(AlarmOrderRecord::getAlarmId, alarmId)
                .orderByDesc(AlarmOrderRecord::getCreateTime)
                .last(SystemConstant.LIMIT)
                .one();
    }

    public Integer getSelfRecoveryCount(BaseService<AlarmInfo> alarmRecordService, String projectId, String itemId, String objId) {
        Integer selfRecoveryCount = alarmRecordService.lambdaQuery()
                .eq(StrUtil.isNotBlank(projectId), AlarmInfo::getProjectId, projectId)
                .eq(StrUtil.isNotBlank(itemId), AlarmInfo::getItemId, itemId)
                .eq(StrUtil.isNotBlank(objId), AlarmInfo::getObjId, objId)
                .eq(AlarmInfo::getState, SystemConstant.INTEGER_TWO).eq(AlarmInfo::getTreatState, INTEGER_ONE)
                .eq(AlarmInfo::getValid, INTEGER_ONE)
                .count();
        return selfRecoveryCount;
    }

    public List<AlarmInfo> getAlarmInfoList(BaseService<AlarmInfo> alarmRecordService, String projectId, String itemId, String objId) {
        // 获取需要做修改的报警记录
        List<AlarmInfo> alarmRecords = alarmRecordService.lambdaQuery()
                .eq(AlarmInfo::getProjectId, projectId)
                .eq(AlarmInfo::getItemId, itemId)
                .eq(StrUtil.isNotBlank(objId), AlarmInfo::getObjId, objId)
                .list();
        return alarmRecords;
    }

    public List<AlarmInfo> getAlarmInfos(BaseService<AlarmInfo> alarmRecordService, String projectId, String itemId, String objId) {
        List<AlarmInfo> records = alarmRecordService.lambdaQuery()
                .eq(StrUtil.isNotBlank(projectId), AlarmInfo::getProjectId, projectId)
                .eq(StrUtil.isNotBlank(itemId), AlarmInfo::getItemId, itemId)
                .eq(StrUtil.isNotBlank(objId), AlarmInfo::getObjId, objId)
                .eq(AlarmInfo::getState, SystemConstant.INTEGER_TWO)
                .eq(AlarmInfo::getTreatState, INTEGER_ONE)
                .eq(AlarmInfo::getValid, INTEGER_ONE)
                .orderByDesc(AlarmInfo::getEndTime)
                .last("LIMIT 0, 10")
                .list();

        return records;
    }

    public void setActualAlarmStatus(LambdaQueryChainWrapper<AlarmInfo> queryWrapper, Integer state, Integer treatState) {
        // 均不为空
        if (state != null && treatState != null) {
            queryWrapper.eq(AlarmInfo::getState, state).eq(AlarmInfo::getTreatState, treatState);
            return;
        }

        // 均为空
        if (state == null && treatState == null) {
            queryWrapper.and(s -> s
                    .in(AlarmInfo::getState, Lists.newArrayList(AlarmStateEnum.NOT_STARTED.getType(), AlarmStateEnum.RECOVERED.getType()))
                    .in(AlarmInfo::getTreatState, Lists.newArrayList(AlarmTreatStateEnum.NOT_STARTED.getType(), AlarmTreatStateEnum.HANDLING.getType()))
                    .or()
                    .eq(AlarmInfo::getState, AlarmStateEnum.EXPIRE.getType())
                    .eq(AlarmInfo::getTreatState, AlarmTreatStateEnum.HANDLING.getType()));
            return;
        }

        // 报警状态不为空，处理状态为空
        if (state != null && treatState == null) {
            if (AlarmStateEnum.EXPIRE.getType().equals(state)) {
                queryWrapper.eq(AlarmInfo::getState, AlarmStateEnum.EXPIRE.getType())
                        .eq(AlarmInfo::getTreatState, AlarmTreatStateEnum.HANDLING.getType());
            } else {
                queryWrapper.eq(AlarmInfo::getState, state)
                        .in(AlarmInfo::getTreatState, Lists.newArrayList(AlarmTreatStateEnum.NOT_STARTED.getType(), AlarmTreatStateEnum.HANDLING.getType()));
            }
            return;
        }

        // 报警状态为空，处理状态不为空
        if (AlarmTreatStateEnum.NOT_STARTED.getType().equals(treatState)) {
            queryWrapper.in(AlarmInfo::getState, Lists.newArrayList(AlarmStateEnum.NOT_STARTED.getType(), AlarmStateEnum.RECOVERED.getType()))
                    .eq(AlarmInfo::getTreatState, AlarmTreatStateEnum.NOT_STARTED.getType());
        } else {
            queryWrapper.eq(AlarmInfo::getTreatState, treatState);
        }
    }

    public LambdaQueryChainWrapper<AlarmInfo> getAlarmInfoLambdaQueryChainWrapper(BaseService<AlarmInfo> alarmRecordService, AlarmRecordPageReqVO alarmRecordPageReqVO, String groupCode, String projectId) {
        LambdaQueryChainWrapper<AlarmInfo> queryWrapper = alarmRecordService.lambdaQuery()
                .eq(AlarmInfo::getProjectId, projectId)
                .eq(AlarmInfo::getGroupCode, groupCode)
                .eq(alarmRecordPageReqVO.getConcern() != null, AlarmInfo::getConcern, alarmRecordPageReqVO.getConcern())
                .eq(StrUtil.isNotBlank(alarmRecordPageReqVO.getLevel()), AlarmInfo::getLevel, alarmRecordPageReqVO.getLevel())
                .eq(alarmRecordPageReqVO.getNature() != null, AlarmInfo::getNature, alarmRecordPageReqVO.getNature())
                .eq(alarmRecordPageReqVO.getState() != null, AlarmInfo::getState, alarmRecordPageReqVO.getState())
                .eq(alarmRecordPageReqVO.getTreatMode() != null, AlarmInfo::getTreatMode, alarmRecordPageReqVO.getTreatMode())
                .eq(alarmRecordPageReqVO.getIbmsClassCode() != null, AlarmInfo::getIbmsClassCode, alarmRecordPageReqVO.getIbmsClassCode())
                .eq(alarmRecordPageReqVO.getIbmsSceneCode() != null, AlarmInfo::getIbmsSceneCode, alarmRecordPageReqVO.getIbmsSceneCode())
                .eq(StringUtils.isNotBlank(alarmRecordPageReqVO.getItemId()), AlarmInfo::getItemId, alarmRecordPageReqVO.getItemId())
                .eq(StringUtils.isNotBlank(alarmRecordPageReqVO.getItemGroupCode()), AlarmInfo::getItemGroupCode, alarmRecordPageReqVO.getItemGroupCode())
                .eq(StringUtils.isNotBlank(alarmRecordPageReqVO.getObjId()), AlarmInfo::getObjId, alarmRecordPageReqVO.getObjId())
                .le(StrUtil.isNotBlank(alarmRecordPageReqVO.getEndTime()), AlarmInfo::getTriggerTime, alarmRecordPageReqVO.getEndTime())
                .eq(alarmRecordPageReqVO.getClassStatus() != null, AlarmInfo::getClassStatus, alarmRecordPageReqVO.getClassStatus())
                .ge(StrUtil.isNotBlank(alarmRecordPageReqVO.getStartTime()), AlarmInfo::getTriggerTime, alarmRecordPageReqVO.getStartTime())
                .eq(AlarmInfo::getValid, INTEGER_ONE)
                .eq(alarmRecordPageReqVO.getClassCode() != null, AlarmInfo::getClassCode, alarmRecordPageReqVO.getClassCode())
                .and(StringUtils.isNotBlank(alarmRecordPageReqVO.getKeyWord()), it -> it
                        .like(AlarmInfo::getName, alarmRecordPageReqVO.getKeyWord())
                        .or().like(AlarmInfo::getObjCode, alarmRecordPageReqVO.getKeyWord())
                        .or().apply("`COMMENT_`->'$[*].\"content\"' like '%" + alarmRecordPageReqVO.getKeyWord() + "%'", alarmRecordPageReqVO.getKeyWord()));
        // 是否转工单，这里采用处理方式字段
        if (alarmRecordPageReqVO.getAutoToWorkOrder() != null) {
            if (alarmRecordPageReqVO.getAutoToWorkOrder() == 1) {
                queryWrapper.eq(AlarmInfo::getTreatMode, AlarmTreatModeEnum.ORDER.getType());
            } else {
                queryWrapper.and(order -> order.ne(AlarmInfo::getTreatMode, AlarmTreatModeEnum.ORDER.getType()).or().isNull(AlarmInfo::getTreatMode));
            }
        }
        return queryWrapper;
    }

    public List<AlarmDefine> getAlarmDefines(BaseService<AlarmDefine> defineService, String groupCode, String projectId, AlarmDefine alarmDefine) {
        List<AlarmDefine> alarmDefineList = defineService.lambdaQuery()
                .eq(AlarmDefine::getGroupCode, groupCode)
                .eq(AlarmDefine::getProjectId, projectId)
                .eq(AlarmDefine::getValid, INTEGER_ONE)
                .eq(AlarmDefine::getIbmsSceneCode, alarmDefine.getIbmsSceneCode())
                .eq(AlarmDefine::getIbmsClassCode, alarmDefine.getIbmsClassCode())
                .list();
        return alarmDefineList;
    }
}