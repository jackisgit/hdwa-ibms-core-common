package com.redxun.core.entity.control.entity.dto;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 逻辑分组dto
 * </p>
 *
 * @author chenxin
 * @since 2023/7/24
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LogicalGroupingDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    private String logicalGroupingId;

    /**
     * 集团编码
     */
    private String groupCode;

    /**
     * 项目Id
     */
    private String projectId;

    /**
     * 父编组id,默认为"0"，0代表顶层
     */
    private String parentId;

    /**
     * 场景
     */
    private String ibmsSceneCode;

    /**
     * 中控对象类code
     */
    private String ibmsClassCode;

    /**
     * 编组名称
     */
    private String logicalGroupingName;

    /**
     * 描述
     */
    private String remark;

    /**
     * 一级代码
     */
    private String firstCode;

    /**
     * 二级代码
     */
    private String secondCode;

    /**
     * 展示顺序
     */
    private Integer sequence;
    /**
     * 对象数量
     */
    private Integer objNum;

    /**
     * 创建时间:时间格式为yyyyMMddHHmmss
     */
    private Date createTime;

    /**
     * 更新时间:时间格式为yyyyMMddHHmmss
     */
    private Date updateTime;

    /**
     * 有效状态(1-有效；0-无效)
     */
    private Integer valid;

    /**
     * 编组扩展字段
     */
    private JSONObject groupExtra;

    /**
     * 楼层id
     */
    private String floorId;

    /**
     * 楼层名称
     */
    private String floorName;

    /**
     * 楼层序列号
     */
    private String floorSequenceId;

    /**
     * 子编组
     */
    private List<LogicalGroupingDTO> children;

    /**
     * 编组对象
     */
    private List<JSONObject> logicalObjects;

    /**
     * 是否递归查询
     */
    private transient Boolean recursive = false;

    private Integer page = 1;
    private Integer size = 1000000;

    private String keyWord;

    /**
     * 逻辑编组id集合
     */
    private List<String> logicalGroupingIds;

    /**
     * 照明回路的objId
     */
    private List<String> deleteObjIds;

    /**
     * 照明的一级编组下的二级编组
     */
    private Integer secondLogicNum;

    /**
     * 图片路径
     */
    private String imgPath;

    /**
     * 用户id
     */
    private String userId;

    /**
     * 场景名称
     */
    private String ibmsSceneName;

    /**
     * 设备类型名称
     */
    private String ibmsClassName;

    /**
     * 电井ID）
     */
    private String spaceId;

    @Override
    public String toString() {
        return JSONObject.toJSONString(this);
    }

}