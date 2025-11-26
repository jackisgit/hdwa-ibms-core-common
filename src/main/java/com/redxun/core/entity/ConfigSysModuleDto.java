
package com.redxun.core.entity;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;


/**
 * @Description:系统模块配置
 * @return
 * @author cgd
 * @date 2023/9/5 9:12 AM
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ConfigSysModuleDto {

    //主键
    private String id;
    //产品模块名称
    private String sceneName;
    //产品模块编码
    private String sceneCode;
    //设备类型名称
    private String className;
    //设备类型全拼编码
    private String classCode;
    //设备类型缩写编码
    private String classAbbrCode;
    //对象类型
    private String objType;
    //所属系统名称
    private String sysName;
    //所属系统ID
    private String sysId;

    /**
     * 绑定的报警类型数量
     */
    private Integer alarmItemCount;

    private List<ConfigSysModuleDto> children;
}



