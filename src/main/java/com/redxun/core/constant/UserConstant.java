package com.redxun.core.constant;


public class UserConstant {

    /**
     * 默认用户ID
     */
    public static final String SUCCESS = "success";
    /**
     * 默认用户ID
     */
    public static final String USER_ID = "ibms";
    /**
     * 账号不存在
     */
    public static final int NOT_EXISTS_USERNAME = -501;
    /**
     * 服务异常
     */
    public static final int SERVER_EXCEPTION = -500;
    /**
     * 账号密码不一致
     */
    public static final int USERNAME_NOT_PASSWORD = -502;
    /**
     * 账号不允许在此端登录
     */
    public static final int NOT_EXISTS_LOGINDEVICE = -503;
    /**
     * 此账号没有访问权限
     */
    public static final int NOT_AUTH_USERNAME = -504;
    /**
     * 此账号已被冻结
     */
    public static final int NOT_ALLOW_USERNAME = -505;
    /**
     * 此账号未关联人员
     */
    public static final int USERNAME_NOT_PERSON = -506;
    public static String EMS_SAAS_WEB_LOGIN_PARAM = "{\"loginName\":\"{}\",\"password\":\"{}\",\"loginDevice\":\"{}\", \"isAdminLogin\":false}";

}
