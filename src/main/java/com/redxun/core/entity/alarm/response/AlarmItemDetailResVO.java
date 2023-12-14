package com.redxun.core.entity.alarm.response;

import com.redxun.core.entity.alarm.ConditionVO;
import lombok.Data;

@Data
public class AlarmItemDetailResVO {
    //主键
    private String id;
    //集团编码
    private String groupCode;
    //项目id
    private String projectId;
    //类code
    private String itemCode;
    //类型名称
    private String name;
    //报警类型
    private String objType;
    //报警对象类code-关联外键
    private String classCode;
    //触发条件-生效日期以及抑制时间均放里面
    private ConditionVO condition;
    //报警等级
    private String level;
    //是否重点关注
    private Integer concern;
    //屏蔽状态（1：不屏蔽，0：屏蔽）
    private Integer open;
    //是否自定义
    private Integer userDefined;
    //备注
    private String remark;
    //创建用户
    private String createUser;
    //更新用户
    private String updateUser;
    //删除标记 1:true,0:false
    private Integer valid;
    //对象类型范围查询二级编码
    private String ibmsClassCode;
    //对象类型范围查询一级编码
    private String ibmsSceneCode;
    //报警分类分组编码
    private String itemGroupCode;
    //报警分组分类名称
    private String itemGroupName;
    //排序
    private Integer sort;
    //产品模块名称
    private String ibmsSceneName;
    //设备类名称
    private String ibmsClassName;
    //工单类型
    private String workOrderType;
    //运行报警0 设备报警1
    private Integer classStatus;
}
