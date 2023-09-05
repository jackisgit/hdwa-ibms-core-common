package com.redxun.core.response;

import com.alibaba.fastjson.annotation.JSONField;
import com.redxun.core.enums.EnumResult;

/**
 * <p>
 * 响应内容
 * </p>
 *
 * @author chenxin
 * @since 2023/7/20
 */
public class ResponseContent<T> {
    @JSONField(name = "Content")
    private T content;

    @JSONField(name = "Count")
    private Long count;

    @JSONField(name = "Current")
    private Long current;

    @JSONField(name = "Size")
    private Long size;

    @JSONField(name = "Result")
    private EnumResult result;

    public ResponseContent(EnumResult result, T content, Long count) {
        this.result = result;
        this.content = content;
        this.count = count;
    }

    public T getContent() {
        return this.content;
    }

    public void setContent(T content) {
        this.content = content;
    }

    public Long getCount() {
        return this.count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    public Long getCurrent() {
        return this.current;
    }

    public void setCurrent(Long current) {
        this.current = current;
    }

    public Long getSize() {
        return this.size;
    }

    public void setSize(Long size) {
        this.size = size;
    }

    public EnumResult getResult() {
        return this.result;
    }

    public void setResult(EnumResult result) {
        this.result = result;
    }

    public ResponseContent() {
    }
}