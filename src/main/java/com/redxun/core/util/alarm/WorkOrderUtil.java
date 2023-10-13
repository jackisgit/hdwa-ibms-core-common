package com.redxun.core.util.alarm;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Lists;
import com.redxun.common.base.db.BaseService;
import com.redxun.common.base.entity.JsonResult;
import com.redxun.core.constant.alarm.*;
import com.redxun.core.entity.DmpInParam;
import com.redxun.core.entity.DmpResult;
import com.redxun.core.entity.alarm.AlarmInfoVO;
import com.redxun.core.entity.alarm.AlarmRecordCommentVO;
import com.redxun.core.entity.alarm.FmStandardWorkOrderVO;
import com.redxun.core.entity.alarm.FmWorkOrderExcelVO;
import com.redxun.core.entity.alarm.entity.AlarmInfo;
import com.redxun.core.entity.alarm.entity.AlarmOrderConfig;
import com.redxun.core.entity.alarm.entity.AlarmOrderRecord;
import com.redxun.core.entity.alarm.request.FmWorkOrderReqVO;
import com.redxun.core.feign.DmpFeignClient;
import com.redxun.core.util.common.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.entity.ContentType;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

import static cn.hutool.core.util.StrUtil.DASHED;

@Component
@Slf4j
public class WorkOrderUtil {

    @Resource
    private DmpFeignClient dmpFeignClient;

    @Resource
    private LambdaQueryWrapperUtil lambdaQueryWrapperUtil;

    /**
     * 返回需要发送给工单的请求参数
     */
    public JSONObject workOrderParam(AlarmOrderConfig alarmOrderConfig, FmWorkOrderReqVO fmWorkOrderReqVO) throws Exception {
        String groupCode = fmWorkOrderReqVO.getGroupCode();
        String projectId = fmWorkOrderReqVO.getProjectId();
        String ibmsSceneCode = fmWorkOrderReqVO.getIbmsSceneCode();
        String ibmsClassCode = fmWorkOrderReqVO.getIbmsClassCode();

        JSONObject param = new JSONObject();
        param.put("user_id", fmWorkOrderReqVO.getUserId());
        param.put("project_id", fmWorkOrderReqVO.getProjectId());
        if (StrUtil.isNotBlank(fmWorkOrderReqVO.getStartTimeStr()) && StrUtil.isNotBlank(fmWorkOrderReqVO.getEndTimeStr())) {
            param.put("timeType", "create_time");
            param.put("start_time", fmWorkOrderReqVO.getStartTimeStr());
            param.put("end_time", fmWorkOrderReqVO.getEndTimeStr());
        }
        if (CollectionUtil.isNotEmpty(fmWorkOrderReqVO.getOrderIds())) {
            param.put("orderIds", fmWorkOrderReqVO.getOrderIds());
        }
        String objId = fmWorkOrderReqVO.getObjId();
        if (StrUtil.isNotBlank(objId)) {
            if ("ggzm".equals(ibmsSceneCode) || "yjzm".equals(ibmsSceneCode)) {
                List<String> objIds = queryAllEquipmentByZhaoming(groupCode, projectId, objId);
                if (CollectionUtil.isEmpty(objIds)) {
                    return null;
                }
                param.put("equip_ids", objIds);
            } else if ("xfgl".equals(ibmsSceneCode) && "fanghuofenqu".equals(ibmsClassCode)) {
                List<String> objIds = queryAllEquipmentByXfgl(groupCode, projectId, objId);
                if (CollectionUtil.isEmpty(objIds)) {
                    return null;
                }
                param.put("equip_ids", objIds);
            } else if (objId.startsWith("Eq")) {
                param.put("equip_ids", Lists.newArrayList(objId));
            } else if (objId.startsWith("Sp")) {
                param.put("space_ids", Lists.newArrayList(objId));
            } else if (objId.startsWith("Sy")) {
                param.put("system_ids", Lists.newArrayList(objId));
            }
        }
        if (StrUtil.isNotBlank(fmWorkOrderReqVO.getOrderState())) {
            param.put("order_states", Lists.newArrayList(fmWorkOrderReqVO.getOrderState()));
        }
        if (StrUtil.isNotBlank(fmWorkOrderReqVO.getOrderType())) {
            param.put("order_types", Lists.newArrayList(fmWorkOrderReqVO.getOrderType()));
        }
        param.put("page", fmWorkOrderReqVO.getPage());
        param.put("page_size", fmWorkOrderReqVO.getPageSize());

        param.put("order_field", "create_time");
        param.put("orderby", "desc");

        return param;
    }

