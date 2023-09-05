package com.redxun.core.response;

import com.alibaba.fastjson.annotation.JSONField;
import com.redxun.core.enums.EnumResult;

/**
 * <p>
 * 接口响应消息
 * </p>
 *
 * @author chenxin
 * @since 2023/7/20
 */
public class ResponseMsg {
    @JSONField(name = "ResultCode")
    private Integer resultCode;
    @JSONField(name = "ResultMsg")
    private String resultMsg;
    @JSONField(name = "Result")
    private EnumResult result;

    public ResponseMsg(EnumResult result, Integer resultCode, String resultMsg) {
        this.result = result;
        this.resultCode = resultCode;
        this.resultMsg = resultMsg;
    }

    public Integer getResultCode() {
        return this.resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public void setResultMsg(String resultMsg) {
        this.resultMsg = resultMsg;
    }

    public EnumResult getResult() {
        return this.result;
    }

    public void setResult(EnumResult result) {
        this.result = result;
    }

    public ResponseMsg() {
    }

}