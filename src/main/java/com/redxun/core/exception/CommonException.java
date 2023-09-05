package com.redxun.core.exception;

import com.redxun.core.enums.EnumResultCode;

/**
 * <p>
 * 通用异常处理类
 * </p>
 *
 * @author chenxin
 * @since 2023/7/26
 */
public class CommonException extends RuntimeException {
    private Integer errCode;
    private String errMsg;

    public CommonException() {
    }

    public CommonException(String message, Throwable cause) {
        super(message, cause);
    }

    public CommonException(String message) {
        super(message);
    }

    public CommonException(Throwable cause) {
        super(cause);
    }

    public CommonException(Integer errCode, String errMsg) {
        super(errCode + ":" + errMsg);
        this.errCode = errCode;
        this.errMsg = errMsg;
    }

    public CommonException(EnumResultCode resultCode) {
        this(resultCode.getCode(), resultCode.getMsg());
    }

    public Integer getErrCode() {
        return this.errCode;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

}