    public String makeParam(JSONObject criteria) {
        if (StringUtils.isEmpty(criteria.getString("user_id"))) {
            criteria.put("user_id", criteria.getString("userId"));
        }
        String groupCode = criteria.getString("groupCode");
        if (StringUtils.isEmpty(criteria.getString("project_id"))) {
            criteria.put("project_id", criteria.getString("projectId"));
        }
        String projectId = criteria.getString("project_id");
        paramCheck(criteria, groupCode, projectId);
        //中控对象转FM工单对象
        //"objId": ["***"],             //对象id
        if (ObjectUtil.isNotEmpty(criteria.getJSONArray("objId"))) {
            JSONArray objIds = criteria.getJSONArray("objId");
            DmpInParam dmpInParam = new DmpInParam();
            dmpInParam.setGroupCode(groupCode);
            dmpInParam.setProjectId(projectId);
            dmpInParam.setIds(objIds.toArray(new String[0]));
            // 接口返回数据解析待定
            DmpResult<JSONArray> jsonArrayDmpResult = dmpFeignClient.listObjectDataByIdsFeign(dmpInParam);
            JSONArray equipArray = jsonArrayDmpResult.getData();
            equipArray = CollectionUtils.isEmpty(equipArray) ? new JSONArray() : equipArray;
            Map<String, List<JSONObject>> objTypeMap = equipArray.stream().map(item -> (JSONObject) item).collect(Collectors.groupingBy(item -> item.getString("objType")));
            if (ObjectUtil.isNotEmpty(objTypeMap.get("equipment"))) {
                JSONArray equipments = objTypeMap.get("equipment").stream().map(item -> item.getString("id")).collect(Collectors.toCollection(JSONArray::new));
                if (ObjectUtil.isNotEmpty(criteria.getJSONArray("equip_ids"))) {
                    equipments.addAll(criteria.getJSONArray("equip_ids"));
                }
                criteria.put("equip_ids", equipments);
            }
            if (ObjectUtil.isNotEmpty(objTypeMap.get("space"))) {
                JSONArray spaces = objTypeMap.get("space").stream().map(item -> item.getString("id")).collect(Collectors.toCollection(JSONArray::new));
                if (ObjectUtil.isNotEmpty(criteria.getJSONArray("space_ids"))) {
                    spaces.addAll(criteria.getJSONArray("space_ids"));
                }
                criteria.put("space_ids", spaces);
            }
            if (ObjectUtil.isNotEmpty(objTypeMap.get("system"))) {
                JSONArray systems = objTypeMap.get("system").stream().map(item -> item.getString("id")).collect(Collectors.toCollection(JSONArray::new));
                if (ObjectUtil.isNotEmpty(criteria.getJSONArray("system_ids"))) {
                    systems.addAll(criteria.getJSONArray("system_ids"));
                }
                criteria.put("system_ids", systems);
            }
        }
        //中控对象转FM工单对象
        //"classCode": ["***"],         //对象类（设备类，空间类，系统类），如：ACATFC
        // todo 这里的if代码块暂时注释
//        if (ObjectUtil.isNotEmpty(criteria.getJSONArray("classCode"))) {
//            JSONArray classCodes = criteria.getJSONArray("classCode");
//            //"objType":   equipment  floor  project space system  building
//            JacksonCriteria classCiteria = JacksonCriteria.newInstance();
//            classCiteria.add("code", classCodes);
//            //查询对象类名称
//            List<ClassInfo> classInfos = classInfoService.queryClass(groupCode, projectId, false, classCiteria);
//            Map<String, List<ClassInfo>> classInfoMap = classInfos.stream().collect(Collectors.groupingBy(item -> item.getObjType()));
//            if (ObjectUtil.isNotEmpty(classInfoMap.get("equipment"))) {
//                JSONArray equipClassIds = classInfoMap.get("equipment").stream().map(item -> item.getCode()).collect(Collectors.toCollection(JSONArray::new));
//                if (ObjectUtil.isNotEmpty(criteria.getJSONArray("equip_class_ids"))) {
//                    equipClassIds.addAll(criteria.getJSONArray("equip_class_ids"));
//                }
//                criteria.put("equip_class_ids", equipClassIds);
//            }
//            if (ObjectUtil.isNotEmpty(classInfoMap.get("space"))) {
//                JSONArray spaceClassIds = classInfoMap.get("space").stream().map(item -> item.getCode()).collect(Collectors.toCollection(JSONArray::new));
//                if (ObjectUtil.isNotEmpty(criteria.getJSONArray("space_class_ids"))) {
//                    spaceClassIds.addAll(criteria.getJSONArray("space_class_ids"));
//                }
//                criteria.put("space_class_ids", spaceClassIds);
//            }
//        }
        return projectId;
    }

