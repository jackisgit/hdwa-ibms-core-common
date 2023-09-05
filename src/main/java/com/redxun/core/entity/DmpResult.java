package com.redxun.core.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author abao
 * @since 2023/8/31
 * dmpFeign返回值
 */
@Data
public class DmpResult<T> implements Serializable {

    private T data;

    private Integer count;

    private String msg;

    private long code;

}
