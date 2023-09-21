package com.redxun.core.entity.control.entity.dto;

import com.redxun.core.entity.control.entity.vo.ModelTabVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * <p>
 * 设备计划开关状态DTO
 * </p>
 *
 * @author chenxin
 * @since 2023/9/13
 */
@Data
@ApiModel(value = "设备计划开关状态DTO")
public class EquipPlanStatusDTO implements Serializable {

    @ApiModelProperty("今日模式")
    private List<ModelTabVO> modelList;

    @ApiModelProperty("设备日程状态")
    private List<EquipPlanStatus> equipPlanStatusList;

    @Data
    public static class EquipPlanStatus {

        @ApiModelProperty("设备类型编码")
        private String ibmsClassCode;

        @ApiModelProperty("设备类型名称")
        private String ibmsClassName;

        @ApiModelProperty("开关异常数量")
        private Integer planException;

        @ApiModelProperty("计划开启数量")
        private Integer planOpen;

        @ApiModelProperty("正常开启数量")
        private Integer normalPlanOpen;

        @ApiModelProperty("计划关闭数量")
        private Integer planClose;

        @ApiModelProperty("正常关闭数量")
        private Integer normalPlanClose;

    }

    @Data
    public static class Temp {

        // 开关异常数量
        private AtomicInteger planExceptionCount = new AtomicInteger(0);

        // 计划开启数量
        private AtomicInteger planOpenCount = new AtomicInteger(0);

        // 正常开启数量
        private AtomicInteger normalPlanOpenCount = new AtomicInteger(0);

        // 计划关闭数量
        private AtomicInteger planCloseCount = new AtomicInteger(0);

        // 正常关闭数量
        private AtomicInteger normalPlanCloseCount = new AtomicInteger(0);

        public Temp() {
        }

        public void handler(String value, Integer commandResult) {
            if (Objects.equals(value, "1")) {
                this.getPlanOpenCount().getAndIncrement();
                if (Objects.isNull(commandResult) || Objects.equals(commandResult, 2)) {
                    this.getNormalPlanOpenCount().getAndIncrement();
                }
            } else {
                this.getPlanCloseCount().getAndIncrement();
                if (Objects.isNull(commandResult) || Objects.equals(commandResult, 2)) {
                    this.getNormalPlanCloseCount().getAndIncrement();
                }
            }
            if (Objects.nonNull(commandResult) && !Objects.equals(commandResult, 2)) {
                this.getPlanExceptionCount().getAndIncrement();
            }
        }

        public void handler(String value) {
            if (Objects.equals(value, "1")) {
                this.getPlanOpenCount().getAndIncrement();
            } else {
                this.getPlanCloseCount().getAndIncrement();
            }
        }

    }

}