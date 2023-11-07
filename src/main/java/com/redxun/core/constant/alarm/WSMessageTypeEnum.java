package com.redxun.core.constant.alarm;

import com.redxun.core.entity.alarm.netty.WSMessage;
import lombok.Getter;

@Getter
public enum WSMessageTypeEnum {
    /**
     * 告警(默认)
     */
    ALARM,

    /**
     * 代办事项
     */
    TODO_LIST;

    /**
     * 构建消息
     *
     * @param data 消息数据
     * @param <T>  消息数据类型
     * @return {@link WSMessage}
     */
    public <T> WSMessage<T> createMessage(T data) {
        return new WSMessage<>(this, data);
    }
}