package com.redxun.core.entity;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import lombok.Data;

/**
 * @author abao
 * @since 2023/8/31
 * dmpFeign调用入参数
 */
@Data
public class DmpInParam {

    /**
     * 集团编码
     */
    private String groupCode;


    /**
     * 项目id
     */
    private String projectId;


    /**
     * id
     */
    private String id;

    /**
     * ids 数组
     */
    private String[] ids;

    /**
     * ibms
     */
    private boolean ibms;

    /**
     * 条件
     */
    private JSONObject condition = new JSONObject();

    /**
     * 接口路径
     */
    private JSONArray path;

    /**
     * 类型编码
     */
    private String classCode;

    /**
     * 图类型编码
     */
    private String graphCode;

    /**
     * 关系编码
     */
    private String relCode;


    /**
     * localName
     */
    private String localName;

}
