package com.redxun.core.exception;

/**
 * @description: 参数为空异常
 * @author LiuRS
 * @date 2023/6/20 10:03
 */
public class ParamsInputException extends RuntimeException {
    public String message;

    public ParamsInputException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
