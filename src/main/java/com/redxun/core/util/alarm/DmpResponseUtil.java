package com.redxun.core.util.alarm;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.redxun.core.entity.DmpInParam;
import com.redxun.core.entity.DmpResult;
import com.redxun.core.entity.alarm.request.AlarmISegregateReqVO;
import com.redxun.core.feign.DmpFeignClient;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

public class DmpResponseUtil {

    /**
     * 慧云本地编码
     */
    public static final String WD_HUIYUNBENDIBIANMA = "wD_huiyunbendibianma";

    /**
     * 设备名称(工程设备名称)，慧云本地名称
     */
    public static final String WD_HUIYUNBENDIMINGCHENG = "wD_huiyunbendimingcheng";

    /**
     * 本地编码
     */
    public static final String LOCAL_ID = "localId";

    /**
     * 本地名称
     */
    public static final String LOCAL_NAME = "localName";


    public static String getLocalName(JSONObject jsonObject) {
        String localName = null;
        if (jsonObject == null) {
            return localName;
        }
        localName = jsonObject.getString(WD_HUIYUNBENDIMINGCHENG);
        if (StrUtil.isBlank(localName)) {
            localName = jsonObject.getString(LOCAL_NAME);
        }

        return localName;
    }

    public static String getLocalId(JSONObject jsonObject) {
        String localId = null;
        if (jsonObject == null) {
            return localId;
        }

        localId = jsonObject.getString(WD_HUIYUNBENDIBIANMA);
        if (StrUtil.isBlank(localId)) {
            localId = jsonObject.getString(LOCAL_ID);
        }

        return localId;
    }
}