    private void paramCheck(JSONObject criteria, String groupCode, String projectId) {
        //必传参数校验
        Assert.notBlank(criteria.getString("user_id"), "argument [{}] must not empty", "userId");
        Assert.notBlank(projectId, "argument [{}] must not empty", "projectId");
        Assert.notBlank(criteria.getString("appId"), "argument [{}] must not empty", "appId");
        Assert.notBlank(groupCode, "argument [{}] must not empty", "groupCode");
        //限制查询时间段长度，防止工单服务处理不过来
        Assert.notBlank(criteria.getString("timeType"), "argument [{}] must not empty", "timeType");
        Assert.notBlank(criteria.getString("start_time"), "argument [{}] must not empty", "start_time");
        Assert.notBlank(criteria.getString("end_time"), "argument [{}] must not empty", "end_time");
        DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        long days = DateUtil.betweenTwoTime(LocalDateTime.parse(criteria.getString("start_time"), FORMATTER), LocalDateTime.parse(criteria.getString("end_time"), FORMATTER), ChronoUnit.DAYS);
        Assert.isTrue(days < 32, "查询工单列表时间段最长支持1个月");
    }

    public List<String> queryAllEquipmentByZhaoming(String groupCode, String projectId, String spaceId) throws Exception {
        if (!spaceId.startsWith("Sp")) {
            return null;
        }

        // 获取某强电井空间下的所有设备数据
        // 1.获取照明回路
        DmpInParam dmpInParam = new DmpInParam();
        dmpInParam.setGroupCode(groupCode);
        dmpInParam.setProjectId(projectId);
        JSONObject condition = new JSONObject();
        JSONObject subCondition = new JSONObject();
        subCondition.put("relCode", "Eq2Sp");
        subCondition.put("objTo", spaceId);
        condition.put("criteria", subCondition);
        dmpInParam.setCondition(condition);
        DmpResult<JSONArray> jsonArrayDmpResult = dmpFeignClient.listObjectDataByRelationFeign(dmpInParam);
        JSONArray equipArrBySpaceId = jsonArrayDmpResult.getData();
        if (equipArrBySpaceId == null || equipArrBySpaceId.size() == 0) {
            // 没有照明回路，其余所有的设备数据都无法查询出来，直接返回
            log.warn("【{}】强电井空间下，不存在照明回路设备数据", spaceId);
            return null;
        }

        List<String> objIds = new ArrayList<>();
        for (int i = 0; i < equipArrBySpaceId.size(); i++) {
            JSONObject jsonObject = equipArrBySpaceId.getJSONObject(i);
            String objectId = jsonObject.getString("id");
            objIds.add(objectId);

            // 2.通过公共照明下照明回路设备数据，获取照明控制模块设备数据
            DmpInParam kongzhimokuaiParam = new DmpInParam();
            kongzhimokuaiParam.setGroupCode(groupCode);
            kongzhimokuaiParam.setProjectId(projectId);
            kongzhimokuaiParam.setId(objectId);
            kongzhimokuaiParam.setClassCode("SELTCU");
            JSONObject kongzhimokuaiCondition = new JSONObject();
            JSONObject kongzhimokuaiSubCondition = new JSONObject();
            kongzhimokuaiSubCondition.put("relCode", "EqCtrl");
            kongzhimokuaiSubCondition.put("graphCode", "MechCtrl");
            kongzhimokuaiCondition.put("criteria", kongzhimokuaiSubCondition);
            kongzhimokuaiParam.setCondition(kongzhimokuaiCondition);
            DmpResult<JSONArray> kongzhimokuaiDmpResult = dmpFeignClient.listRelationDataFeign(kongzhimokuaiParam);
            List<String> kongzhimokuaiIds = new ArrayList<>();

            if (kongzhimokuaiDmpResult != null && kongzhimokuaiDmpResult.getData() != null) {
                JSONArray data = kongzhimokuaiDmpResult.getData();
                for (int n = 0; n < data.size(); n++) {
                    kongzhimokuaiIds.add(data.getJSONObject(n).getString("objTo"));
                }
            }

            if (CollectionUtil.isEmpty(kongzhimokuaiIds)) {
                // 没有照明控制设备，无法通过关系查询出配电箱设备数据
                log.warn("【{}】照明回路下，不存在照明控制模块设备数据", objectId);
                continue;
            }

            // 3.根据照明控制设备数据，获取配电箱设备数据
            for (String relationByToId : kongzhimokuaiIds) {
                objIds.add(relationByToId);

                DmpInParam peidianxiangParam = new DmpInParam();
                peidianxiangParam.setGroupCode(groupCode);
                peidianxiangParam.setProjectId(projectId);
                peidianxiangParam.setId(relationByToId);
                JSONObject peidianxiangCondition = new JSONObject();
                JSONObject peidianxiangSubCondition = new JSONObject();
                peidianxiangSubCondition.put("relCode", "EqNormal");
                peidianxiangSubCondition.put("graphCode", "MechPower");
                peidianxiangCondition.put("criteria", peidianxiangSubCondition);
                peidianxiangParam.setCondition(peidianxiangCondition);
                DmpResult<JSONArray> peidianxiangDmpResult = dmpFeignClient.listRelationDataFeign(peidianxiangParam);
                List<String> peidianxiangIds = new ArrayList<>();

                if (peidianxiangDmpResult != null && peidianxiangDmpResult.getData() != null) {
                    JSONArray data = peidianxiangDmpResult.getData();
                    for (int n = 0; n < data.size(); n++) {
                        peidianxiangIds.add(data.getJSONObject(n).getString("objTo"));
                    }
                }

                if (CollectionUtil.isNotEmpty(peidianxiangIds)) {
                    objIds.addAll(peidianxiangIds);
                } else {
                    log.warn("【{}】照明控制设备，未交付与配电箱设备的关联关系", relationByToId);
                }
            }
        }

        return objIds;
    }

