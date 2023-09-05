package com.redxun.core.enums;


public enum EnumEnable {
                        /**
                        *启用
                        */
                        ENABLE(1, "启用"),
                        /**
                        *禁用
                        */
                        DISABLE(0, "禁用"),;

    //实际存储的值
    private Integer value;

    //显示的名字
    private String name;

    /**
     * 构造方法
     * @param name
     * @param value
     */
    EnumEnable(Integer value, String name) {
        this.name = name;
        this.value = value;
    }

    /**
     * code 转成枚举对象
     * @param value
     * @return
     */
    public static EnumEnable toEnum(Integer value) {
        for (EnumEnable category : EnumEnable.values()) {
            if (category.getValue().equals(value)) {
                return category;
            }
        }
        return null;
    }

    public static String getNameByValue(Integer value) {
        for (EnumEnable category : EnumEnable.values()) {
            if (category.getValue().equals(value)) {
                return category.getName();
            }
        }
        return "";
    }

    /**
     * 检查枚举是否安全
     * @param value
     * @return
     */
    public static Boolean chkIsSelfEnum(Integer value) {
        for (EnumEnable status : EnumEnable.values()) {
            if (status.getValue().equals(value)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public Integer getValue() {
        return value;
    }

    public String getName() {
        return name;
    }
}
