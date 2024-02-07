package com.redxun.core.entity.alarm;

import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.HeadRowHeight;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.redxun.core.constant.alarm.ElasticsearchConstant;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.Transient;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import org.springframework.data.elasticsearch.annotations.Setting;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@ToString
@HeadRowHeight(30)
@ContentRowHeight(30)
@Setting(settingPath = ElasticsearchConstant.ES_SETTING_CLASSPATH)
@Document(indexName = ElasticsearchConstant.ALARM_HISTORY_INDEX, type = ElasticsearchConstant.ALARM_HISTORY_INDEX, shards = 1)
public class HistoryAlarmVO implements Serializable {

    @ApiModelProperty(value = "报警记录ID")
	@Field(type = FieldType.Keyword)
	private String id;

    @ApiModelProperty(value = "集团编码")
	@Field(type = FieldType.Keyword)
	private String groupCode;

    @ApiModelProperty(value = "项目ID")
	@Field(type = FieldType.Keyword)
	private String projectId;

    @ApiModelProperty(value = "报警配置ID")
	@Field(type = FieldType.Keyword)
	private String configId;

    @ApiModelProperty(value = "产品模块编码")
	@Field(type = FieldType.Keyword)
    private String ibmsSceneCode;

    @ApiModelProperty(value = "设备类编码")
	@Field(type = FieldType.Keyword)
    private String ibmsClassCode;

    @ApiModelProperty(value = "报警类型分组编码")
	@Field(type = FieldType.Keyword)
    private String itemGroupCode;

    @ApiModelProperty(value = "报警类型分组名称")
	@Field(type = FieldType.Keyword)
    private String itemGroupName;

    @ApiModelProperty(value = "报警名称")
	@Field(type = FieldType.Text)
    private String name;

    @ApiModelProperty(value = "类对象d")
    @Field(type = FieldType.Keyword)
    private String objId;

    @ApiModelProperty(value = "对象名称")
    @Field(type = FieldType.Text)
    private String objName;

    @ApiModelProperty(value = "对象本地编码")
    @Field(type = FieldType.Keyword)
    private String objCode;

    @ApiModelProperty(value = "对象类型")
    @Field(type = FieldType.Keyword)
    private String objType;

    @ApiModelProperty(value = "类型id")
    @Field(type = FieldType.Keyword)
    private String itemId;

    @ApiModelProperty(value = "类型编码")
    @Field(type = FieldType.Keyword)
    private String itemCode;

    @ApiModelProperty(value = "类型名称")
    @Field(type = FieldType.Text)
    private String itemName;
    
    @ApiModelProperty(value = "报警对象类code-中台的对象类code")
    @Field(type = FieldType.Keyword)
    private String classCode;

    @ApiModelProperty(value = "楼层ID")
    @Field(type = FieldType.Keyword)
    private String floorId;
    
    @ApiModelProperty(value = "楼层名称")
    @Field(type = FieldType.Keyword)
    private String floorName;

    @ApiModelProperty(value = "空间ID")
    @Field(type = FieldType.Keyword)
    private String spaceId;

    @ApiModelProperty(value = "空间名称")
    @Field(type = FieldType.Keyword)
    private String spaceName;
    
    @ApiModelProperty(value = "报警触发时间，yyyyMMddHHmmss")
    @Field(type = FieldType.Keyword)
    private String triggerTime;
    
    @ApiModelProperty(value = "恢复时间，yyyyMMddHHmmss")
    @Field(type = FieldType.Keyword)
    private String endTime;

    @ApiModelProperty(value = "报警持续时间，单位：s")
    @Field(type = FieldType.Long)
    private long duration;

    @ApiModelProperty(value = "报警来源 0-平台  1-接入")
    @Field(type = FieldType.Integer)
	private Integer alarmSource;

    @Field(type = FieldType.Keyword)
	private String alarmSourceDesc;
    
    @Field(type = FieldType.Text, index = false)
    private List<String> alarmImage;
    
    @Field(type = FieldType.Text, index = false)
    private List<String> alarmVideo;
	
    @ApiModelProperty(value = "是否自动转工单（0：否；1：是）")
    @Field(type = FieldType.Integer)
    private Integer autoToWorkOrder;
    
    @Field(type = FieldType.Keyword)
    private String autoToWorkOrderName;
    
    @ApiModelProperty(value = "工单类型")
    @Field(type = FieldType.Keyword)
    private String orderType;

    @ApiModelProperty(value = "工单来源")
    @Field(type = FieldType.Keyword)
    private String orderSource;

    @ApiModelProperty(value = "报警条件")
    @Field(type = FieldType.Object)
    private ConditionVO condition;
    
    @ApiModelProperty(value = "报警等级")
    @Field(type = FieldType.Keyword)
    private String level;

    @ApiModelProperty(value = "报警级别描述")
    @Field(type = FieldType.Keyword)
    private String levelName;
    
    @ApiModelProperty(value = "是否重点关注 0:不重点关注 1:重点关注")
    @Field(type = FieldType.Integer)
    private Integer concern;
    
    @Field(type = FieldType.Keyword)
    private String concernName;

    @ApiModelProperty(value = "报警状态")
    @Field(type = FieldType.Integer)
    private Integer state;

    @Field(type = FieldType.Keyword)
    private String stateName;
    
    @ApiModelProperty(value = "报警性质")
    @Field(type = FieldType.Integer)
    private Integer nature;

    @Field(type = FieldType.Keyword)
    private String natureName;
    
    @ApiModelProperty(value = "处理方式")
    @Field(type = FieldType.Integer)
    private Integer treatMode;

    @ApiModelProperty(value = "处理方 1：自恢复 2：慧云处理 3：工单处理")
    @Field(type = FieldType.Integer)
    private Integer treatMethod;

    @Field(type = FieldType.Keyword)
    private String treatModeName;
    
    @Field(type = FieldType.Integer)
    private Integer treatState;
    
    @Field(type = FieldType.Keyword)
    private String treatStateName;
    
    @Field(type = FieldType.Object)
    private JSONObject triggerInfo;
    
    @Field(type = FieldType.Object)
    private JSONObject endInfo;
    
    @Field(type = FieldType.Text, index = false)
    private String supplement;
    
    @Field(type = FieldType.Object)
    private JSONArray comment;
    
    @Field(type = FieldType.Text)
    private String remark;
    
    @Field(type = FieldType.Keyword)
    private String createUser;
    
    @Field(type = FieldType.Keyword)
    private String createTime;

    @Field(type = FieldType.Keyword)
    private String updateUser;

    @Field(type = FieldType.Keyword)
    private String updateTime;

    @ApiModelProperty(value = "某段时间内的累计报警数量")
    @Field(type = FieldType.Long)
    private Long alarmInfoCount;

    @ApiModelProperty(value = "额外字段，推送数据类型 EnumAlarmPushType")
    @Transient
    private Integer pushType;

    @ApiModelProperty(value = "系统名称")
    private String systemName;

    @ApiModelProperty(value = "对象名称")
    private String className;

    @Field(type = FieldType.Text)
    private String ibmsClassName;
}