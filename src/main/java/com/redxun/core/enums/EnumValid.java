package com.redxun.core.enums;

/**
 * <p>
 * 是否有效枚举
 * </p>
 *
 * @author chenxin
 * @since 2023/7/21
 */
public enum EnumValid {
    TRUE(1, true),
    FALSE(0, false);

    private final int type;
    private final boolean desc;

    private EnumValid(int type, boolean desc) {
        this.type = type;
        this.desc = desc;
    }

    public int getType() {
        return this.type;
    }

    public boolean getDesc() {
        return this.desc;
    }
}