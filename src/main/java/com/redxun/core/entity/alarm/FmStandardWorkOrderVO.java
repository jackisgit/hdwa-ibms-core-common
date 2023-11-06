package com.redxun.core.entity.alarm;

import com.alibaba.fastjson.annotation.JSONField;
import com.google.common.collect.Sets;
import com.redxun.core.constant.alarm.AlarmToWorkOrderConstant;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
import java.util.Set;

/**
 * FM标准工单对接
 */
@Getter
@Setter
@ToString
public class FmStandardWorkOrderVO {

    /** 登录账号id,固定值systemId,必填 */
    @JSONField(name = "user_id")
    private String userId = AlarmToWorkOrderConstant.SYSTEM_ID;

    /** 集团编码,必填 */
    @JSONField(name = "group_code")
    private String groupCode;
    
    /** 项目id,必填 */
    @JSONField(name = "project_id")
    private String projectId;
    
    /** 人员id,必填 */
    @JSONField(name = "person_id")
    private String personId = AlarmToWorkOrderConstant.SYSTEM_ID;
    
    /** 下级路由方式：execute-新建后执行，assign-新建后指派，robbing-新建后抢单  ps.next_persons数组为空时以工单类型中任意拥有新建权限的岗位为标准 */
    @JSONField(name = "executie_mode")
    private String executieMode = "execute";
    
    /** 下级路由人员 */
    @JSONField(name = "next_persons")
    private List<NextPerson> nextPersons;
    
    /** 工单令牌信息,非空  格式参见"预览工单草稿-会验证非空项" */
    @JSONField(name = "work_order")
    private WorkOrder workOrder;

    @Getter
    @Setter
    @ToString
    public static class NextPerson {
        /** 人员id */
        @JSONField(name = "person_id")
        private String personId;

        /** 岗位ID */
        @JSONField(name = "position_id")
        private String positionId;
    }

    @Getter
    @Setter
    @ToString
    public static class WorkOrder {

        /** 工单主体数据 */
        @JSONField(name = "wo_body")
        private WoBody woBody;
    }

    @Getter
    @Setter
    @ToString
    public static class WoBody {

        /** 工单名称 */
        @JSONField(name = "wo_name")
        private String woName;

        /** 工单类型ID，必须 */
        @JSONField(name = "order_type")
        private String orderType;

        /** 紧急程度，高、中、低 ，必须 */
        @JSONField(name = "urgency")
        private String urgency;

        /** 正整数-建议执行人数，默认1 */
        @JSONField(name = "execute_count")
        private String executeCount = "1";

        /** 要求开始时间,yyyyMMddhhmmss，必须 */
        @JSONField(name = "ask_start_time")
        private String askStartTime;

        /** 要求结束时间,yyyyMMddhhmmss，必须 */
        @JSONField(name = "ask_end_time")
        private String askEndTime;

        /** 工单来源id，报修转工单时，这里是报修单id */
        @JSONField(name = "order_from_id")
        private String orderFromId;

        /** 工单来源类型,1-正常创建，2-工单计划，3-报修事件转工单，4-报警 默认1，必须 */
        @JSONField(name = "order_from_type")
        private String orderFromType = "1";

        /** 创建人id，必须 */
        @JSONField(name = "creator_id")
        private String creatorId = "systemId";

        /** 创建人名字，必须 */
        @JSONField(name = "creator_name")
        private String creatorName = "IBMS";

        /** 所需工具名称数组，可不填 */
        @JSONField(name = "required_tools")
        private List<String> requiredTools;

        /** 所需物料，可不填 */
        @JSONField(name = "required_material")
        private List<String> requiredMaterial;

        /** 工单专业  用于筛选工单，可不填 */
        @JSONField(name = "domain_requires")
        private Set<String> domainRequires;

        /** 坑位  抢单时有效，若为空默认配置4个坑位，可不填 */
        @JSONField(name = "pit_positions")
        private List<PitPosition> pitPositions;

        /** 扩展字段，可不填 */
        @JSONField(name = "customField")
        private List<CustomField> customField;

        /** 工作事项,必须 */
        @JSONField(name = "matters")
        private List<Matter> matters;
    }

    @Getter
    @Setter
    @ToString
    public static class PitPosition {

        /** 专业ID数组 */
        @JSONField(name = "pit_position_asks")
        private Set<String> pitPositionAsks;

        /** 专业名称数组 */
        @JSONField(name = "pit_position_ask_names")
        private List<String> pitPositionAskNames;

        /** 坑位状态  0-空、1-已抢单、2-确认执行 */
        @JSONField(name = "pit_position_state")
        private String pitPositionState = "0";

        /** 坑位对应人员ID */
        @JSONField(name = "pit_position_person_id")
        private String pitPositionPersonId;

        /** 坑位对应人员名称 */
        @JSONField(name = "pit_position_person_name")
        private String pitPositionPersonName;
    }

    @Getter
    @Setter
    @ToString
    public static class CustomField {

        /** 扩展字段 */
        @JSONField(name = "fieldName")
        private String fieldName;

        /** 扩展字段 */
        @JSONField(name = "value")
        private String value;
    }

    @Getter
    @Setter
    @ToString
    public static class Matter {

        /** 事项名称,必须 */
        @JSONField(name = "matter_name")
        private String matterName;

        /** 描述内容第一段    @对象+ 描述 */
        @JSONField(name = "desc_forepart")
        private String descForepart;

        /** 描述内容第二段    关联的sop */
        @JSONField(name = "desc_aftpart")
        private String desc_aftpart;

        /** 描述中的图片 */
        @JSONField(name = "desc_photos")
        private Set<String> descPhotos;

        /** 管控要求 matter_end_scan：结束后签字，matter_end_photo:结束够拍照，matter_start_photo:开始前拍照，matter_start_arrival_confirmation:到场确认 */
        @JSONField(name = "required_control")
        private Set<String> requiredControl = Sets.newHashSet("matter_end_photo");

        /** 如果有对象时，则对象中obj_id、obj_name皆非空，这个也能转工单，但是转完后不支持按照对象ID进行查询 */
        @JSONField(name = "objects")
        private List<RwdObject> objects;

        /** 这个转完工单后，支持按照对象ID进行查询 */
        @JSONField(name = "desc_objs")
        private List<RwdObject> descObjs;

        /** 描述中涉及的sop，如果有子对象时，则子对象中sop_id、sop_name、version皆非空*/
        @JSONField(name = "desc_sops")
        private List<DescSop> descSops;
    }

    @Getter
    @Setter
    @ToString
    public static class RwdObject {

        /** 对象ID */
        @JSONField(name = "obj_id")
        private String objId;

        /** 对象名称 */
        @JSONField(name = "obj_name")
        private String objName;

        /** 对象本地编码 */
        @JSONField(name = "obj_code")
        private String objCode;

        /** 对象类型:build-建筑、floor-楼层、space-空间、system-系统实例、equip-设备实例、shaft-竖井实例; */
        @JSONField(name = "obj_type")
        private String objType;
    }

    @Getter
    @Setter
    @ToString
    public static class DescSop {

        /** sopID */
        @JSONField(name = "sop_id")
        private String sopId;

        /** sop名称 */
        @JSONField(name = "sop_name")
        private String sopName;

        /** sop版本 */
        @JSONField(name = "version")
        private String version;
    }
}