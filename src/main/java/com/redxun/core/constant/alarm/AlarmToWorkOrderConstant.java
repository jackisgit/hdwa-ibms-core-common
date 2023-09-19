package com.redxun.core.constant.alarm;

/**
 * 报警转工单用到的基础常量
 */
public class AlarmToWorkOrderConstant {

    /*
     * 返回信息
     */
    public static final String MESSAGE = "message";

    /*
     * 返回固定字段
     */
    public static final String RESULT = "Result";

    /*
     * 返回固定字段
     */
    public static final String ITEM = "Item";

    /*
     * 返回固定字段
     */
    public static final String RESULTMSG = "ResultMsg";

    /*
     * 返回固定字段:成功标识
     */
    public static final String SUCCESS = "success";

    /*
     * 返回固定字段:成功标识
     */
    public static final String DATA = "data";

    /*
     * 同步状态，0：继续同步，
     */
    public static final String CONTINUE_SYN = "0";

    /*
     * 系统用户id
     */
    public static final String SYSTEM_ID = "systemId";

    /*
     * 状态类型:工单状态
     */
    public static final String ORDER_STATE_TYPE = "1";

    /*
     * 报修广场,测试使用S1002，或者S1161
     */
    public static final String PROJECT_TEST = "S1161";

    /*
     * 来源任务编号
     */
    public static final String RESOURCE_CODE_TEST = "3010";

    /*
     * 报修服务来源
     */
    public static final String RESOURCE_FROM = "3004B";

    /*
     * 问题描述
     */
    public static final String PROBLEM_DESCRIPTION = "2#离心机组";

    /*
     * 慧云设备编码
     */
    public static final String OBJECT_CODE = "P0103010400-0002";


    /*
     * 故障系统,报修专业及系统,默认慧云系统：1898
     */
    public static final String ERROR_SYSTEM = "1898";

    /*
     * 报修人
     */
    public static final String REPAIR_PERSON = "lijibin3";

    /*
     * 返回参数：RETCODE
     */
    public static final String RETCODE = "RETCODE";

    /*
     * 工单编号
     */
    public static final String LYRWBH = "LYRWBH";

    /*
     * 状态
     */
    public static final String STATUS = "STATUS";

    /*
     * 返回参数RETCODE结果： 1：工程信息化确认处理
     */
    public static final Integer RESULT_DEAL = 1;

    /*
     * 返回参数：Record
     */
    public static final String DESCRIPTION = "DESCRIPTION";

    /*
     * -1：工单状态同步失败
     */
    public static final Integer SYN_FAILURE = -1;

    // 万达转工单的key(因为万达传递的参数有大写，有小写，不规范，放弃使用pojo)
    /*
     * 报修广场,必填，测试使用S1002
     */
    public static final String PARAM_SITEID = "SITEID";
    /*
     * 来源任务编号,必填，测试使用3002
     */
    public static final String PARAM_LYRWBH = "LYRWBH";
    /*
     * 报修服务来源,霍尼总部：3002，必填
     */
    public static final String PARAM_WTLY = "WTLY";
    /*
     * 慧云设备编码,即报警对象ID，必填
     */
    public static final String PARAM_HYSBBM = "HYSBBM";
    /*
     * 问题描述,报警记录当中的，报警名称+报警记录 ，必填
     */
    public static final String PARAM_WTXX = "WTXX";
    /*
     * 报修时间，格式：yyyy-MM-dd HH:mm:ss，必填   时间格式： yyyy-MM-dd HH:mm:ss
     */
    public static final String PARAM_BXSJ = "BXSJ";
    /*
     * 故障时间 ,格式：yyyy-MM-dd HH:mm:ss，报警记录TriggerTime字段,必填
     */
    public static final String PARAM_GZSJ = "GZSJ";
    /*
     * 故障系统,报修专业及系统,默认慧云系统：1898，必填
     */
    public static final String PARAM_ZYJXT = "ZYJXT";

    /*
     * 故障等级，1001/1002/1003（低/中/高），报警记录的Level字段，3对1001，2对1002，1对1001
     */
    public static final String PARAM_FWSQYXJ = "FWSQYXJ";

    /*
     * 报修人，人员username字段，必填
     */
    public static final String PARAM_CTX = "CTX";
}