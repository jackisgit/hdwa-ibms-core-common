package com.redxun.core.enums;

/**
 * <p>
 * 接口返回状态枚举
 * </p>
 *
 * @author chenxin
 * @since 2023/7/20
 */
public enum EnumResultCode {
    RCC_API_ALREADY_DEPRECATED(-104, "接口已经废弃!"),
    RCC_PARAMETER_IS_NULL(-102, "参数为空！"),
    RCC_REQUEST_EXCEPTION(-103, "请求异常!"),
    RCC_PARAMETER_INVALID(-101, "请求参数无效！");

    private final String msg;
    private final int code;

    private EnumResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }
}