    public List<String> queryAllEquipmentByXfgl(String groupCode, String projectId, String spaceId) throws Exception {
        return null;
    }

    public List<FmWorkOrderExcelVO> convertJSONArray(JSONArray contentArray) {
        List<FmWorkOrderExcelVO> fmWorkOrderExcelVOList = new ArrayList<>();
        for (int i = 0; i < contentArray.size(); i++) {
            JSONObject content = contentArray.getJSONObject(i);
            String askStartTime = content.getString("ask_start_time");
            String realFinishTime = content.getString("real_finish_time");

            FmWorkOrderExcelVO fmWorkOrderExcelVO = new FmWorkOrderExcelVO();
            fmWorkOrderExcelVO.setOrderId(content.getString("order_id"));
            fmWorkOrderExcelVO.setOrderFromId(content.getString("order_from_id"));
            fmWorkOrderExcelVO.setWoNumber(content.getString("wo_number"));
            fmWorkOrderExcelVO.setWoName(content.getString("wo_name"));
            fmWorkOrderExcelVO.setOrderType(content.getString("order_type"));
            fmWorkOrderExcelVO.setOrderTypeName(content.getString("order_type_name"));
            fmWorkOrderExcelVO.setOrderState(content.getString("order_state"));
            fmWorkOrderExcelVO.setOrderStateName(content.getString("order_state_name"));
            fmWorkOrderExcelVO.setSummary(content.getString("summary"));
            fmWorkOrderExcelVO.setCreateTime(content.getString("create_time"));
            fmWorkOrderExcelVO.setAskStartTime(askStartTime);
            fmWorkOrderExcelVO.setAskEndTime(content.getString("ask_end_time"));
            fmWorkOrderExcelVO.setRealFinishTime(realFinishTime);
            fmWorkOrderExcelVO.setExecuteNames(content.getString("execute_names"));
            fmWorkOrderExcelVO.setWorkType(content.getString("work_type"));
            fmWorkOrderExcelVO.setWorkTypeName(content.getString("work_type_name"));
            if (StrUtil.isNotBlank(realFinishTime)) {
                DateTime start = cn.hutool.core.date.DateUtil.parse(askStartTime, "yyyyMMddHHmmss");
                DateTime end = cn.hutool.core.date.DateUtil.parse(realFinishTime, "yyyyMMddHHmmss");
                double timeDiff = com.redxun.core.util.alarm.DateUtil.getTimeDiffToDay(start, end);
                fmWorkOrderExcelVO.setDuration(timeDiff);
            }

            fmWorkOrderExcelVOList.add(fmWorkOrderExcelVO);
        }

        return fmWorkOrderExcelVOList;
    }

