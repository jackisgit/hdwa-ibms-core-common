package com.redxun.core.entity.control.entity.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 逻辑分组对象VO
 * </p>
 *
 * @author chenxin
 * @since 2023/8/10
 */
@Data
public class LogicalObjectVO implements Serializable {

    private String objId;

    private String objName;

    private String localId;

}