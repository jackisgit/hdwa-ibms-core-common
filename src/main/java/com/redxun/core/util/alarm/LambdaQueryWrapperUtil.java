package com.redxun.core.util.alarm;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.google.common.base.CaseFormat;
import com.google.common.collect.Lists;
import com.redxun.common.base.db.BaseDao;
import com.redxun.common.base.db.BaseService;
import com.redxun.core.constant.alarm.*;
import com.redxun.core.entity.alarm.*;
import com.redxun.core.entity.alarm.entity.*;
import com.redxun.core.entity.alarm.request.*;
import com.redxun.core.entity.alarm.response.AlarmRecordPageResVO;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;

import static org.apache.commons.lang3.math.NumberUtils.INTEGER_ONE;
import static org.apache.commons.lang3.math.NumberUtils.INTEGER_ZERO;

@Component
public class LambdaQueryWrapperUtil {

    /**
     * sdk查询的记录不需要额外的报警数据，500及以上的sdk使用全量查询，500以下的为前端调用
     */
    private static final int NUM = 500;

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
                .orderByAsc(AlarmDefine::getLocalId);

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

    public LambdaQueryChainWrapper<AlarmInfo> getAlarmInfoLambdaQueryChainWrapper(BaseService<AlarmInfo> alarmRecordService, AlarmRecordPageReqVO alarmRecordPageReqVO, String projectId) {

        String[] ibmsClassCode = null;
        if (alarmRecordPageReqVO.getIbmsSceneCode() != null && alarmRecordPageReqVO.getIbmsSceneCode().contains(",")) {
            ibmsClassCode = alarmRecordPageReqVO.getIbmsSceneCode().split(",");
        }

        LambdaQueryChainWrapper<AlarmInfo> queryWrapper = alarmRecordService.lambdaQuery()
                .eq(AlarmInfo::getProjectId, projectId)
                .eq(alarmRecordPageReqVO.getClassStatus() != null, AlarmInfo::getClassStatus, alarmRecordPageReqVO.getClassStatus())
                .eq(alarmRecordPageReqVO.getState() != null, AlarmInfo::getState, alarmRecordPageReqVO.getState())
                .eq(alarmRecordPageReqVO.getTreatMode() != null, AlarmInfo::getTreatMode, alarmRecordPageReqVO.getTreatMode())
                //没有,代表是单个系统查询
                .eq(alarmRecordPageReqVO.getIbmsSceneCode() != null && !alarmRecordPageReqVO.getIbmsSceneCode().contains(","), AlarmInfo::getIbmsSceneCode, alarmRecordPageReqVO.getIbmsSceneCode())
                //有,代表多个系统查询
                .in(ibmsClassCode != null, AlarmInfo::getIbmsSceneCode, ibmsClassCode)
                .eq(alarmRecordPageReqVO.getIbmsClassCode() != null, AlarmInfo::getIbmsClassCode, alarmRecordPageReqVO.getIbmsClassCode())
                .eq(alarmRecordPageReqVO.getConcern() != null, AlarmInfo::getConcern, alarmRecordPageReqVO.getConcern())
                .eq(StrUtil.isNotBlank(alarmRecordPageReqVO.getLevel()), AlarmInfo::getLevel, alarmRecordPageReqVO.getLevel())
                .eq(alarmRecordPageReqVO.getNature() != null, AlarmInfo::getNature, alarmRecordPageReqVO.getNature())
                .eq(StringUtils.isNotBlank(alarmRecordPageReqVO.getItemId()), AlarmInfo::getItemId, alarmRecordPageReqVO.getItemId())
                .eq(StringUtils.isNotBlank(alarmRecordPageReqVO.getItemGroupCode()), AlarmInfo::getItemGroupCode, alarmRecordPageReqVO.getItemGroupCode())
                .eq(StringUtils.isNotBlank(alarmRecordPageReqVO.getObjId()), AlarmInfo::getObjId, alarmRecordPageReqVO.getObjId())
                .le(StrUtil.isNotBlank(alarmRecordPageReqVO.getEndTime()), AlarmInfo::getTriggerTime, alarmRecordPageReqVO.getEndTime())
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

    public AlarmOrderConfig queryWorkOrderTypeByProject(BaseService<AlarmOrderConfig> alarmOrderConfigService, String projectId) {
        LambdaQueryWrapper<AlarmOrderConfig> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmOrderConfig::getProjectId, projectId);
        return alarmOrderConfigService.getOne(queryCondition);
    }

    public List<AlarmDefine> getAlarmDefines(BaseService<AlarmDefine> alarmDefineService, AlarmDefineBatchSaveVO batchSaveDto) {
        List<AlarmDefine> list = alarmDefineService.lambdaQuery()
                .eq(AlarmDefine::getGroupCode, batchSaveDto.getGroupCode())
                .eq(AlarmDefine::getProjectId, batchSaveDto.getProjectId())
                .eq(StrUtil.isNotBlank(batchSaveDto.getItemId()), AlarmDefine::getItemId, batchSaveDto.getItemId())
                .eq(AlarmDefine::getValid, INTEGER_ONE)
                .list();
        return list;
    }

    public AlarmDefine getAlarmDefine(BaseService<AlarmDefine> alarmDefineService, String itemId, String objId) {
        List<AlarmDefine> alarmDefineList = alarmDefineService.lambdaQuery()
                .eq(AlarmDefine::getItemId, itemId)
                .eq(AlarmDefine::getObjId, objId)
                .list();
        if (CollectionUtil.isEmpty(alarmDefineList) || alarmDefineList.size() > 1) {
            return null;
        }

        return alarmDefineList.get(0);
    }

    public List<AlarmDefine> updateAlarmDefines(BaseService<AlarmDefine> alarmDefineService, String itemId, Set<String> objIds, boolean isIsolation) {
        alarmDefineService.lambdaUpdate()
                .eq(AlarmDefine::getItemId, itemId)
                .in(AlarmDefine::getObjId, objIds)
                .set(AlarmDefine::getOpen, isIsolation ? 0 : 1)
                .update(new AlarmDefine());

        List<AlarmDefine> alarmConfigList = alarmDefineService.lambdaQuery()
                .eq(AlarmDefine::getItemId, itemId)
                .in(AlarmDefine::getObjId, objIds)
                .eq(AlarmDefine::getValid, NumberUtils.INTEGER_ONE)
                .list();

        return alarmConfigList;
    }

    public List<AlarmDefine> batchIsolationConfigByItem(BaseService<AlarmDefine> alarmDefineService, String itemId, Integer open) {
        alarmDefineService.lambdaUpdate()
                .eq(AlarmDefine::getItemId, itemId)
                .set(AlarmDefine::getOpen, open)
                .update(new AlarmDefine());

        List<AlarmDefine> alarmDefineList = alarmDefineService.lambdaQuery()
                .eq(AlarmDefine::getItemId, itemId)
                .eq(AlarmDefine::getValid, NumberUtils.INTEGER_ONE)
                .list();

        return alarmDefineList;
    }