    /**
     * FM标准工单对接
     */
    public String standardWorkOrder(AlarmInfo alarmInfo, AlarmRecordCommentVO alarmRecordCommentVO, String url, String workOrderType) throws IOException {
        FmStandardWorkOrderVO fmStandardWorkOrderVO = new FmStandardWorkOrderVO();
        fmStandardWorkOrderVO.setGroupCode(alarmInfo.getGroupCode());
        fmStandardWorkOrderVO.setProjectId(alarmInfo.getProjectId());
        FmStandardWorkOrderVO.WorkOrder workOrder = new FmStandardWorkOrderVO.WorkOrder();

        // 工单主体信息
        String woName = alarmInfo.getObjName() + DASHED + alarmInfo.getItemName();
        FmStandardWorkOrderVO.WoBody body = new FmStandardWorkOrderVO.WoBody();
        body.setWoName(woName);
        body.setOrderType(workOrderType);
        //level：1：严重；2：较重；3：一般, urgency 高、中、低
        String emergency = "1".equals(alarmInfo.getLevel()) ? "高" : ("2".equals(alarmInfo.getLevel()) ? "中" : "低");
        body.setUrgency(emergency);
        body.setOrderFromId(alarmInfo.getId());

        // 要求开始时间取当前转工单的时间，不在取报警触发的时间
        DateTime startTime = cn.hutool.core.date.DateUtil.date();
        body.setAskStartTime(startTime.toString("yyyyMMddHHmmss"));
        startTime.offset(DateField.DAY_OF_YEAR, 2);
        String endTime = startTime.toString("yyyyMMdd");
        body.setAskEndTime(endTime + "235900");

        // 工作事项
        FmStandardWorkOrderVO.Matter matter = new FmStandardWorkOrderVO.Matter();
        matter.setMatterName(woName);

        DateTime triggerTime = DateTime.of(alarmInfo.getTriggerTime().toInstant(ZoneOffset.of("+8")).toEpochMilli());
        matter.setDescForepart(triggerTime.toString("yyyy-MM-dd HH:mm:ss") + "，在" + alarmInfo.getSpaceName() + woName + "，" + alarmRecordCommentVO.getCommentTime() + " " + alarmRecordCommentVO.getName() + " " + alarmRecordCommentVO.getContent());

        FmStandardWorkOrderVO.RwdObject rwdObject = new FmStandardWorkOrderVO.RwdObject();
        rwdObject.setObjId(alarmInfo.getObjId());
        rwdObject.setObjName(alarmInfo.getObjName());

        matter.setDescObjs(Lists.newArrayList(rwdObject));
        body.setMatters(Lists.newArrayList(matter));

        workOrder.setWoBody(body);
        fmStandardWorkOrderVO.setWorkOrder(workOrder);

        // todo 创建标准工单
        url = url + FmAlarmToWorkOrderConstant.STANDARD_CREATE_WORK_ORDER;
        String result = HttpUtils.httpPostRequest(url, JSONObject.toJSONString(fmStandardWorkOrderVO));
        if (StrUtil.isBlank(result)) {
            throw new RuntimeException("转工单出现错误，具体原因为： 没有返回结果信息");
        }
        JSONObject jsonObject = JSONObject.parseObject(result);
        String status = jsonObject.getString(AlarmToWorkOrderConstant.RESULT);
        if (!AlarmToWorkOrderConstant.SUCCESS.equals(status)) {
            log.error("转工单失败，失败原因为：" + jsonObject.getString(AlarmToWorkOrderConstant.RESULTMSG));
            throw new RuntimeException("转工单失败，失败原因为：" + jsonObject.getString(AlarmToWorkOrderConstant.RESULTMSG));
        }

        //成功，返回状态实体
        JSONObject resultJson = jsonObject.getJSONObject(AlarmToWorkOrderConstant.ITEM);
        if (null == resultJson || StrUtil.isBlank(resultJson.getString("order_id"))) {
            log.error("转工单失败，失败原因为：没有返回工单信息");
            throw new RuntimeException("转工单出现错误，具体原因为： 没有返回" + (AlarmToWorkOrderConstant.ITEM) + "信息");
        }

        return resultJson.getString("order_id");
    }

