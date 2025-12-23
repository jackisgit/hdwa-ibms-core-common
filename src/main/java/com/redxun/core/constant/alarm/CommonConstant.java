package com.redxun.core.constant.alarm;

public interface CommonConstant {
	
	/** 隔离 */
	String ISOLATION = "0";
	
	/** 正常 */
    String OPEN = "1";

    /**
     * 中控字段-报警级别
     */
    String ALARM_LEVEL = "alarmLevel";

    String LEVEL = "level";

    /**
     * 报警最多可存的版本数量
     */
    Integer UPPER_LIMIT_VERSION_QUANTITY_ALARM = 6;

    String SERVER_ROOT_PATH = System.getProperty("user.dir");

    String TEMP_EXCEL_DIR_STR = "tempErrorExcel";

    //标识-系统
    String SYSTEM_ID = "systemId";

    //标识-系统名称
    String SYSTEM_NAME = "系统";

    String PERIOD = "period";

    String START_TIME = "startTime";

    String END_TIME = "endTime";

    String EXCEL_SHEET_NAME_XLSX = "xlsx";

    String EXCEL_SHEET_NAME_XLS = "xls";

    String EXCEL_SHEET_NAME_SUFFIX = ".xls";

    String EXCEL_SHEET_NAME_SUFFIX2 = ".xlsx";

    String RESPONSE_CONTENT_TYPE = "application/vnd.ms-excel";

    String RESPONSE_CONTENT_TYPE2 = "application/octet-stream";

    String RESPONSE_CONTENT_LENGTH = "Content-Length";

    String RESPONSE_HEADER = "Content-Disposition";

    String RESPONSE_HEADER_ATTACHMENT = "attachment; filename=";

    String UTF_8 = "UTF-8";

    String BELONG_SYSTEM = "所属系统";

    String LOCAL_NAME = "localName";

    String SN = "SN";

    String sn = "sn";

    String SORT_2 = "sort2";

    int OP_CODE_TYPE_10 = 10;

    int OP_CODE_TYPE_13 = 13;

    int OP_CODE_TYPE_7 = 7;

    int OP_CODE_TYPE_4 = 4;

    int OP_CODE_TYPE_5 = 5;

    int OP_CODE_TYPE_6 = 6;

    int OP_CODE_TYPE_200 = 200;

    int OP_CODE_TYPE_11 = 11;

    int OP_CODE_TYPE_12 = 12;

    int OP_CODE_TYPE_8 = 8;

    String BELONG_SPACE = "所在空间";

    String FLOOR = "floor";

    String FLOOR_ID = "floorId";

    String FLOOR_NAME = "floorName";

    String ID = "id";

    String TYPE = "type";

    String OPEN_STR = "open";

    String REMARK_STR = "remark";

    String SUCCESS_DESC = "*成功、";

    String FAIL_DESC = "*失败、";

    String PLAN_ID = "plan_id";

    String PLAN_NAME = "plan_name";

    String ORDER_INFO_STR = "工单信息";

    String ORDER_INFO_STR2 = "工单信息\t";

    String HISTORY_ALARM_STR = "历史报警记录";

    String HISTORY_ALARM_STR2 = "历史报警\t";

    String SPLIT_STR = ",";

    String WEBSOKKET_CLOSE_SESSION = "closeSession";

    String WD_STR = "WD";

    String NAME_STR = "name";

    String PLATFORM_STR = "平台";

    String ACCESS_STR = "接入";

    String YES_STR = "是";

    String NO_STR = "否";

    String EMPTY_VALUE_DESC = "空值";

    int FORWARD_MONTH_DAY_NUM = -30;

    int FORWARD_WEEK_DAY_NUM = -7;

    String INITIAL_TIME = "000000";

    String SPLIT_STR2 = "-";

    String SPLIT_STR3 = ":";

    String H_STR = "h";

    String M_STR = "m";

    int SIXTY = 60;

    String SERIOUS_STR = "严重";

    String MORE_SERIOUS_STR = "较重";

    String LESS_SERIOUS_STR = "一般";

    String IBMS_SCENE_CODE = "ibmsSceneCode";

    String IBMS_SCENE_CODE_DESC = "模块编码";

    String IBMS_CLASS_CODE = "ibmsClassCode";

    String IBMS_CLASS_CODE_DESC = "IBMS编码";

    String CRITERIA = "criteria";

    String CLASS_CODE = "classCode";

    String ALIAS_NAME = "aliasName";

    String CLASS_CODE_DESC = "类型编码";

    String CLASS_STATUS = "classStatus";

    String CLASS_STATUS_DESC = "报警类型区分（0：运行报警；1：设备报警）";

    String PLATFORM_ALARM_DESC = "平台报警类型库";

    String PLATFORM_ALARM_DEFINE_DESC = "平台报警规则库";

    String IBMS_SCENE_NAME = "ibmsSceneName";

    String HEAD_CELL_INDEX_DESC = "序号";

    String IBMS_SCENE_NAME_DESC = "产品模块";

    String HEAD_ERROR_MSG_SPLIT_STR = "、第";