    public List<AlarmDefine> queryAllIbmsScene(BaseService<AlarmDefine> alarmDefineService, BaseEntityNoClassCodeVO baseEntityNoClassCodeVO) {
        QueryWrapper<AlarmDefine> queryCondition = new QueryWrapper<>();
        queryCondition.select("DISTINCT IBMS_SCENE_CODE_, IBMS_CLASS_CODE_");
        queryCondition
                .eq("GROUP_CODE_", baseEntityNoClassCodeVO.getGroupCode())
                .eq("PROJECT_ID_", baseEntityNoClassCodeVO.getProjectId())
                .eq("VALID_", INTEGER_ONE);
        List<AlarmDefine> alarmDefineList = alarmDefineService.list(queryCondition);

        return alarmDefineList;
    }

    public List<AlarmDefine> getAlarmDefines(BaseService<AlarmDefine> alarmDefineService, BaseEntityVO baseEntityVO) {
        List<AlarmDefine> alarmDefineList = alarmDefineService.lambdaQuery()
                .eq(AlarmDefine::getGroupCode, baseEntityVO.getGroupCode())
                .eq(AlarmDefine::getProjectId, baseEntityVO.getProjectId())
                .eq(AlarmDefine::getValid, INTEGER_ONE)
                .eq(AlarmDefine::getIbmsSceneCode, baseEntityVO.getIbmsSceneCode())
                .eq(AlarmDefine::getIbmsClassCode, baseEntityVO.getIbmsClassCode())
                .list();

        return alarmDefineList;
    }

    public List<AlarmType> getAlarmTypes(BaseService<AlarmType> alarmTypeService, AlarmType alarmType, ConfigExcelVersion configExcelVersion) {
        LambdaQueryWrapper<AlarmType> queryCondition = new LambdaQueryWrapper();
        if (com.redxun.common.tool.StringUtils.isNotBlank(alarmType.getVersionId())) {
            // 查询指定版本
            queryCondition.eq(AlarmType::getVersionId, alarmType.getVersionId());
        } else {
            if (configExcelVersion != null) {
                queryCondition.eq(AlarmType::getVersionId, configExcelVersion.getId());
            }
        }
        queryCondition
                // 筛选报警类型分组编码
                .eq(com.redxun.common.tool.StringUtils.isNotBlank(alarmType.getCategoryGroupCode()), AlarmType::getCategoryGroupCode, alarmType.getCategoryGroupCode())
                // 默认查询有效的数据
                .eq(AlarmType::getValid, 1)
                // 筛选报警类型分组名称
                .like(com.redxun.common.tool.StringUtils.isNotBlank(alarmType.getCategoryGroupName()), AlarmType::getCategoryGroupName, alarmType.getCategoryGroupName())
                .orderByAsc(AlarmType::getSequence);
        List<AlarmType> list = alarmTypeService.list(queryCondition);

        return list;
    }

    public List<AlarmInfo> getSystemOverviewAlarmNum(BaseDao<AlarmInfo> infoMapper, AlarmInfo alarmInfo) {
        String projectId = alarmInfo.getProjectId();
        String groupCode = alarmInfo.getGroupCode();
        QueryWrapper<AlarmInfo> queryCondition = new QueryWrapper<>();
        queryCondition.select("COUNT(*) as num,IBMS_SCENE_CODE_ as ibmsSceneCode, CLASS_CODE_ as classCode").
                eq("PROJECT_ID_", projectId).
                eq("GROUP_CODE_", groupCode).
                eq("STATE_", alarmInfo.getState()).
                eq("TREAT_STATE_", alarmInfo.getTreatState()).
                groupBy("IBMS_SCENE_CODE_");

        return infoMapper.selectList(queryCondition);
    }

    public List<AlarmInfo> getSystemOverviewAlarmDeviceNum(BaseDao<AlarmInfo> infoMapper, AlarmInfo alarmInfo) {
        String projectId = alarmInfo.getProjectId();
        String groupCode = alarmInfo.getGroupCode();
        QueryWrapper<AlarmInfo> queryCondition = new QueryWrapper<>();
        queryCondition.select("COUNT(DISTINCT(OBJ_ID_)) as num,IBMS_SCENE_CODE_ as ibmsSceneCode, CLASS_CODE_ as classCode").
                eq("PROJECT_ID_", projectId).
                eq("GROUP_CODE_", groupCode).
                eq("STATE_", alarmInfo.getState()).
                eq("TREAT_STATE_", alarmInfo.getTreatState()).
                groupBy("IBMS_SCENE_CODE_");

        return infoMapper.selectList(queryCondition);
    }

    public List<AlarmInfo> getSystemOverviewAlarmDeviceNumByClassCode(BaseDao<AlarmInfo> infoMapper, AlarmInfo alarmInfo) {
        String projectId = alarmInfo.getProjectId();
        String groupCode = alarmInfo.getGroupCode();
        QueryWrapper<AlarmInfo> queryCondition = new QueryWrapper<>();
        queryCondition.select("COUNT(DISTINCT(OBJ_ID_)) as num,IBMS_CLASS_CODE_ as ibmsClassCode, CLASS_CODE_ as classCode").
                eq("PROJECT_ID_", projectId).
                eq("GROUP_CODE_", groupCode).
                eq("STATE_", alarmInfo.getState()).
                eq("TREAT_STATE_", alarmInfo.getTreatState()).
                groupBy("IBMS_CLASS_CODE_");

        return infoMapper.selectList(queryCondition);
    }