    public Object queryStandardWorkOrderList(BaseService<AlarmOrderRecord> alarmOrderRecordService, AlarmOrderConfig alarmOrderConfig, FmWorkOrderReqVO fmWorkOrderReqVO) throws Exception {
        if (StrUtil.isNotBlank(fmWorkOrderReqVO.getAlarmId())) {
            // 获取此报警记录下的工单ID集合
            List<AlarmOrderRecord> alarmOrderRecordList = alarmOrderRecordService.lambdaQuery()
                    .eq(AlarmOrderRecord::getProjectId, fmWorkOrderReqVO.getProjectId())
                    .eq(StrUtil.isNotBlank(fmWorkOrderReqVO.getAlarmId()), AlarmOrderRecord::getAlarmId, fmWorkOrderReqVO.getAlarmId())
                    .list();
            if (CollectionUtil.isEmpty(alarmOrderRecordList)) {
                JsonResult<List<?>> jsonResult = new JsonResult<>();
                jsonResult.setSuccess(true);
                jsonResult.setData(Lists.newArrayList());

                return jsonResult;
            }
            List<String> ids = alarmOrderRecordList.stream().map(AlarmOrderRecord::getId).distinct().collect(Collectors.toList());
            fmWorkOrderReqVO.setOrderIds(ids);
        }

        // 组装标准工单查询参数
        JSONObject workOrderParam = this.workOrderParam(alarmOrderConfig, fmWorkOrderReqVO);
        if (workOrderParam == null) {
            return new JSONObject();
        }
        String queryUrl = alarmOrderConfig.getBaseUrl() + FmAlarmToWorkOrderConstant.QUERY_WORK_ORDER_LIST;
        String responseStr = HttpUtil.createPost(queryUrl).body(workOrderParam.toJSONString(), ContentType.APPLICATION_JSON.toString()).timeout(180 * 1000).execute().body();
        if (StrUtil.isBlank(responseStr)) {
            JsonResult<String> jsonResult = new JsonResult<>();
            jsonResult.setSuccess(true);
            jsonResult.setData("工单服务，响应为空");

            return jsonResult;
        }

        JSONObject response = JSONObject.parseObject(responseStr);
        if (!AlarmToWorkOrderConstant.SUCCESS.equals(response.getString(AlarmToWorkOrderConstant.RESULT))) {
            log.warn("工单服务，数据查询异常，响应数据：{}", responseStr);
            JsonResult<String> jsonResult = new JsonResult<>();
            jsonResult.setSuccess(true);
            jsonResult.setData(response.getString(AlarmToWorkOrderConstant.RESULTMSG));

            return jsonResult;
        }

        return response;
    }