    String IBMS_SYS_NAME = "ibmsSysName";

    String IBMS_SYS_NAME_DESC = "系统名称";

    String IBMS_SYS_CODE = "ibmsSysCode";

    String IBMS_SYS_CODE_DESC = "系统编码";

    String IBMS_CLASS_NAME = "ibmsClassName";

    String IBMS_CLASS_NAME_DESC = "设备类型名称";

    String CATEGORY_GROUP_NAME = "categoryGroupName";

    String CATEGORY_GROUP_NAME_DESC = "报警类型分组";

    String CATEGORY_GROUP_CODE = "categoryGroupCode";

    String CATEGORY_GROUP_CODE_DESC = "报警类型分组编码";

    String WHETHER_PRE_REQUISITES = "whetherPreRequisites";

    String WHETHER_PRE_REQUISITES_DESC = "是前提条件";

    String ALARM_TYPE_CODE_DESC = "报警类型编码";

    String ALARM_TYPE_NAME_DESC = "报警类型名称";

    String INFO_CODE_NAME = "infoCodeName";

    String INFO_CODE_NAME_DESC = "信息点名称";

    String INFO_CODE = "infoCode";

    String INFO_CODE_DESC = "信息点编码";

    String GROUP_CODE = "groupCode";

    String PERSON_ID = "person_id";

    String USER_ID = "user_id";

    int API_REQUEST_TIMEOUT = 5 * 1000;

    int ONE_THOUSAND = 1000;

    String BEGIN_DATE = "beginDate";

    String END_DATE = "endDate";

    String PAGE_NUM = "pageNum";

    String PAGE_SIZE = "pageSize";

    String ORDER_STATE = "orderState";

    String OBJ_ID = "objId";

    String PROJECT_ID = "projectId";

    String ALARM_UNIQUE_NO_STR = "alarm_uniqueNo_";

    String WD_CODE = "wdCode";

    String USERID = "userId";

    String CONTENT = "content";

    String ALARM_DESC = " 产生报警";

    String ALARM_TO_ORDER_TITLE = "报警转工单";

    String NULL_STR = "NULL";

    String SELF_RECOVERY = "selfRecovery";

    String ALARM_COUNT = "alarmCount";

    String COUNT = "count";

    String DETAIL = "detail";

    String SEGREGATE_CONTENT_STR = "此条报警条件已被隔离，隔离原因：";

    String SEGREGATE_TIME_CONTENT_STR = "，隔离时间：";

    String SEGREGATE_CONTENT_STR2 = "至";

    String NO_FILE_DOWNLOAD = "没有文件可下载";

    String VERSION_ID_INVALID = "版本ID无效，没有对应的版本信息";

    String FILE_STR = "file";

    String MODIFY_CONTENT = "modifyContent";

    String USER_NAME = "userName";

    String VERSION_ID = "versionId";

    String ENABLE_USER = "enableUser";

    String FILE_TYPE = "fileType";

    String ALARM_ID = "alarmId";

    String ORDER_STATE_DESC = "orderStateDesc";

    String ORDER_ID = "orderId";

    String ORDER_TYPE = "orderType";

    String ORDER_STATUS = "orderStatus";

    String ALARM_ORDER_RECORD_SHEET_NAME = "报警工单记录";

    String ALARM_ORDER_RECORD_SHEET_NAME1 = "报警工单记录\t";

    String ERROR_STR = " 错误信息：";

    String LEAD_STR = "LEAD";

    String PARAMS_STR = "params";

    String BUSINESS_ID = "businessID";

    String NEW_STATE = "newstate";

    String HANDLED_ELSE = "HANDLED-ELSE";

    String REALFAULT_STR = "REALFAULT:";

    String HANDLED_HY = "HANDLED-HY";

    String AUTO_RECOVER = "AUTORECOVER";

    String EMPTY_ARR_STR = "[]";

    String LOCAL_ID = "localId";

    String WEIBO_25 = "weibo25";

    int FOUR_NUMBER_MAX = 9999;

    String STATE = "state";

    String AUTO_TO_WORK_ORDER = "autoToWorkOrder";

    String DURATION = "duration";

    String TRIGGER_TIME = "triggerTime";

    String CONCERN = "concern";

    String ES_SCRIPT = "[2, 1, 3].indexOf((int)doc['state'].value)";

    String FAIL = "fail";

    String SYSTEM_STR = "system";

    String CONFIG_AUTO_TO_ORDER_DESC = "配置自动转工单";

    String CANCEL_CONFIG_AUTO_TO_ORDER_DESC = "取消配置自动转工单";

    String OBJ_TYPE = "objType";

    String CREATE_USER = "createUser";

    String CREATE_TIME = "createTime";

    String ITEM_CODE = "itemCode";

    String SORT = "sort";

    String ITEM_GROUP_CODE = "itemGroupCode";

    String ITEM_GROUP_NAME = "itemGroupName";

    String EIGHT_ZONE_OFF_SET = "+8";

    String SUCCESS_DESC2 = "*成功";

    String FAIL_DESC2 = "*失败";
}