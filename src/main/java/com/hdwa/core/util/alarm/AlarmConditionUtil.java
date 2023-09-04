package com.hdwa.core.util.alarm;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.googlecode.aviator.AviatorEvaluator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

    /**
     * 处理条件dto json
     */
    @ApiModel(value = "处理条件dto")
    @Data
    public static class ConditionVO {
        /**
         * 信息点
         */
        @ApiModelProperty(value = "信息点")
        private List<String> infoCode;
        /**
         * 报警条件信息点
         */
        @ApiModelProperty(value = "报警条件信息点")
        private List<InfoCodeVO> infoCodes;
        /**
         * 报警配置
         */
        @ApiModelProperty(value = "报警配置")
        private Config configs;
        /**
         * 报警生效条件
         */
        @ApiModelProperty(value = "报警生效条件")
        private String trigger;
        /**
         * 报警结束条件
         */
        @ApiModelProperty(value = "报警结束条件")
        private String end;
        /**
         * 报警生效条件持续时间
         */
        @ApiModelProperty(value = "报警生效条件持续时间")
        private int triggerUphold;
        /**
         * 报警生效条件持续时间单位  s:秒  m:分  h:时
         */
        @ApiModelProperty(value = "报警生效条件持续时间单位")
        private String triggerLastTimeUnit;
        /**
         * 报警结束条件持续时间
         */
        @ApiModelProperty(value = "报警结束条件持续时间")
        private int endUphold;
        /**
         * 生效时间   type = period 表示绝对时间  ， type = open 表示开闭店时间
         */
        @ApiModelProperty(value = "生效时间")
        private JSONObject effectTime;

        /**
         * 抑制时间以分钟为单位
         */
        //@ApiModelProperty(value = "抑制时间以分钟为单位")
        //private Long restraintTime;

        //@ApiModelProperty(value = "抑制时间-处理报警的时间+抑制时间分钟")
        //private LocalDateTime realRestraintTime;

        @ApiModel(value = "内层配置对象")
        @Data
        public static class Config {
            /**
             * 结束条件
             */
            @ApiModelProperty(value = "结束条件")
            private List<TriggerVO> end;
            /**
             * 运行参数报警条件
             */
            @ApiModelProperty(value = "运行参数报警条件")
            private List<TriggerVO> leftcondition;

            /**
             * 报警规则的前置条件
             */
            @ApiModelProperty(value = "报警规则的前置条件")
            private List<TriggerVO> precondition;

            /**
             * 全量的报警条件
             */
            @ApiModelProperty(value = "报警条件")
            private List<TriggerVO> trigger;
        }
    }

    @ApiModel(value = "规则条件对象")
    @Data
    public static class TriggerVO {

        /**
         * 信息点ID
         */
        @ApiModelProperty(value = "信息点ID")
        private String id;

        /**
         * 向上的阈值
         */
        @ApiModelProperty(value = "向上的阈值")
        private String top;
        /**
         * 数据类型，type:    1:区间    2:下拉
         */
        @ApiModelProperty(value = "type:    1:区间    2:下拉")
        private Integer type;
        /**
         * 单位
         */
        @ApiModelProperty(value = "单位")
        private String unit;
        /**
         * 向下的阈值
         */
        @ApiModelProperty(value = "向下的阈值")
        private String floor;
        /**
         * 是否取反
         */
        @ApiModelProperty(value = "是否取反")
        private boolean negate;
        /**
         * 信息点
         */
        @ApiModelProperty(value = "信息点")
        private String infoCode;

        /**
         * 信息点 条件描述
         */
        @ApiModelProperty(value = "信息点")
        private String infoCodeDesc;
        /**
         * 向上的单位
         */
        @ApiModelProperty(value = "向上的单位")
        private String topOperator;
        /**
         * 信息点名称
         */
        @ApiModelProperty(value = "信息点名称")
        private String infoCodeName;
        /**
         * 向下的单位
         */
        @ApiModelProperty(value = "向下的单位")
        private String floorOperator;
        /**
         * 固定值
         */
        @ApiModelProperty(value = "固定值")
        private String value;
        /**
         * 固定值名称
         */
        @ApiModelProperty(value = "固定值名称")
        private String valueName;

        @ApiModelProperty(value = "是否是信息点 true是 false不是")
        private Boolean whetherInfoCode;

        @ApiModelProperty(value = "区间的类型")
        private String intervalType ;

//    @ApiModelProperty("是否是前提条件")
//    private Boolean whetherPreRequisites;

        @ApiModelProperty("信息点的运算-专用于是信息点的情况")
        private List<InfoCodeOperator> operatorList;

        @Data
        @ApiModel(value = "信息点的运算类")
        public static class InfoCodeOperator{

            @ApiModelProperty("运算符")
            private String operator;

            @ApiModelProperty("信息点")
            private String infoCode;
        }
    }

    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @ApiModel(value = "信息点对象")
    public static class InfoCodeVO {

        /**
         * 信息点
         */
        @ApiModelProperty(value = "信息点")
        private String infoCode;
        /**
         * 表号id
         */
        @ApiModelProperty(value = "表号id")
        private String meterId;
        /**
         * 功能id
         */
        @ApiModelProperty(value = "功能id")
        private String funcId;

    }
}