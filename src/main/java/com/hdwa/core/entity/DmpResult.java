package com.hdwa.core.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @author abao
 * @since 2023/8/31
 * dmpFeign返回值
 */
@Data
public class DmpResult<T> implements Serializable {

    private static final long serialVersionUID = 1592352920203053150L;

    /**
     * 成功
     */
    public final static String SUCCESS = "success";
    /**
     * 失败
     */
    public final static String FAILURE = "failure";

    private String result;

    private T data;

    private Integer count;

    private String message;

}