    /**
     * 分页查询实时的报警记录
     */
//    public IPage<AlarmRecordPageResVO> queryPageActualAlarmRecords(BaseService<AlarmInfo> alarmRecordService, AlarmRecordPageReqVO alarmInfoPageReqVO) {
//        LambdaQueryChainWrapper<AlarmInfo> queryWrapper = getLambdaQueryChainWrapper(alarmRecordService, alarmInfoPageReqVO);
//        if (alarmInfoPageReqVO.getRealState() != null && alarmInfoPageReqVO.getRealState() == 1 && StrUtil.isNotBlank(alarmInfoPageReqVO.getOrderState())) {
//            // 处理中的报警，且工单状态不为空，获取此工单状态对应的报警ID，这里仅与每个报警下最新的工单状态做比较
//            Set<String> alarmIds = ((AlarmOrderRecordMapper)this.orderRecord.getRepository()).queryNewestAlarmIds(alarmInfoPageReqVO.getOrderState());
//            if (CollectionUtil.isEmpty(alarmIds)) {
//                return new Page<>();
//            }
//            queryWrapper.in(AlarmInfo::getId, alarmIds);
//        }
//
//        IPage<AlarmRecordPageResVO> alarmRecordPageResPage = new Page<>();
//        if (alarmInfoPageReqVO.getSize() < NUM) {
//            // 额外字段赋值
//            LocalDateTime time = LocalDateTime.now();
//            alarmRecordPageResPage = queryWrapper
//                    .page(alarmInfoPageReqVO)
//                    .convert(alarmInfo -> convertAlarmRecord(time, alarmInfoPageReqVO, alarmInfo));
//
//            return alarmRecordPageResPage;
//        } else {
//            List<AlarmInfo> list = queryWrapper.list();
//            List<AlarmRecordPageResVO> voList = new ArrayList<>();
//            for (AlarmInfo alarmInfo : list) {
//                AlarmRecordPageResVO alarmRecordPageResVO = new AlarmRecordPageResVO();
//                BeanUtils.copyProperties(alarmInfo, alarmRecordPageResVO);
//                voList.add(alarmRecordPageResVO);
//            }
//            alarmRecordPageResPage.setTotal(list.size());
//            alarmRecordPageResPage.setPages(alarmInfoPageReqVO.getPages());
//            alarmRecordPageResPage.setCurrent(alarmInfoPageReqVO.getCurrent());
//            alarmRecordPageResPage.setSize(alarmInfoPageReqVO.getSize());
//
//            return alarmRecordPageResPage.setRecords(voList);
//        }
//    }
//
//    /**
//     * 组装出实时报警记录查询的queryWrapper
//     */
//    public LambdaQueryChainWrapper<AlarmInfo> getLambdaQueryChainWrapper(BaseService<AlarmInfo> alarmRecordService, AlarmRecordPageReqVO alarmRecordPageReqVO) {
//        String groupCode = alarmRecordPageReqVO.getGroupCode();
//        String projectId = alarmRecordPageReqVO.getProjectId();
//        LambdaQueryChainWrapper<AlarmInfo> queryWrapper = getAlarmInfoLambdaQueryChainWrapper(alarmRecordService, alarmRecordPageReqVO, groupCode, projectId);
//        // 实时报警的状态处理
//        setActualAlarmStatus(queryWrapper, alarmRecordPageReqVO.getState(), alarmRecordPageReqVO.getTreatState());
//
//        // 排序
//        if (CollectionUtils.isNotEmpty(alarmRecordPageReqVO.getOrders())) {
//            StringBuilder orderPart = new StringBuilder(" order by ");
//
//            for (OrderItem order : alarmRecordPageReqVO.getOrders()) {
//                String column = order.getColumn();
//                // 给前端做兼容, state和orderState排序时第二个规则为 triggerTime desc
//                boolean needTriggerTimeDesc = false;
//
//                // 是否自动转工单
//                if ("autoToWorkOrder".equals(column)) {
//                    column = "(case when `TREAT_MODE_` = 2 then 999 else 0 end)";
//                    // 报警状态-非历史
//                } else if ("state".equals(column)) {
//                    column = "field(`state`, 2, 3, 1)";
//                    needTriggerTimeDesc = true;
//                    // 持续时间
//                } else if ("duration".equals(column)) {
//                    column = "trigger_time";
//                    order.setAsc(!order.isAsc());
//                    // 工单状态 FmWorkOrderStateEnum.COMP.type
//                } else if ("orderState".equals(column)) {
//                    column = "(case when ID_ in (select distinct ALARM_ID_ from w_alarm_order_record where (ALARM_ID_, CREATE_TIME_) in (select ALARM_ID_, MAX(CREATE_TIME_) from w_alarm_order_record group by ALARM_ID_) and ORDER_STATE_ = 3) then 999 else 0 end)";
//                    needTriggerTimeDesc = true;
//                    // 开始时间
//                } else if ("triggerTime".equals(column) || "endTime".equals(column) || "level".equals(column) || "concern".equals(column)) {
//                    column = CaseFormat.LOWER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, column);
//                } else {
//                    throw new RuntimeException("不支持的排序规则: " + column);
//                }
//                orderPart.append(column).append(" ").append(order.isAsc() ? "ASC" : "DESC").append(" ,");
//
//                if (needTriggerTimeDesc) {
//                    orderPart.append("TRIGGER_TIME_  DESC ,");
//                }
//            }
//
//            orderPart.append("ID_ DESC");
//
//            queryWrapper.last(orderPart.toString());
//            alarmRecordPageReqVO.setOrders(Collections.emptyList());
//        }
//
//        return queryWrapper;
//    }
//
//    public AlarmRecordPageResVO convertAlarmRecord(LocalDateTime time, AlarmRecordPageReqVO alarmRecordPageReqVO, AlarmInfo alarmInfo, Pair<JSONObject, JSONObject> categoryPair, Long accAlarm) {
//        AlarmRecordPageResVO alarmRecordPageResVO = new AlarmRecordPageResVO();
//        BeanUtils.copyProperties(alarmInfo, alarmRecordPageResVO);
//        //获取报警类型名称
//        alarmRecordPageResVO.setItemName(alarmInfo.getItemGroupName());
//        //获取报警级别描述
//        alarmRecordPageResVO.setLevelName(LocalCache.ALARM_LEVEL_CACHE.get(alarmInfo.getLevel()));
//        alarmRecordPageResVO.setAutoToWorkOrder(AlarmTreatModeEnum.ORDER.getType().equals(alarmInfo.getTreatMode()) ? 1 : 0);
//        alarmRecordPageResVO.setSystemName(categoryPair.getLeft().getJSONArray(CommonConstant.BELONG_SYSTEM).getJSONObject(0).getString(CommonConstant.LOCAL_NAME));
//        alarmRecordPageResVO.setClassName(categoryPair.getRight().getString(CommonConstant.NAME_STR));
//        // 计算30天累计报警 当前+历史
//        DateTime dateTime = new DateTime();
//        String endTime = DateUtil.format(dateTime, DateUtil.sdfTime);
//        dateTime.offset(DateField.DAY_OF_YEAR, -30);
//        String startTime = DateUtil.format(dateTime, DateUtil.sdfDay) + "000000";
//        alarmRecordPageResVO.setRecordCount(this.getAlarmRecordCount(alarmRecordPageResVO) + accAlarm.intValue());
//        // 获取设备类型名称
//        alarmRecordPageResVO.setIbmsClassName(getIbmsClassName(alarmInfo.getGroupCode(), alarmInfo.getProjectId(), alarmInfo.getIbmsSceneCode(), alarmRecordPageResVO.getIbmsClassCode()));
//
//        // 为空时，不进行任何统计返回
//        if (alarmRecordPageReqVO.getRealState() == null) {
//            return alarmRecordPageResVO;
//        }
//
//        if (alarmRecordPageReqVO.getRealState().intValue() == INTEGER_TWO.intValue()) {
//            // 自恢复的，只统计7日内自恢复的数量
//            JSONObject recoveryAlarm = this.getSelfRecoveryAlarm(alarmInfo.getProjectId(), alarmInfo.getItemId(), alarmInfo.getObjId(), -7);
//            alarmRecordPageResVO.setAlarmCount(recoveryAlarm.getLong("alarmCount"));
//
//            return alarmRecordPageResVO;
//        }
//
//        if (alarmRecordPageReqVO.getRealState() == 1) {
//            // 获取最新的工单信息
//            AlarmOrderRecord alarmOrderRecord = this.lambdaQueryWrapperUtil.getNewestOrderState(orderRecord, alarmInfo.getProjectId(), alarmInfo.getId());
//            alarmRecordPageResVO.setOrderState(alarmOrderRecord == null ? null : alarmOrderRecord.getOrderState());
//            alarmRecordPageResVO.setOrderStateDesc(alarmOrderRecord == null ? null : alarmOrderRecord.getOrderStateDesc());
//        }
//
//        // 未处理的和处理中统计所有的，包含所有的
//        alarmRecordPageResVO.setAlarmCount(this.totalAlarmCount(alarmInfo.getProjectId(), alarmInfo.getItemId(), alarmInfo.getObjId(), startTime, endTime));
//
//        return alarmRecordPageResVO;
//    }
    public Integer getAlarmCount(BaseService<AlarmInfo> alarmRecordService, String projectId, String itemId, String objId, String endTime, String startTime) {
        return alarmRecordService.lambdaQuery()
                .eq(StrUtil.isNotBlank(projectId), AlarmInfo::getProjectId, projectId)
                .eq(StrUtil.isNotBlank(itemId), AlarmInfo::getItemId, itemId)
                .eq(StrUtil.isNotBlank(objId), AlarmInfo::getObjId, objId)
                .ge(AlarmInfo::getTriggerTime, startTime)
                .le(AlarmInfo::getTriggerTime, endTime)
                .eq(AlarmInfo::getState, SystemConstant.INTEGER_TWO)
                .eq(AlarmInfo::getTreatState, INTEGER_ONE)
                .eq(AlarmInfo::getValid, INTEGER_ONE)
                .count();
    }

