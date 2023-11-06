package com.redxun.core.entity.alarm.response;

import cn.hutool.core.util.ObjectUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 数据翻页通用类
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResultResVO <T extends List> {

    //对象数据
    private T data;

    //数量
    private Integer count = 0;

    public T getData(Class<T> clazz) {
        if (data == null) {
            T t = null;
            try {
                t = clazz.newInstance();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            return t;
        }
        return data;
    }

    public <T extends List> PageResultResVO<T> addAll(PageResultResVO<T> pageResult) {
        if (this == null) {
            return pageResult;
        }
        if (this.getData() == null) {
            if (pageResult == null) {
                return (PageResultResVO<T>) this;
            }
            pageResult.count += this.count;
            return pageResult;
        }
        if (pageResult != null) {
            if (ObjectUtil.isNotEmpty(pageResult.getData())) {
                this.getData().addAll(pageResult.getData());
            }
            this.count += pageResult.getCount();
        }
        return (PageResultResVO<T>) this;
    }
}