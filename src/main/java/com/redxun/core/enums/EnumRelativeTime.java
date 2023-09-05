package com.redxun.core.enums;

/**
 * <p>
 * 日程相对时间类型枚举
 * </p>
 *
 * @author chenxin
 * @since 2023/7/20
 */
public enum EnumRelativeTime {

    SUNRAISE(0, "日出时间"),
    SUNSET(1, "日落时间"),
    SHOPTIME(2, "开店时间"),
    BUSINESSTIME(3, "商业闭店时间"),
    ENTERTAINMENTTIME(4, "娱乐闭店时间");

    private Integer type;
    private String name;

    EnumRelativeTime(Integer type, String name) {
        this.type = type;
        this.name = name;
    }

    public static String getEnumByType(Integer type) {
        for (EnumRelativeTime status : EnumRelativeTime.values()) {
            if (status.getType().equals(type)) {
                return status.getName();
            }
        }
        return null;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}