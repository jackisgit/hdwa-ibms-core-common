package com.redxun.core.util.alarm;

import cn.hutool.core.util.StrUtil;
import com.redxun.core.entity.alarm.request.AlarmRecordCountReqVO;
import com.redxun.core.entity.alarm.request.AlarmRecordHistoryPageParamReqVO;
import com.redxun.core.entity.alarm.request.AlarmRecordPageReqVO;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;

import java.util.Optional;

public class ESBoolQueryBuilderUtil {

    /**
     * 获取查询条件对象
     */
    public static  BoolQueryBuilder getBoolQueryBuilder(BoolQueryBuilder queryCondition, AlarmRecordCountReqVO alarmInfoCountReqVO) {
        if (queryCondition == null) {
            queryCondition = QueryBuilders.boolQuery();
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getStartTime()) && StrUtil.isNotBlank(alarmInfoCountReqVO.getEndTime())) {
            queryCondition.must(QueryBuilders.rangeQuery("triggerTime").from(alarmInfoCountReqVO.getStartTime()).to(alarmInfoCountReqVO.getEndTime()));
        } else if (StrUtil.isNotBlank(alarmInfoCountReqVO.getStartTime())) {
            queryCondition.must(QueryBuilders.rangeQuery("triggerTime").gte(alarmInfoCountReqVO.getStartTime()));
        } else if (StrUtil.isNotBlank(alarmInfoCountReqVO.getEndTime())) {
            queryCondition.must(QueryBuilders.rangeQuery("triggerTime").lte(alarmInfoCountReqVO.getEndTime()));
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getGroupCode())) {
            queryCondition.must(QueryBuilders.termQuery("groupCode", alarmInfoCountReqVO.getGroupCode()));
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getProjectId())) {
            queryCondition.must(QueryBuilders.termQuery("projectId", alarmInfoCountReqVO.getProjectId()));
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getIbmsSceneCode())) {
            queryCondition.must(QueryBuilders.termQuery("ibmsSceneCode", alarmInfoCountReqVO.getIbmsSceneCode()));
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getIbmsClassCode())) {
            queryCondition.must(QueryBuilders.termQuery("ibmsClassCode", alarmInfoCountReqVO.getIbmsClassCode()));
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getItemGroupCode())) {
            queryCondition.must(QueryBuilders.termQuery("itemGroupCode", alarmInfoCountReqVO.getItemGroupCode()));
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getObjId())) {
            queryCondition.must(QueryBuilders.termQuery("objId", alarmInfoCountReqVO.getObjId()));
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getItemId())) {
            queryCondition.must(QueryBuilders.termQuery("itemId", alarmInfoCountReqVO.getItemId()));
        }
        if (StrUtil.isNotBlank(alarmInfoCountReqVO.getLevel())) {
            queryCondition.must(QueryBuilders.termQuery("level", alarmInfoCountReqVO.getLevel()));
        }
        if (alarmInfoCountReqVO.getConcern() != null) {
            queryCondition.must(QueryBuilders.termQuery("concern", alarmInfoCountReqVO.getConcern()));
        }
        if (alarmInfoCountReqVO.getAlarmSource() != null) {
            queryCondition.must(QueryBuilders.termQuery("alarmSource", alarmInfoCountReqVO.getAlarmSource()));
        }
        if (alarmInfoCountReqVO.getClassStatus() != null) {
            queryCondition.must(QueryBuilders.termQuery("classStatus", alarmInfoCountReqVO.getClassStatus()));
        }
        return queryCondition;
    }

    public static  BoolQueryBuilder getBoolQueryBuilder(AlarmRecordHistoryPageParamReqVO param) {
        BoolQueryBuilder queryBuilder = QueryBuilders.boolQuery();
        if (StrUtil.isNotBlank(param.getStartTime()) && StrUtil.isNotBlank(param.getEndTime())) {
            queryBuilder.must(QueryBuilders.rangeQuery("triggerTime").from(param.getStartTime()).to(param.getEndTime()));
        } else if (StrUtil.isNotBlank(param.getStartTime())) {
            queryBuilder.must(QueryBuilders.rangeQuery("triggerTime").gte(param.getStartTime()));
        } else if (StrUtil.isNotBlank(param.getEndTime())) {
            queryBuilder.must(QueryBuilders.rangeQuery("triggerTime").lte(param.getEndTime()));
        }
        if (StrUtil.isNotBlank(param.getKeyWord())) {
            BoolQueryBuilder shouldBoolQueryBuilder = getShouldBoolQueryBuilder(null, param.getKeyWord());
            queryBuilder.must(shouldBoolQueryBuilder);
        }
        if (StrUtil.isNotBlank(param.getGroupCode())) {
            queryBuilder.must(QueryBuilders.termQuery("groupCode", param.getGroupCode()));
        }
        if (StrUtil.isNotBlank(param.getProjectId())) {
            queryBuilder.must(QueryBuilders.termQuery("projectId", param.getProjectId()));
        }
        if (StrUtil.isNotBlank(param.getLevel())) {
            queryBuilder.must(QueryBuilders.termQuery("level", param.getLevel()));
        }
        Optional.ofNullable(param.getConcern()).ifPresent(o -> queryBuilder.must(QueryBuilders.termQuery("concern", o)));
        Optional.ofNullable(param.getType()).ifPresent(o -> queryBuilder.must(QueryBuilders.termQuery("condition.configs.leftcondition.type", o)));

        return queryBuilder;
    }

    /**
     * 模糊查询
     */
    public static BoolQueryBuilder getShouldBoolQueryBuilder(BoolQueryBuilder queryCondition, String keyword) {
        if (queryCondition == null) {
            queryCondition = QueryBuilders.boolQuery();
        }
        queryCondition.should(QueryBuilders.matchPhraseQuery("name", keyword));
        queryCondition.should(QueryBuilders.matchPhraseQuery("comment.content", keyword));
        queryCondition.should(QueryBuilders.matchPhraseQuery("objName", keyword));
        queryCondition.should(QueryBuilders.matchPhraseQuery("objCode", keyword));

        return queryCondition;
    }

    public static BoolQueryBuilder getHisAlarmRecordCountBoolQueryBuilder(String projectId, String itemId, String objId, Integer state, Integer treatState,
                                                                          String startTime, String endTime) {
        BoolQueryBuilder queryCondition = QueryBuilders.boolQuery();
        if (StrUtil.isNotBlank(projectId)) {
            queryCondition.must(QueryBuilders.termQuery("projectId", projectId));
        }
        if (StrUtil.isNotBlank(objId)) {
            queryCondition.must(QueryBuilders.termQuery("objId", objId));
        }
        if (StrUtil.isNotBlank(itemId)) {
            queryCondition.must(QueryBuilders.termQuery("itemId", itemId));
        }
        if (state != null) {
            queryCondition.must(QueryBuilders.termQuery("state", state));
        }
        if (treatState != null) {
            queryCondition.must(QueryBuilders.termQuery("treatState", treatState));
        }
        if (StrUtil.isNotBlank(startTime)) {
            queryCondition.must(QueryBuilders.termQuery("triggerTime", startTime));
        }
        if (StrUtil.isNotBlank(endTime)) {
            queryCondition.must(QueryBuilders.termQuery("endTime", endTime));
        }

        return queryCondition;
    }

    /**
     * 获取查询条件对象
     */
    public static BoolQueryBuilder getBoolQueryBuilder(BoolQueryBuilder queryCondition, AlarmRecordPageReqVO alarmInfoPageReqVO) {
        if (queryCondition == null) {
            queryCondition = QueryBuilders.boolQuery();
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getStartTime()) && StrUtil.isNotBlank(alarmInfoPageReqVO.getEndTime())) {
            queryCondition.must(QueryBuilders.rangeQuery("triggerTime").from(alarmInfoPageReqVO.getStartTime()).to(alarmInfoPageReqVO.getEndTime()));
        } else if (StrUtil.isNotBlank(alarmInfoPageReqVO.getStartTime())) {
            queryCondition.must(QueryBuilders.rangeQuery("triggerTime").gte(alarmInfoPageReqVO.getStartTime()));
        } else if (StrUtil.isNotBlank(alarmInfoPageReqVO.getEndTime())) {
            queryCondition.must(QueryBuilders.rangeQuery("triggerTime").lte(alarmInfoPageReqVO.getEndTime()));
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getQueryId())) {
            queryCondition.must(QueryBuilders.termQuery("queryId", alarmInfoPageReqVO.getQueryId()));
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getKeyWord())) {
            BoolQueryBuilder queryBuilder = ESBoolQueryBuilderUtil.getShouldBoolQueryBuilder(null, alarmInfoPageReqVO.getKeyWord());
            queryCondition.must(queryBuilder);
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getGroupCode())) {
            queryCondition.must(QueryBuilders.termQuery("groupCode", alarmInfoPageReqVO.getGroupCode()));
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getProjectId())) {
            queryCondition.must(QueryBuilders.termQuery("projectId", alarmInfoPageReqVO.getProjectId()));
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getObjId())) {
            queryCondition.must(QueryBuilders.termQuery("objId", alarmInfoPageReqVO.getObjId()));
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getItemId())) {
            queryCondition.must(QueryBuilders.termQuery("itemId", alarmInfoPageReqVO.getItemId()));
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getItemGroupCode())) {
            queryCondition.must(QueryBuilders.termQuery("itemGroupCode", alarmInfoPageReqVO.getItemGroupCode()));
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getLevel())) {
            queryCondition.must(QueryBuilders.termQuery("level", alarmInfoPageReqVO.getLevel()));
        }
        if (StrUtil.isNotBlank(alarmInfoPageReqVO.getIbmsClassCode())) {
            queryCondition.must(QueryBuilders.termQuery("ibmsClassCode", alarmInfoPageReqVO.getIbmsClassCode()));
        }
        if (alarmInfoPageReqVO.getConcern() != null) {
            queryCondition.must(QueryBuilders.termQuery("concern", alarmInfoPageReqVO.getConcern()));
        }
        if (alarmInfoPageReqVO.getState() != null) {
            queryCondition.must(QueryBuilders.termQuery("state", alarmInfoPageReqVO.getState()));
        }
        if (alarmInfoPageReqVO.getNature() != null) {
            queryCondition.must(QueryBuilders.termQuery("nature", alarmInfoPageReqVO.getNature()));
        }
        if (alarmInfoPageReqVO.getTreatState() != null) {
            queryCondition.must(QueryBuilders.termQuery("treatState", alarmInfoPageReqVO.getTreatState()));
        }
        if (alarmInfoPageReqVO.getTreatMode() != null) {
            queryCondition.must(QueryBuilders.termQuery("treatMode", alarmInfoPageReqVO.getTreatMode()));
        }
        if (alarmInfoPageReqVO.getAutoToWorkOrder() != null) {
            queryCondition.must(QueryBuilders.termQuery("autoToWorkOrder", alarmInfoPageReqVO.getAutoToWorkOrder()));
        }
        if (alarmInfoPageReqVO.getAlarmSource() != null) {
            queryCondition.must(QueryBuilders.termQuery("alarmSource", alarmInfoPageReqVO.getAlarmSource()));
        }
        if (alarmInfoPageReqVO.getIbmsSceneCode() != null) {
            queryCondition.must(QueryBuilders.termQuery("ibmsSceneCode", alarmInfoPageReqVO.getIbmsSceneCode()));
        }
        if (alarmInfoPageReqVO.getTreatMethod() != null) {
            queryCondition.must(QueryBuilders.termQuery("treatMethod", alarmInfoPageReqVO.getTreatMethod()));
        }

        return queryCondition;
    }
}