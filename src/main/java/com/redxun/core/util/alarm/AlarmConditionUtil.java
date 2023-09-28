package com.redxun.core.util.alarm;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.googlecode.aviator.AviatorEvaluator;
import com.redxun.core.entity.alarm.ConditionVO;
import com.redxun.core.entity.alarm.ExcelAlarmTriggerVO;
import com.redxun.core.entity.alarm.TriggerVO;
import com.redxun.core.entity.alarm.entity.AlarmDefine;
import com.redxun.core.entity.alarm.entity.AlarmItemProject;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.*;

/**
 * 报警trigger转换
 */
@Slf4j
public class AlarmConditionUtil {

    private static Set<String> infoCodes = new HashSet<>();

    /**
     * 将前端配置的报警条件转换为公式
     */
    public static void transferConfigs2Formula(ConditionVO conditionVO) throws Exception {
        infoCodes = new HashSet<>();
        // 校验结果
        String checkResult = "";
        // configs：报警条件配置信息
        if (conditionVO.getConfigs() == null) {
            throw new Exception("configs属于必填项");
        }
        if (StringUtils.isNotEmpty(checkResult)) {
            return;
        }
        ConditionVO.Config configs = conditionVO.getConfigs();
        //触发条件分为了两种：将前置条件和运行参数条件，为了防止边缘端更改报警逻辑，现在组装两种条件为一种进行下发
        List<TriggerVO> fullTrigger = new ArrayList<>();
        fullTrigger.addAll(conditionVO.getConfigs().getPrecondition());
        fullTrigger.addAll(conditionVO.getConfigs().getLeftcondition());
        configs.setTrigger(fullTrigger);
        // trigger：触发条件
        if (configs.getTrigger() == null) {
            throw new Exception("trigger属于必填项");
        }
        // 将触发条件转换为公式
        String triggersFormula = rules2Formula(configs.getTrigger());
        // end：恢复条件
        String endsFormula;
        if (ObjectUtil.isEmpty(configs.getEnd())) {
            endsFormula = rules2FormulaNegate(configs.getTrigger());
        } else {
            endsFormula = rules2Formula(configs.getEnd());
        }
        conditionVO.setTrigger(triggersFormula);
        conditionVO.setEnd(endsFormula);
        conditionVO.setInfoCode(new ArrayList<>(infoCodes));
        log.info("infoCodes为{}", infoCodes);
    }

    /**
     * 配置规则转换为公式
     *
     * @param triggerList 逻辑条件组装
     * @return java.lang.String
     */
    private static String rules2Formula(List<TriggerVO> triggerList) throws Exception {
        StringBuilder result = new StringBuilder();
        for (TriggerVO trigger : triggerList) {
            String formula = rule2Formula(trigger);
            if (StringUtils.isNotBlank(result.toString())) {
                result.append(" && ");
            }
            result.append(formula);
        }
        // 校验公式的正确性
        try {
            AviatorEvaluator.compile(result.toString(), true);
        } catch (Exception e) {
            log.error("公式解析错误，公式: [" + result.toString() + "]", e);
            throw new Exception("解析报警条件出现异常，请联系管理员！");
        }
        return result.toString();
    }

    /**
     * 如果没有配置恢复规则，就将触发规则取反转换为恢复公式
     *
     * @param triggerList 逻辑条件组装
     * @return java.lang.String
     */
    private static String rules2FormulaNegate(List<TriggerVO> triggerList) throws Exception {
        StringBuilder result = new StringBuilder();
        for (TriggerVO trigger : triggerList) {
            //要筛除掉前提条件
//            if(trigger.getWhetherPreRequisites()){
//                continue;
//            }
            String formula = rule2Formula(trigger);
            if (StringUtils.isNotBlank(result.toString())) {
                result.append(" && ");
            }
            result.append("!(").append(formula).append(")");
        }
        // 校验公式的正确性
        try {
            AviatorEvaluator.compile(result.toString(), true);
        } catch (Exception e) {
            log.error("公式解析错误，公式: [" + result.toString() + "]", e);
            throw new Exception("解析报警条件出现异常，请联系管理员！");
        }
        return result.toString();
    }