    public JSONObject getMsgJsonObject(String projectId, String alarmId, String objId, String itemId, String orderId, String orderType, String orderState, String orderStateDesc) {
        JSONObject msg = new JSONObject();
        msg.put("pushType", AlarmPushTypeEnum.TO_ORDER.getType());
        msg.put("projectId", projectId);
        msg.put("alarmId", alarmId);
        msg.put("objId", objId);
        msg.put("itemId", itemId);
        msg.put("orderId", orderId);
        msg.put("orderType", orderType);
        msg.put("orderState", orderState);
        msg.put("orderStateDesc", orderStateDesc);

        return msg;
    }

    /**
     * 工单类型模拟数据，因为请求工单接口不通，先使用模拟数据进行联调
     */
    public List<Map<String, String>> initTestData() {
        List<Map<String, String>> list = new ArrayList<>();
        Map<String, String> map = new HashMap<>();
        map.put(CommonConstant.PLAN_ID, "fm");
        map.put(CommonConstant.PLAN_NAME, "FM工单系统");
        list.add(map);
        map = new HashMap<>();
        map.put(CommonConstant.PLAN_ID, "fmc");
        map.put(CommonConstant.PLAN_NAME, "FMC工单系统");
        list.add(map);
        map = new HashMap<>();
        map.put(CommonConstant.PLAN_ID, "wanda");
        map.put(CommonConstant.PLAN_NAME, "万达工程信息化工单系统");
        list.add(map);
        map = new HashMap<>();
        map.put(CommonConstant.PLAN_ID, "paixun");
        map.put(CommonConstant.PLAN_NAME, "派巡工单系统");
        list.add(map);
        map = new HashMap<>();
        map.put(CommonConstant.PLAN_ID, "haitian");
        map.put(CommonConstant.PLAN_NAME, "海天物业工单系统");
        list.add(map);
        return list;
    }

    public void setTestParam(JSONObject param) {
        //测试环境，赋一些默认值
        param.put(AlarmToWorkOrderConstant.PARAM_SITEID, AlarmToWorkOrderConstant.PROJECT_TEST);
        param.put(AlarmToWorkOrderConstant.PARAM_LYRWBH, AlarmToWorkOrderConstant.RESOURCE_CODE_TEST);
        param.put(AlarmToWorkOrderConstant.PARAM_WTLY, AlarmToWorkOrderConstant.RESOURCE_FROM);
        param.put(AlarmToWorkOrderConstant.PARAM_HYSBBM, AlarmToWorkOrderConstant.OBJECT_CODE);
        param.put(AlarmToWorkOrderConstant.PARAM_WTXX, AlarmToWorkOrderConstant.PROBLEM_DESCRIPTION);
        param.put(AlarmToWorkOrderConstant.PARAM_CTX, AlarmToWorkOrderConstant.REPAIR_PERSON);
    }

    public void setOrderReqParam(AlarmInfoVO alarmInfoVO, String workerOrderId, JSONObject param, JSONObject objectInfo, Map<String, String> projectRelationInfo) {
        param.put(AlarmToWorkOrderConstant.PARAM_SITEID, projectRelationInfo.get(alarmInfoVO.getProjectId()));
        param.put(AlarmToWorkOrderConstant.PARAM_LYRWBH, workerOrderId);
        //报修服务来源
        param.put(AlarmToWorkOrderConstant.PARAM_WTLY, AlarmToWorkOrderConstant.RESOURCE_FROM);
        param.put(AlarmToWorkOrderConstant.PARAM_HYSBBM, objectInfo.getString(CommonConstant.LOCAL_ID));
        param.put(AlarmToWorkOrderConstant.PARAM_WTXX, alarmInfoVO.getName() + ": " + alarmInfoVO.getAlarmDescribe());
        param.put(AlarmToWorkOrderConstant.PARAM_CTX, StrUtil.isBlank(alarmInfoVO.getUserId()) ? CommonConstant.WEIBO_25 : alarmInfoVO.getUserId());
    }

