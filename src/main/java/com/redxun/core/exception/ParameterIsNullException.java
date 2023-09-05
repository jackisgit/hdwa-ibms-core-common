package com.redxun.core.exception;

/**
 * @description: 参数为空异常
 * @author LiuRS
 * @date 2023/6/20 10:03
 */
public class ParameterIsNullException extends RuntimeException {

    private ParameterIsNullException() {
    }

    public ParameterIsNullException(String errMsg) {
        super(errMsg);
    }

}
