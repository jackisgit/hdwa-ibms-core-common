
/**
 * <pre>
 *
 * 描述： 自动控制日程-详情表实体类定义
 * 表:w_plan_detail
 * 作者：chenxin
 * 邮箱:
 * 日期:2023-07-28 13:59:53
 * 版权：万达
 * </pre>
 */
package com.redxun.core.entity.control.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.redxun.common.base.entity.BaseExtEntity;
import com.redxun.core.entity.control.entity.dto.PointActionDTO;
import com.redxun.core.entity.control.handler.PointActionTypeHandler;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.apache.ibatis.type.JdbcType;

import java.util.List;
import java.util.UUID;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_plan_detail", autoResultMap = true)
public class PlanDetail extends BaseExtEntity<String> {

    @JsonCreator
    public PlanDetail() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.INPUT)
    private String id = UUID.randomUUID().toString().replace("-", "");

    //日程id
    @TableField(value = "PLAN_ID_")
    private String planId;

    //模式id
    @TableField(value = "MODEL_ID_")
    private String modelId;

    //设备类型
    @TableField(value = "EQUIP_TYPE_")
    private String equipType;

    //ibms场景编码
    @TableField(value = "IBMS_SCENE_CODE_")
    private String ibmsSceneCode;

    //ibms设备类型编码
    @TableField(value = "IBMS_CLASS_CODE_")
    private String ibmsClassCode;

    //日程名称
    @TableField(value = "NAME_")
    private String name;

    //相对-0；绝对-1
    @TableField(value = "TIME_TYPE_")
    private Integer timeType;

    //相对时间：0-日出时间;1-日落时间;2-开店时间;3-商业闭店时间;4-娱乐闭店时间.
    @TableField(value = "RELATIVE_TIME_")
    private Integer relativeTime;

    //相对时间：0-日出时间;1-日落时间;2-开店时间;3-商业闭店时间;4-娱乐闭店时间.\r\n            绝对时间：hh-mm(时分)
    @TableField(value = "ABSOLUTE_TIME_")
    private String absoluteTime;

    //只能填整数,如果是绝对时间则为空，相对时间为非空
    @TableField(value = "OFFSET_")
    private Integer offset;

    //动作描述
    @TableField(value = "ACTION_DESC_")
    private String actionDesc;

    //信息点动作：[{"信息点名称":"","信息点code":"","信息点值":""}]
    @TableField(value = "POINT_ACTION_", jdbcType = JdbcType.VARCHAR, typeHandler = PointActionTypeHandler.class)
    private List<PointActionDTO> pointAction;

    //排序使用
    @TableField(value = "DETAIL_ORDER_")
    private Integer detailOrder;

    //项目id
    @TableField(value = "PROJECT_ID_")
    private String projectId;

    //有效状态
    @TableField(value = "VALID_")
    private Integer valid;

    //新添加的一级编组字段
    @TableField(value = "LOGICAL_GROUPING_ID_")
    private String logicalGroupingId;

    //父ID
    @TableField(value = "PARENT_ID_")
    private String parentId;

    //状态
    @TableField(value = "DELETED_")
    private Integer deleted;

    /**
     * 具体时间：yyyyMMddHHmmss(时分秒)
     */
    @TableField(exist = false)
    private String actualDateTime;
    /**
     * 日历所在日期，因为偏移量的存在，日期可能不在日历当天：yyyyMMdd
     */
    @TableField(exist = false)
    private String actualDate;

    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id = pkId;
    }

}