    /**
     * 配置规则转换为公式
     *
     * @param triggerEntity 配置规则
     * @return java.lang.String
     */
    private static String rule2Formula(TriggerVO triggerEntity) throws Exception {
        StringBuilder result = new StringBuilder();
        if (StringUtils.isBlank(triggerEntity.getInfoCode())) {
            throw new Exception("infoCode参数不存在");
        }
        if (triggerEntity.getType() == null) {
            throw new Exception("type参数不存在");
        }
        // 信息点
        String infoCode = triggerEntity.getInfoCode();
        // 上限运算符
        String topOperator = triggerEntity.getTopOperator();
        // 上限值。如果没有上限传空
        String top = triggerEntity.getTop();
        // 下限运算符
        String floorOperator = triggerEntity.getFloorOperator();
        // 下限值。如果没有下限传空
        String floor = triggerEntity.getFloor();
        // 固定值
        String value = triggerEntity.getValue();

        infoCodes.add(infoCode);
        // 如果是区间值  类型（1：区间值，2：固定值）
        if (triggerEntity.getType() == 1) {
            if (StringUtils.isNotBlank(top) && StringUtils.isNotBlank(topOperator)) {
                checkOperator(topOperator);
                result.append(infoCode).append(" ")
                        .append(topOperator).append(" ")
                        .append(top);
            }
            if (StringUtils.isNotBlank(floor) && StringUtils.isNotBlank(floorOperator)) {
                checkOperator(floorOperator);
                if (StringUtils.isNotBlank(result.toString())) {
                    result.append(" && ");
                }
                result.append(infoCode).append(" ")
                        .append(floorOperator).append(" ")
                        .append(floor);
            }
            if (triggerEntity.isNegate()) {
                result.insert(0, "!(");
                result.insert(result.length(), ")");
            }
        } else { // 如果是固定值
            if (StringUtils.isNotBlank(value)) {
                String operator = "==";
                // 是否取反
                if (triggerEntity.isNegate()) {
                    operator = operatorNegate(operator);
                }
                result.append(infoCode).append(" ")
                        .append(operator).append(" ")
                        .append(value);
            }
//            if (triggerEntity.getWhetherInfoCode()) {
//                infoCodes.add(value);
//            }
        }
        return result.toString();
    }

    /**
     * 校验操作符
     *
     * @param operator 操作符
     * @return void
     */
    private static void checkOperator(String operator) throws Exception {
        String errorInfo = "错误的运算符：[%s]！";
        if (StringUtils.isBlank(operator)) {
            throw new Exception(String.format(errorInfo, operator));
        }
        switch (operator.trim()) {
            case "==":
            case "!=":
            case ">":
            case ">=":
            case "<":
            case "<=":
                return;
            default:
                throw new Exception(String.format(errorInfo, operator));
        }
    }

    /**
     * 运算符取反
     *
     * @param operator 运算符
     * @return java.lang.String
     */
    private static String operatorNegate(String operator) {
        switch (operator) {
            case "==":
                return "!=";
            case "!=":
                return "==";
            case ">":
                return "<=";
            case ">=":
                return "<";
            case "<":
                return ">=";
            case "<=":
                return ">";
            default:
                return null;
        }
    }

    public static boolean isSame(ExcelAlarmTriggerVO excelTrigger, ExcelAlarmTriggerVO e, String no) {
        return excelTrigger.getWhetherPreRequisites().equals(no)
                && excelTrigger.getIbmsSceneName().equals(e.getIbmsSceneName())
                && excelTrigger.getIbmsSceneCode().equals(e.getIbmsSceneCode())
                && excelTrigger.getIbmsSysName().equals(e.getIbmsSysName())
                && excelTrigger.getIbmsSysCode().equals(e.getIbmsSysCode())
                && excelTrigger.getIbmsClassName().equals(e.getIbmsClassName())
                && excelTrigger.getIbmsClassCode().equals(e.getIbmsClassCode())
                && excelTrigger.getClassCode().equals(e.getClassCode())
                && excelTrigger.getCategoryGroupName().equals(e.getCategoryGroupName())
                && excelTrigger.getCategoryGroupCode().equalsIgnoreCase(e.getCategoryGroupCode())
                && excelTrigger.getWhetherPreRequisites().equals(e.getWhetherPreRequisites());
    }

    public static boolean isUpdateCondition(AlarmDefine alarmDefine, AlarmItemProject alarmItem, ConditionVO conditionVO, ConditionVO configConditionVO) {
        return !Objects.equals(alarmItem.getLevel(), alarmDefine.getLevel()) ||
                !Objects.equals(alarmItem.getConcern(), alarmDefine.getConcern()) ||
                !Objects.equals(conditionVO.getTrigger(), configConditionVO.getTrigger()) ||
                !Objects.equals(conditionVO.getEffectTime(), configConditionVO.getEffectTime()) ||
                !Objects.equals(conditionVO.getTriggerUphold(), configConditionVO.getTriggerUphold());
    }

}