    public List<AlarmInfo> getAlarmInfos(BaseService<AlarmInfo> alarmRecordService, AlarmRecordArchiveReqVO alarmInfoArchiveReqVO) {
        LambdaQueryWrapper<AlarmInfo> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmInfo::getGroupCode, alarmInfoArchiveReqVO.getGroupCode()).eq(AlarmInfo::getProjectId, alarmInfoArchiveReqVO.getProjectId())
                .eq(CollectionUtil.isNotEmpty(alarmInfoArchiveReqVO.getObjIds()), AlarmInfo::getObjId, alarmInfoArchiveReqVO.getObjIds())
                .eq(CollectionUtil.isNotEmpty(alarmInfoArchiveReqVO.getAlarmIds()), AlarmInfo::getId, alarmInfoArchiveReqVO.getAlarmIds())
                .eq(AlarmInfo::getState, SystemConstant.INTEGER_TWO).eq(AlarmInfo::getTreatState, INTEGER_ONE)
                .eq(StrUtil.isNotBlank(alarmInfoArchiveReqVO.getItemGroupCode()), AlarmInfo::getItemGroupCode, alarmInfoArchiveReqVO.getItemGroupCode())
                .eq(StrUtil.isNotBlank(alarmInfoArchiveReqVO.getLevel()), AlarmInfo::getLevel, alarmInfoArchiveReqVO.getLevel());

