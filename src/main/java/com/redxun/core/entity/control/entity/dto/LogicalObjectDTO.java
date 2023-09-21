package com.redxun.core.entity.control.entity.dto;

import com.alibaba.fastjson.JSONObject;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * 逻辑分组dto
 * </p>
 *
 * @author chenxin
 * @since 2023/8/3
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LogicalObjectDTO {

    /**
     * 主键id
     */
    private String id;

    /**
     * 集团编码
     */
    private String groupCode;

    /**
     * 项目Id
     */
    private String projectId;

    /**
     * 分组id
     */
    private String logicalGroupingId;

    /**
     * 对象id
     */
    private String objId;

    /**
     * 对象类型（building、equipment、component、floor、shaft、space、system）
     */
    private String objType;

    /**
     * 对象名称
     */
    private String objName;

    /**
     * 创建时间:时间格式为yyyyMMddHHmmss
     */
    private Date createTime;

    /**
     * 更新时间:时间格式为yyyyMMddHHmmss
     */
    private Date updateTime;

    /**
     * 扩展字段
     */
    private JSONObject groupExtra;

    /**
     * 本地id
     */
    private String localId;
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
     * 空间id
     */
    private String spaceId;

    /**
     * 空间名称
     */
    private String spaceName;

    /**
     * 建筑id
     */
    private String buildId;

    /**
     * 建筑名称
     */
    private String buildName;

    /**
     * 有效状态(1-有效；0-无效)
     */
    private transient int valid;

    private transient Integer page = 1;

    private transient Integer size = 1000;

    private List<String> logicalGroupingIds;

    private String keyWord;

    /**
     * 所属模块名称
     */
    private String location;

    /**
     * 对象id集合
     */
    private List<String> objIds;

    @Override
    public String toString() {
        return JSONObject.toJSONString(this);
    }

}