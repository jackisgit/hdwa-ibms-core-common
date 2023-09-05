package com.redxun.core.entity.alarm;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 处理条件dto json
 */
@ApiModel(value = "处理条件dto")
@Data
public class ConditionVO {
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