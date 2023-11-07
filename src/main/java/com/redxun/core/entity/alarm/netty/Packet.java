package com.redxun.core.entity.alarm.netty;


public abstract class Packet {

    /**
     * 获取协议指令
     *
     * @return 返回指令值
     */
    public abstract Byte getCommand();

}
