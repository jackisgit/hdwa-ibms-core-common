package com.redxun.core.enums;

/**
 * <p>
 * 接口返回结果枚举
 * </p>
 *
 * @author chenxin
 * @since 2023/7/20
 */
public enum EnumResult {
    failure("failure", "失败"),
    success("success", "成功");

    private final String desc;
    private final String value;

    private EnumResult(String value, String desc) {
        this.value = value;
        this.desc = desc;
    }

    public String getValue() {
        return this.value;
    }

    public String getDesc() {
        return this.desc;
    }
}