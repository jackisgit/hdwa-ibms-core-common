package com.redxun.core.response;

import com.alibaba.fastjson.annotation.JSONField;
import com.redxun.core.enums.EnumResult;
import io.swagger.annotations.ApiModelProperty;

/**
 * <p>
 * 接口响应内容
 * </p>
 *
 * @author chenxin
 * @since 2023/7/20
 */
public class ResponseItem<T> {
    @ApiModelProperty
    @JSONField(name = "Item")
    private T item;
    @ApiModelProperty
    @JSONField(name = "Result")
    private EnumResult result;

    public ResponseItem(EnumResult result, T item) {
        this.result = result;
        this.item = item;
    }

    public T getItem() {
        return this.item;
    }

    public void setItem(T item) {
        this.item = item;
    }

    public EnumResult getResult() {
        return this.result;
    }

    public void setResult(EnumResult result) {
        this.result = result;
    }

    public ResponseItem() {
    }
}