    public void setOrderReqParamCommon(JSONObject param, AlarmInfoVO alarmInfoVO) {
        param.put(AlarmToWorkOrderConstant.PARAM_BXSJ, com.redxun.core.util.alarm.DateUtil.format(new Date(), DateUtil.date_format_show));
        if (StringUtils.isNotBlank(alarmInfoVO.getTriggerTime())) {
            param.put(AlarmToWorkOrderConstant.PARAM_GZSJ, com.redxun.core.util.alarm.DateUtil.format(new Date(Long.parseLong(alarmInfoVO.getTriggerTime())), DateUtil.date_format_show));
        } else {
            param.put(AlarmToWorkOrderConstant.PARAM_GZSJ, com.redxun.core.util.alarm.DateUtil.format(new Date(), DateUtil.date_format_show));
        }

        param.put(AlarmToWorkOrderConstant.PARAM_ZYJXT, StringUtils.EMPTY);
        String level = AlarmLevelEnum.SLIGHT.getWdWorkorderValue();
        if (AlarmLevelEnum.SEVERE.getCode().equals(level)) {
            level = AlarmLevelEnum.SEVERE.getWdWorkorderValue();
        }
        if (AlarmLevelEnum.HEAVIER.getCode().equals(level)) {
            level = AlarmLevelEnum.HEAVIER.getWdWorkorderValue();
        }

        param.put(AlarmToWorkOrderConstant.PARAM_FWSQYXJ, level);
    }

    /**
     * 获取工单类型和工单ID的映射关系，方便界面回显
     */
    public Map<String, String> getWorkOrderTypes(BaseService<AlarmOrderConfig> alarmOrderConfigService, String groupCode, String projectId) {
        HashMap<String, String> res = new HashMap<>();
        AlarmOrderConfig workerOrderConfig = this.lambdaQueryWrapperUtil.queryWorkOrderTypeByProject(alarmOrderConfigService, projectId);
        if (workerOrderConfig == null || !WorkOrderTypeEnum.FM.getType().equals(workerOrderConfig.getWorkerOrderType())
                || StrUtil.isBlank(workerOrderConfig.getBaseUrl())) {
            log.error("没有配置标准工单的地址:groupCode:{},projectId:{}", groupCode, projectId);
            return res;
        }
        String queryUrl = workerOrderConfig.getBaseUrl() + FmAlarmToWorkOrderConstant.QUERY_ALL_WORK_ORDER_TYPE_LIST;
        JSONObject param = new JSONObject();
        //目前，FM工单类型都是集团级别的,无需传projectId
        param.put(CommonConstant.GROUP_CODE, groupCode);
        param.put(CommonConstant.PERSON_ID, SystemConstant.SYSTEM_ID);
        param.put(CommonConstant.USER_ID, SystemConstant.SYSTEM_ID);
        String responseStr = null;
        try {
            responseStr = HttpUtil.createPost(queryUrl)
                    .body(param.toJSONString(),
                    ContentType.APPLICATION_JSON.toString())
                    .timeout(CommonConstant.API_REQUEST_TIMEOUT)
                    .execute()
                    .body();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        JSONArray workTypeArr;
        //解析结果集合
        if (StringUtils.isNotBlank(responseStr)) {
            JSONObject rep = JSONObject.parseObject(responseStr);
            workTypeArr = rep.getJSONArray(ExtraCommonConstant.CONTENT);
        } else {
            //接口不通先使用模拟数据
            workTypeArr = JSONArray.parseArray(JSONObject.toJSONString(this.initTestData()));
        }
        if (workTypeArr != null && workTypeArr.size() > 0) {
            for (int i = 0; i < workTypeArr.size(); i++) {
                JSONObject obj = workTypeArr.getJSONObject(i);
                res.put(obj.getString(CommonConstant.PLAN_ID), obj.getString(CommonConstant.PLAN_NAME));
            }
        }

        return res;
    }
}