        return alarmRecordService.list(queryCondition);
    }

    /**
     * 组装出实时报警记录查询的queryWrapper
     */
    public LambdaQueryChainWrapper<AlarmInfo> getLambdaQueryChainWrapper(BaseService<AlarmInfo> alarmRecordService, AlarmRecordPageReqVO alarmRecordPageReqVO) {
        String projectId = alarmRecordPageReqVO.getProjectId();
        LambdaQueryChainWrapper<AlarmInfo> queryWrapper = getAlarmInfoLambdaQueryChainWrapper(alarmRecordService, alarmRecordPageReqVO, projectId);
        // 实时报警的状态处理
        setActualAlarmStatus(queryWrapper, alarmRecordPageReqVO.getState(), alarmRecordPageReqVO.getTreatState());

        // 排序
        if (CollectionUtils.isNotEmpty(alarmRecordPageReqVO.getOrders())) {
            StringBuilder orderPart = new StringBuilder(" order by ");

            for (OrderItem order : alarmRecordPageReqVO.getOrders()) {
                String column = order.getColumn();
                // 给前端做兼容, state和orderState排序时第二个规则为 triggerTime desc
                boolean needTriggerTimeDesc = false;

                // 是否自动转工单
                if ("autoToWorkOrder".equals(column)) {
                    column = "(case when `TREAT_MODE_` = 2 then 999 else 0 end)";
                    // 报警状态-非历史
                } else if ("state".equals(column)) {
                    column = "field(`state`, 2, 3, 1)";
                    needTriggerTimeDesc = true;
                    // 持续时间
                } else if ("duration".equals(column)) {
                    column = "trigger_time";
                    order.setAsc(!order.isAsc());
                    // 工单状态 FmWorkOrderStateEnum.COMP.type
                } else if ("orderState".equals(column)) {
                    column = "(case when ID_ in (select distinct ALARM_ID_ from w_alarm_order_record where (ALARM_ID_, CREATE_TIME_) in (select ALARM_ID_, MAX(CREATE_TIME_) from w_alarm_order_record group by ALARM_ID_) and ORDER_STATE_ = 3) then 999 else 0 end)";
                    needTriggerTimeDesc = true;
                    // 开始时间
                } else if ("triggerTime".equals(column) || "endTime".equals(column) || "level".equals(column) || "concern".equals(column)) {
                    column = CaseFormat.LOWER_CAMEL.to(CaseFormat.UPPER_UNDERSCORE, column) + "_";
                } else {
                    throw new RuntimeException("不支持的排序规则: " + column);
                }
                orderPart.append(column).append(" ").append(order.isAsc() ? "ASC" : "DESC");

                if (needTriggerTimeDesc) {
                    orderPart.append(", TRIGGER_TIME_  DESC");
                }
            }

            //orderPart.append("ID_ DESC");

            queryWrapper.last(orderPart.toString());
            alarmRecordPageReqVO.setOrders(Collections.emptyList());
        }

        return queryWrapper;
    }

    /**
     * 获取指定集团项目、产品模块、设备类、报警类型的alarm_item表唯一数据
     */
    public AlarmItemProject getSpecifyItemOfEquipClass(BaseService<AlarmItemProject> alarmItemProjectService, String groupCode, String projectId, String ibmsSceneCode, String ibmsClassCode, String itemGroupCode) {
        LambdaQueryWrapper<AlarmItemProject> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmItemProject::getGroupCode, groupCode)
                .eq(AlarmItemProject::getProjectId, projectId)
                .eq(AlarmItemProject::getIbmsSceneCode, ibmsSceneCode)
                .eq(AlarmItemProject::getIbmsClassCode, ibmsClassCode)
                .eq(AlarmItemProject::getItemGroupCode, itemGroupCode)
                .eq(AlarmItemProject::getValid, 1);

        return alarmItemProjectService.getOne(queryCondition);
    }

    /**
     * 获取指定集团项目、产品模块、设备类的报警类型
     */
    public List<AlarmItemProject> listItemOfEquipClass(BaseService<AlarmItemProject> alarmItemProjectService, String groupCode, String projectId, String ibmsSceneCode, String ibmsClassCode) {
        LambdaQueryWrapper<AlarmItemProject> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmItemProject::getGroupCode, groupCode)
                .eq(AlarmItemProject::getProjectId, projectId)
                .eq(AlarmItemProject::getIbmsSceneCode, ibmsSceneCode)
                .eq(AlarmItemProject::getIbmsClassCode, ibmsClassCode)
                .eq(AlarmItemProject::getValid, 1);

        return alarmItemProjectService.list(queryCondition);
    }

    public List<AlarmItemProject> getAlarmItemProjects(BaseService<AlarmItemProject> alarmItemProjectService, String ibmsSceneCode, String ibmsClassCode, String projectId, String groupCode) {
        LambdaQueryWrapper<AlarmItemProject> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmItemProject::getGroupCode, groupCode)
                .eq(AlarmItemProject::getProjectId, projectId)
                .eq(AlarmItemProject::getIbmsSceneCode, ibmsSceneCode)
                .eq(AlarmItemProject::getIbmsClassCode, ibmsClassCode)
                .eq(AlarmItemProject::getValid, 1)
                .orderByAsc(AlarmItemProject::getSort);

        return alarmItemProjectService.list(queryCondition);
    }

    public List<AlarmItemProject> queryAlarmItemList(BaseService<AlarmItemProject> alarmItemProjectService, String groupCode, String projectId, String ibmsSceneCode, String ibmsClassCode) {
        LambdaQueryWrapper<AlarmItemProject> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmItemProject::getGroupCode, groupCode)
                .eq(AlarmItemProject::getProjectId, projectId)
                .eq(AlarmItemProject::getIbmsSceneCode, ibmsSceneCode)
                .eq(AlarmItemProject::getIbmsClassCode, ibmsClassCode)
                .eq(AlarmItemProject::getValid, 1)
                .orderByAsc(AlarmItemProject::getSort);

        return alarmItemProjectService.list(queryCondition);
    }

    public List<AlarmItemProject> getAlarmItemProjects(BaseService<AlarmItemProject> alarmItemProjectService, AlarmTypeProjectReqVO alarmTypeProjectReqVO) {
        LambdaQueryWrapper<AlarmItemProject> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(AlarmItemProject::getGroupCode, alarmTypeProjectReqVO.getGroupCode());
        lambdaQueryWrapper.eq(AlarmItemProject::getProjectId, alarmTypeProjectReqVO.getProjectId());

        return alarmItemProjectService.getRepository().selectList(lambdaQueryWrapper);
    }

    public List<AlarmDefine> getAlarmDefines(BaseService<AlarmDefine> alarmDefineService, String groupCode, String projectId) {
        // 获取alarmConfig中所有的产品模块和设备类编码
        QueryWrapper<AlarmDefine> queryCondition = new QueryWrapper<>();
        queryCondition.select("DISTINCT IBMS_SCENE_CODE_, IBMS_CLASS_CODE_");
        queryCondition.eq("GROUP_CODE_", groupCode).eq("PROJECT_ID_", projectId).eq("VALID_", INTEGER_ONE);

        return alarmDefineService.list(queryCondition);
    }

    /**
     * 当前设备的当前报警类型的最近30天报警条数
     */
    public Integer getAlarmRecordCount(BaseService<AlarmInfo> alarmRecordService, AlarmRecordPageResVO alarmRecordPageResVO) {
        return alarmRecordService.lambdaQuery()
                .eq(AlarmInfo::getObjId, alarmRecordPageResVO.getObjId())
                .eq(AlarmInfo::getItemId, alarmRecordPageResVO.getItemId())
                .eq(AlarmInfo::getProjectId, alarmRecordPageResVO.getProjectId())
                .eq(AlarmInfo::getGroupCode, alarmRecordPageResVO.getGroupCode())
                .ge(AlarmInfo::getTriggerTime, LocalDateTime.now().minusDays(30).toLocalDate())
                .count();
    }

    public void deleteAlarmSegregate(BaseService<AlarmSegregate> alarmSegregateService, AlarmSegregate alarmSegregate, Set<String> objIds) {
        // 正常，删除报警隔离详情
        LambdaQueryWrapper<AlarmSegregate> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmSegregate::getGroupCode, alarmSegregate.getGroupCode())
                .eq(AlarmSegregate::getProjectId, alarmSegregate.getProjectId())
                .eq(AlarmSegregate::getItemId, alarmSegregate.getItemId());
        if (CollectionUtils.isNotEmpty(objIds)) {
            queryCondition.in(AlarmSegregate::getObjId, objIds);
        }
        alarmSegregateService.getRepository().delete(queryCondition);
    }

    public void batchCreateAlarmCategoryProject(BaseService<AlarmTypeProject> alarmTypeProjectService, AlarmTypeSaveReqVO alarmTypeSaveReqVO) {
        LambdaQueryWrapper<AlarmTypeProject> queryCondition = new AlarmTypeProject.BuilderQueryWrapper()
                .groupCodeEq(alarmTypeSaveReqVO.getGroupCode())
                .projectIdEq(alarmTypeSaveReqVO.getProjectId())
                .builder();
        alarmTypeProjectService.remove(queryCondition);
    }

    /**
     * 获取参数构造链
     */
    public LambdaQueryChainWrapper<AlarmInfo> getChainWrapper(BaseService<AlarmInfo> alarmRecordService, AlarmRecordCountReqVO alarmInfoCountDto) {
        LambdaQueryChainWrapper<AlarmInfo> chainWrapper = alarmRecordService.lambdaQuery()
                .eq(AlarmInfo::getProjectId, alarmInfoCountDto.getProjectId())
                .eq(AlarmInfo::getGroupCode, alarmInfoCountDto.getGroupCode())
                .eq(alarmInfoCountDto.getConcern() != null, AlarmInfo::getConcern, alarmInfoCountDto.getConcern())
                .eq(alarmInfoCountDto.getAlarmSource() != null, AlarmInfo::getAlarmSource, alarmInfoCountDto.getAlarmSource())
                .eq(StrUtil.isNotBlank(alarmInfoCountDto.getLevel()), AlarmInfo::getLevel, alarmInfoCountDto.getLevel())
                .eq(StrUtil.isNotBlank(alarmInfoCountDto.getObjId()), AlarmInfo::getObjId, alarmInfoCountDto.getObjId())
                .eq(StrUtil.isNotBlank(alarmInfoCountDto.getItemId()), AlarmInfo::getItemId, alarmInfoCountDto.getItemId())
                .eq(StrUtil.isNotBlank(alarmInfoCountDto.getIbmsSceneCode()), AlarmInfo::getIbmsSceneCode, alarmInfoCountDto.getIbmsSceneCode())
                .eq(StrUtil.isNotBlank(alarmInfoCountDto.getIbmsClassCode()), AlarmInfo::getIbmsClassCode, alarmInfoCountDto.getIbmsClassCode())
                .eq(StrUtil.isNotBlank(alarmInfoCountDto.getItemGroupCode()), AlarmInfo::getItemGroupCode, alarmInfoCountDto.getItemGroupCode())
                .le(StrUtil.isNotBlank(alarmInfoCountDto.getEndTime()), AlarmInfo::getTriggerTime, alarmInfoCountDto.getEndTime())
                .ge(StrUtil.isNotBlank(alarmInfoCountDto.getStartTime()), AlarmInfo::getTriggerTime, alarmInfoCountDto.getStartTime())
                .eq(alarmInfoCountDto.getClassStatus() != null, AlarmInfo::getClassStatus, alarmInfoCountDto.getClassStatus())
                .eq(AlarmInfo::getValid, INTEGER_ONE);

        return chainWrapper;
    }

    public void setActualAlarmLevel(LambdaQueryChainWrapper<AlarmInfo> queryWrapper, Integer level) {
        queryWrapper.eq(AlarmInfo::getLevel, level);
    }

    public Integer getAlarmRecordCount(BaseService<AlarmInfo> alarmInfoService, String projectId, String itemId, String objId, String startTime, String endTime) {
        return alarmInfoService.lambdaQuery()
                .eq(AlarmInfo::getProjectId, projectId)
                .eq(StrUtil.isNotBlank(itemId), AlarmInfo::getItemId, itemId)
                .eq(StrUtil.isNotBlank(objId), AlarmInfo::getObjId, objId)
                .le(StrUtil.isNotBlank(endTime), AlarmInfo::getTriggerTime, endTime)
                .ge(StrUtil.isNotBlank(startTime), AlarmInfo::getTriggerTime, startTime)
                .eq(AlarmInfo::getValid, INTEGER_ONE)
                .count();
    }

    public List<AlarmInfo> getAlarmInfos(BaseService<AlarmInfo> alarmInfoService, JSONObject requestParam) {
        return alarmInfoService.lambdaQuery()
                .eq(AlarmInfo::getProjectId, requestParam.getString(CommonConstant.PROJECT_ID))
                .eq(AlarmInfo::getGroupCode, requestParam.getString(CommonConstant.GROUP_CODE))
                .and(queryWrapper -> queryWrapper
                        .eq(AlarmInfo::getTreatState, AlarmTreatStateEnum.COMPLETED.getType())
                        .or()
                        .eq(AlarmInfo::getState, AlarmStateEnum.EXPIRE.getType()))
                .list();
    }

    public List<AlarmDefine> getAlarmDefines(BaseService<AlarmDefine> alarmDefineService, String projectId) {
        return alarmDefineService.lambdaQuery()
                .eq(AlarmDefine::getGroupCode, CommonConstant.WD_STR)
                .eq(AlarmDefine::getProjectId, projectId)
                .eq(AlarmDefine::getValid, NumberUtils.INTEGER_ONE)
                .list();
    }

    public List<AlarmDefine> getAlarmDefines(BaseService<AlarmDefine> alarmDefineService, List<String> configIds) {
        return alarmDefineService.lambdaQuery()
                .in(AlarmDefine::getId, configIds)
                .eq(AlarmDefine::getValid, NumberUtils.INTEGER_ONE)
                .list();
    }

    public List<AlarmSegregate> getAlarmSegregates(BaseService<AlarmSegregate> alarmSegregateService, String projectId) {
        return alarmSegregateService.lambdaQuery()
                .eq(AlarmSegregate::getGroupCode, CommonConstant.WD_STR)
                .eq(AlarmSegregate::getProjectId, projectId)
                .list();
    }

    public Integer getAlarmOrderRecordCount(BaseService<AlarmOrderRecord> alarmOrderRecordService, AlarmInfo alarmInfo) {
        return alarmOrderRecordService.lambdaQuery()
                .eq(AlarmOrderRecord::getAlarmId, alarmInfo.getId())
                .count();
    }

    public void updateAlarmDefine(BaseService<AlarmDefine> alarmDefineService, List<String> configIds, int openStatus) {
        alarmDefineService.lambdaUpdate()
                .in(AlarmDefine::getId, configIds)
                .set(AlarmDefine::getOpen, openStatus)
                .update(new AlarmDefine());
    }

    public List<AlarmTrigger> getAlarmTriggers(BaseService<AlarmTrigger> alarmTriggerService, AlarmTrigger alarmTrigger, ConfigExcelVersion configExcelVersion) {
        LambdaQueryWrapper<AlarmTrigger> queryCondition = new LambdaQueryWrapper<>();
        if (com.redxun.common.tool.StringUtils.isNotBlank(alarmTrigger.getIbmsSceneCode())) {
            queryCondition.eq(AlarmTrigger::getIbmsSceneCode, alarmTrigger.getIbmsSceneCode());
        }
        if (com.redxun.common.tool.StringUtils.isNotBlank(alarmTrigger.getIbmsClassCode())) {
            queryCondition.eq(AlarmTrigger::getIbmsClassCode, alarmTrigger.getIbmsClassCode());
        }
        if (com.redxun.common.tool.StringUtils.isNotBlank(alarmTrigger.getCategoryGroupCode())) {
            queryCondition.eq(AlarmTrigger::getCategoryGroupCode, alarmTrigger.getCategoryGroupCode());
        }

        queryCondition.eq(AlarmTrigger::getValid, NumberUtils.INTEGER_ONE);

        if (com.redxun.common.tool.StringUtils.isNotBlank(alarmTrigger.getVersionId())) {
            queryCondition.eq(AlarmTrigger::getVersionId, alarmTrigger.getVersionId());
        } else {
            // 指定业务表的最新版本信息
            if (configExcelVersion != null) {
                queryCondition.eq(AlarmTrigger::getVersionId, configExcelVersion.getId());
            }
        }
        queryCondition.orderByAsc(AlarmTrigger::getSequence);

        return alarmTriggerService.list(queryCondition);
    }

    public List<AlarmTypeProject> getAlarmTypeProjects(BaseService<AlarmTypeProject> alarmTypeProjectService, AlarmTypeQueryReqVO alarmTypeQueryReqVO) {
        LambdaQueryWrapper<AlarmTypeProject> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(com.redxun.common.tool.StringUtils.isNotBlank(alarmTypeQueryReqVO.getGroupCode()), AlarmTypeProject::getGroupCode, alarmTypeQueryReqVO.getGroupCode())
                .eq(com.redxun.common.tool.StringUtils.isNotBlank(alarmTypeQueryReqVO.getProjectId()), AlarmTypeProject::getProjectId, alarmTypeQueryReqVO.getProjectId())
                .like(com.redxun.common.tool.StringUtils.isNotBlank(alarmTypeQueryReqVO.getCategoryGroupName()), AlarmTypeProject::getCategoryGroupName, alarmTypeQueryReqVO.getCategoryGroupName())
                .eq(AlarmTypeProject::getValid, NumberUtils.INTEGER_ONE)
                .orderByAsc(AlarmTypeProject::getSequence);

        return alarmTypeProjectService.list(queryCondition);
    }

    public AlarmOrderConfig getAlarmOrderConfig(BaseService<AlarmOrderConfig> alarmOrderConfigService, String projectId) {
        LambdaQueryWrapper<AlarmOrderConfig> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmOrderConfig::getProjectId, projectId);

        return alarmOrderConfigService.getOne(queryCondition);
    }

    public long getCount(BaseService<ConfigExcelVersion> configExcelVersionService, String tableName) {
        LambdaQueryWrapper<ConfigExcelVersion> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(ConfigExcelVersion::getTableName, tableName);

        return configExcelVersionService.count(queryCondition);
    }

    public List<AlarmDefine> getAlarmDefines(BaseService<AlarmDefine> alarmDefineService, List<AlarmDefine> alarmDefineList, List<String> updateIds) {
        LambdaQueryWrapper<AlarmDefine> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.in(AlarmDefine::getId, updateIds);
        alarmDefineList = alarmDefineService.list(queryCondition);

        return alarmDefineList;
    }

    public List<AlarmDefine> getAlarmDefines(BaseDao<AlarmDefine> defineMapper, AlarmDefineBatchSaveVO alarmDefineBatchSaveVO) {
        LambdaQueryWrapper<AlarmDefine> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(AlarmDefine::getItemId, alarmDefineBatchSaveVO.getItemId());

        return defineMapper.selectList(queryCondition);
    }

    public List<ConfigExcelVersion> getConfigExcelVersions(BaseService<ConfigExcelVersion> configExcelVersionService, String tableName) {
        LambdaQueryWrapper<ConfigExcelVersion> queryCondition = new LambdaQueryWrapper<>();
        queryCondition.eq(ConfigExcelVersion::getTableName, tableName);
        // 根据版本号降序
        queryCondition.orderByDesc(ConfigExcelVersion::getVersionAutoIncrement);

        return configExcelVersionService.list(queryCondition);
    }

    public void updateAlarmDefine(BaseService<AlarmDefine> alarmDefineService, AlarmDefine alarmDefine, List<String> updateIds) {
        LambdaUpdateWrapper<AlarmDefine> updateCondition = new UpdateWrapper<AlarmDefine>().lambda();
        updateCondition.set(AlarmDefine::getAutoToWorkOrder, alarmDefine.getAutoToWorkOrder())
                .in(AlarmDefine::getId, updateIds);
        alarmDefineService.update(updateCondition);
    }

    public AlarmRecordCountVO actualAlarmRecordCount(BaseService<AlarmInfo> alarmRecordService, AlarmRecordCountReqVO alarmRecordCountReqVO) {
        AlarmRecordCountVO res = new AlarmRecordCountVO();
        // 未处理
        LambdaQueryChainWrapper<AlarmInfo> lambdaQueryChainWrapper = this.getChainWrapper(alarmRecordService, alarmRecordCountReqVO);
        this.setActualAlarmStatus(lambdaQueryChainWrapper, AlarmStateEnum.NOT_STARTED.getType(), AlarmTreatStateEnum.NOT_STARTED.getType());
        Integer num = lambdaQueryChainWrapper.count();
        res.setUntreatedCount(num == null ? INTEGER_ZERO : num);
        // 处理中
        LambdaQueryChainWrapper<AlarmInfo> lambdaQueryChainWrapper1 = this.getChainWrapper(alarmRecordService, alarmRecordCountReqVO);
        this.setActualAlarmStatus(lambdaQueryChainWrapper1, null, AlarmTreatStateEnum.HANDLING.getType());
        num = lambdaQueryChainWrapper1.count();
        res.setProcessingCount(num == null ? INTEGER_ZERO : num);
        // 自恢复
        LambdaQueryChainWrapper<AlarmInfo> lambdaQueryChainWrapper2 = this.getChainWrapper(alarmRecordService, alarmRecordCountReqVO);
        this.setActualAlarmStatus(lambdaQueryChainWrapper2, AlarmStateEnum.RECOVERED.getType(), AlarmTreatStateEnum.NOT_STARTED.getType());
        num = lambdaQueryChainWrapper2.count();
        res.setRestoredCount(num == null ? INTEGER_ZERO : num);

        return res;
    }

    public List<AlarmDefine> getAlarmDefines(Map<String, JSONObject> rwdObjectMap, List<String> objIdList, AlarmDefineBatchSaveVO alarmDefineBatchSaveVO, Map<String, AlarmDefine> oldObjIdMap, Map<String, JSONObject> equipPositionMap) {
        List<AlarmDefine> alarmDefineList = new ArrayList<>();
        for (String objId : objIdList) {
            //获取管理范围当前设备的相关
            JSONObject object = rwdObjectMap.get(objId);
            //判断当前的报警定义之前是否已经存在
            AlarmDefine oldAlarmDefine = oldObjIdMap.get(objId);
            AlarmDefine newAlarmDefine;
            if (oldAlarmDefine != null) {
                newAlarmDefine = oldAlarmDefine;
                newAlarmDefine.setUpdateTime(new Date());
                newAlarmDefine.setUpdateUser(alarmDefineBatchSaveVO.getUserId());
                BeanUtils.copyProperties(alarmDefineBatchSaveVO, newAlarmDefine, CommonConstant.OPEN_STR, CommonConstant.REMARK_STR);
            } else {
                //如果之前不存在则新建报警定义，并赋默认值
                newAlarmDefine = new AlarmDefine();
                BeanUtils.copyProperties(alarmDefineBatchSaveVO, newAlarmDefine);
                newAlarmDefine.setObjId(objId);
                newAlarmDefine.setId(IdWorker.getIdStr());
                newAlarmDefine.setOpen(INTEGER_ONE);
                newAlarmDefine.setCreateTime(new Date());
                newAlarmDefine.setCreateUser(alarmDefineBatchSaveVO.getUserId());
            }
            newAlarmDefine.setCondition(JsonUtil.toJsonString(alarmDefineBatchSaveVO.getCondition()));
            // 空间信息
            JSONObject locationVO = equipPositionMap.get(objId);
            if (locationVO != null) {
                if (locationVO.getJSONArray(CommonConstant.BELONG_SPACE) != null && locationVO.getJSONArray(CommonConstant.BELONG_SPACE).size() != INTEGER_ZERO) {
                    newAlarmDefine.setSpaceId(locationVO.getJSONArray(CommonConstant.BELONG_SPACE).getJSONObject(INTEGER_ZERO).getString(CommonConstant.ID));
                    newAlarmDefine.setSpaceName(locationVO.getJSONArray(CommonConstant.BELONG_SPACE).getJSONObject(INTEGER_ZERO).getString(CommonConstant.LOCAL_NAME));
                }
                newAlarmDefine.setFloorId(locationVO.getString(CommonConstant.FLOOR_ID));
                newAlarmDefine.setFloorName(locationVO.getString(CommonConstant.FLOOR_NAME));
            }
            newAlarmDefine.setClassStatus(alarmDefineBatchSaveVO.getClassStatus());
            newAlarmDefine.setLocalName(DmpResponseUtil.getLocalName(object));
            newAlarmDefine.setLocalId(DmpResponseUtil.getLocalId(object));
            // 增加默认
            alarmDefineList.add(newAlarmDefine);
        }

        return alarmDefineList;
    }

    public AlarmInfo updateAlarmInfo(BaseService<AlarmInfo> alarmRecordService, AlarmInfo oldAlarmInfo, AlarmRecordCommentVO alarmRecordCommentVO, Integer treatModel, Integer treatState, Integer nature) {
        AlarmInfo newInfo = new AlarmInfo();
        BeanUtils.copyProperties(oldAlarmInfo, newInfo);
        newInfo.setOldState(oldAlarmInfo.getState());
        newInfo.setOldNature(oldAlarmInfo.getNature());
        newInfo.setOldTreatMode(oldAlarmInfo.getTreatMode());
        newInfo.setOldTreatState(oldAlarmInfo.getTreatState());
        newInfo.setNature(nature);
        newInfo.setTreatMode(treatModel);
        newInfo.setTreatState(treatState);

        JSONArray comment = JsonUtil.parseJsonArray(oldAlarmInfo.getComment());
        comment = comment == null ? new JSONArray() : comment;
        comment.add(alarmRecordCommentVO);
        newInfo.setComment(JsonUtil.toJsonString(comment));
        // 更新现有的报警
        alarmRecordService.updateById(newInfo);

        return newInfo;
    }

    public void batchDeleteByPkIds(BaseService<AlarmSegregate> alarmSegregateService, List<String> pkIds) {
        if (CollectionUtil.isNotEmpty(pkIds)) {
            LambdaQueryWrapper<AlarmSegregate> queryWrapper = new QueryWrapper<AlarmSegregate>().lambda();
            queryWrapper.in(AlarmSegregate::getId, pkIds);
            alarmSegregateService.getRepository().delete(queryWrapper);
        }
    }

    public List<AlarmOrderRecord> getAlarmOrderRecords(BaseService<AlarmOrderRecord> alarmOrderRecordService, IdsReqVO idsReqVO) {
        QueryWrapper<AlarmOrderRecord> queryCondition = new QueryWrapper<>();
        LambdaQueryWrapper<AlarmOrderRecord> in = queryCondition.lambda()
                .in(AlarmOrderRecord::getAlarmId, idsReqVO.getIds());

        return alarmOrderRecordService.list(in);
    }

    public int getCount(BaseService<AlarmInfo> alarmRecordService, AlarmRecordCreateVO createVO, String objId, String itemId) {
        QueryWrapper<AlarmInfo> queryCondition = new QueryWrapper<>();
        queryCondition.lambda()
                .eq(AlarmInfo::getGroupCode, createVO.getGroupCode())
                .eq(AlarmInfo::getProjectId, createVO.getProjectId())
                .eq(AlarmInfo::getObjId, objId)
                .eq(AlarmInfo::getItemId, itemId)
                .eq(AlarmInfo::getState, AlarmStateEnum.NOT_STARTED.getType())
                .ne(AlarmInfo::getTreatState, AlarmTreatStateEnum.COMPLETED.getType());

        return alarmRecordService.count(queryCondition);
    }

    public AlarmOrderRecord getAlarmOrderRecord(BaseService<AlarmInfo> alarmRecordService, AlarmInfo record, AlarmRecordCommentVO alarmRecordCommentVO, String orderId, String workOrderType, String orderState, String orderStateDesc, String orderSource) {
        AlarmOrderRecord alarmOrderRecord = new AlarmOrderRecord();
        alarmOrderRecord.setGroupCode(record.getGroupCode());
        alarmOrderRecord.setProjectId(record.getProjectId());
        alarmOrderRecord.setAlarmId(record.getId());
        alarmOrderRecord.setId(orderId);
        alarmOrderRecord.setOrderType(workOrderType);
        alarmOrderRecord.setOrderState(orderState);
        alarmOrderRecord.setObjId(record.getObjId());
        alarmOrderRecord.setItemId(record.getItemId());
        alarmOrderRecord.setOrderStateDesc(orderStateDesc);
        alarmOrderRecord.setOrderSource(orderSource);
        alarmOrderRecord.setCreateTime(new Date());
        alarmOrderRecord.setUpdateTime(new Date());
        alarmOrderRecord.setRemark(alarmRecordCommentVO.getContent());

        //查询报警信息
        AlarmInfo alarmInfo = alarmRecordService.getById(record.getId());
        alarmOrderRecord.setTriggerTime(alarmInfo.getTriggerTime().toLocalDate() + " " + alarmInfo.getTriggerTime().toLocalTime());
        alarmOrderRecord.setSystemCode(alarmInfo.getIbmsSceneCode());
        alarmOrderRecord.setClassCode(alarmInfo.getClassCode());
        alarmOrderRecord.setItemGroupName(alarmInfo.getItemGroupName());
        alarmOrderRecord.setItemGroupCode(alarmInfo.getItemGroupCode());

        return alarmOrderRecord;
    }
}