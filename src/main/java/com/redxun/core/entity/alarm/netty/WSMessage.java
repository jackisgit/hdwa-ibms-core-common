package com.redxun.core.entity.alarm.netty;

import com.redxun.core.constant.alarm.WSMessageTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WSMessage<T> {

    /**
     * 消息类型
     */
    @NotNull
    private WSMessageTypeEnum type;

    /**
     * 数据内容
     */
    @NotNull
    private T data;
}