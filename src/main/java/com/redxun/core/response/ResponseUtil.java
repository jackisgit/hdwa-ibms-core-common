package com.redxun.core.response;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.redxun.core.enums.EnumResult;
import com.redxun.core.enums.EnumResultCode;

import java.util.List;

/**
 * <p>
 * 接口返回通用类
 * </p>
 *
 * @author chenxin
 * @since 2023/7/20
 */
public class ResponseUtil {
    public ResponseUtil() {
    }

    public static ResponseMsg errorMsg(Integer resultCode, String resultMsg) {
        return new ResponseMsg(EnumResult.failure, resultCode, resultMsg);
    }

    public static <T extends List> ResponseContent<T> successContent(T content) {
        return successContent(content, Long.valueOf(content.size()));
    }

    public static <T> ResponseContent successContent(IPage page) {
        return successContent(page.getRecords(), page.getTotal());
    }

    public static <T extends List> ResponseContent<T> successContent(T content, Long count) {
        return new ResponseContent(EnumResult.success, content, count);
    }

    public static <T> ResponseItem<T> successItem(T object) {
        return new ResponseItem(EnumResult.success, object);
    }

    public static <T> ResponseItem<T> failureItem(String errorMsg) {
        return new ResponseItem(EnumResult.failure, errorMsg);
    }

    public static ResponseMsg successMsg(String resultMsg) {
        return new ResponseMsg(EnumResult.success, (Integer) null, resultMsg);
    }

    public static ResponseMsg errorMsg(String resultMsg) {
        return new ResponseMsg(EnumResult.failure, (Integer) null, resultMsg);
    }

    public static ResponseMsg errorMsg(EnumResultCode resultCode) {
        return new ResponseMsg(EnumResult.failure, resultCode.getCode(), resultCode.getMsg());
    }

    public static ResponseMsg resultMsg(boolean result, String resultMsg) {
        return new ResponseMsg(result ? EnumResult.success : EnumResult.failure, (Integer) null, resultMsg);
    }

    public static ResponseMsg resultMsg(boolean result, String successMsg, String errorMsg) {
        return new ResponseMsg(result ? EnumResult.success : EnumResult.failure, (Integer) null, result ? successMsg : errorMsg);
    }

}