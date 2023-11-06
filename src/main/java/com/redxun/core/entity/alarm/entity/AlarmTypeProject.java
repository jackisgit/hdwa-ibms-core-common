
/**
 * <pre>
 *
 * 描述：报警类型项目维护表实体类定义
 * 表:w_alarm_type_project
 * 作者：xzw
 * 邮箱:
 * 日期:2023-07-20 11:20:47
 * 版权：万达
 * </pre>
 */
package com.redxun.core.entity.alarm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.redxun.common.base.entity.BaseExtEntity;
import com.redxun.common.tool.StringUtils;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.Date;


@Setter
@Getter
@Accessors(chain = true)
@TableName(value = "w_alarm_type_project")
public class AlarmTypeProject extends BaseExtEntity<String> {

    @JsonCreator
    public AlarmTypeProject() {
    }

    //主键
    @TableId(value = "ID_", type = IdType.ASSIGN_UUID)
    private String id;

    //集团编码
    @TableField(value = "GROUP_CODE_")
    private String groupCode;
    //项目ID
    @TableField(value = "PROJECT_ID_")
    private String projectId;
    //报警类型分组编码
    @TableField(value = "CATEGORY_GROUP_CODE_")
    private String categoryGroupCode;
    //报警类型分组名称
    @TableField(value = "CATEGORY_GROUP_NAME_")
    private String categoryGroupName;
    //创建人
    @TableField(value = "CREATE_USER_")
    private String createUser;
    //更新人
    @TableField(value = "UPDATE_USER_")
    private String updateUser;
    //顺序
    @TableField(value = "SEQUENCE_")
    private Integer sequence;
    //是否有效（0：无效 1：有效）
    @TableField(value = "VALID_")
    private Integer valid;
    //平台报警类型库的版本号
    @TableField(value = "VERSION_NUM_")
    private Integer versionNum;
    //运行报警0 设备报警1
    @TableField(value = "CLASS_STATUS_")
    private Integer classStatus;
    //公司ID
//    @TableField(value = "COMPANY_ID_")
//    private String companyId;


    @Override
    public String getPkId() {
        return id;
    }

    @Override
    public void setPkId(String pkId) {
        this.id = pkId;
    }


    /**
     * 生成子表属性的Array List
     */

    public static Builder builder() {
        return new Builder();
    }

    public static class BuilderQueryWrapper {

        private LambdaQueryWrapper<AlarmTypeProject> queryCondition = new LambdaQueryWrapper<>();

        public BuilderQueryWrapper idEq(String id) {
            if (StringUtils.isNotBlank(id)) {
                queryCondition.eq(AlarmTypeProject::getId, id);
            }
            return this;
        }

        public BuilderQueryWrapper groupCodeEq(String groupCode) {
            if (StringUtils.isNotBlank(groupCode)) {
                queryCondition.eq(AlarmTypeProject::getGroupCode, groupCode);
            }
            return this;
        }

        public BuilderQueryWrapper projectIdEq(String projectId) {
            if (StringUtils.isNotBlank(projectId)) {
                queryCondition.eq(AlarmTypeProject::getProjectId, projectId);
            }
            return this;
        }

        public BuilderQueryWrapper categoryGroupCodeEq(String categoryGroupCode) {
            if (StringUtils.isNotBlank(categoryGroupCode)) {
                queryCondition.eq(AlarmTypeProject::getCategoryGroupCode, categoryGroupCode);
            }
            return this;
        }

        public BuilderQueryWrapper categoryGroupNameEq(String categoryGroupName) {
            if (StringUtils.isNotBlank(categoryGroupName)) {
                queryCondition.eq(AlarmTypeProject::getCategoryGroupName, categoryGroupName);
            }
            return this;
        }

        public BuilderQueryWrapper createTimeEq(Date createTime) {
            if (null != createTime) {
                queryCondition.eq(AlarmTypeProject::getCreateTime, createTime);
            }
            return this;
        }

        public BuilderQueryWrapper createUserEq(String createUser) {
            if (StringUtils.isNotBlank(createUser)) {
                queryCondition.eq(AlarmTypeProject::getCreateUser, createUser);
            }
            return this;
        }

        public BuilderQueryWrapper updateTimeEq(Date updateTime) {
            if (null != updateTime) {
                queryCondition.eq(AlarmTypeProject::getUpdateTime, updateTime);
            }
            return this;
        }

        public BuilderQueryWrapper updateUserEq(String updateUser) {
            if (StringUtils.isNotBlank(updateUser)) {
                queryCondition.eq(AlarmTypeProject::getUpdateUser, updateUser);
            }
            return this;
        }

        public BuilderQueryWrapper sequenceEq(Integer sequence) {
            if (null != sequence) {
                queryCondition.eq(AlarmTypeProject::getSequence, sequence);
            }
            return this;
        }

        public BuilderQueryWrapper validEq(Integer valid) {
            if (null != valid) {
                queryCondition.eq(AlarmTypeProject::getValid, valid);
            }
            return this;
        }

        public BuilderQueryWrapper classStatusEq(Integer classStatus) {
            if (null != classStatus) {
                queryCondition.eq(AlarmTypeProject::getClassStatus, classStatus);
            }
            return this;
        }

        public BuilderQueryWrapper versionNumEq(Integer versionNum) {
            if (null != versionNum) {
                queryCondition.eq(AlarmTypeProject::getVersionNum, versionNum);
            }
            return this;
        }

        public LambdaQueryWrapper<AlarmTypeProject> builder() {
            return queryCondition;
        }

    }

    public static class BuilderUpdateWrapper {

        private LambdaUpdateWrapper<AlarmTypeProject> updateWrapper = new LambdaUpdateWrapper<>();

        public BuilderUpdateWrapper idEq(String id) {
            if (StringUtils.isNotBlank(id)) {
                updateWrapper.eq(AlarmTypeProject::getId, id);
            }
            return this;
        }

        public BuilderUpdateWrapper groupCodeEq(String groupCode) {
            if (StringUtils.isNotBlank(groupCode)) {
                updateWrapper.eq(AlarmTypeProject::getGroupCode, groupCode);
            }
            return this;
        }

        public BuilderUpdateWrapper projectIdEq(String projectId) {
            if (StringUtils.isNotBlank(projectId)) {
                updateWrapper.eq(AlarmTypeProject::getProjectId, projectId);
            }
            return this;
        }

        public BuilderUpdateWrapper categoryGroupCodeEq(String categoryGroupCode) {
            if (StringUtils.isNotBlank(categoryGroupCode)) {
                updateWrapper.eq(AlarmTypeProject::getCategoryGroupCode, categoryGroupCode);
            }
            return this;
        }

        public BuilderUpdateWrapper categoryGroupNameEq(String categoryGroupName) {
            if (StringUtils.isNotBlank(categoryGroupName)) {
                updateWrapper.eq(AlarmTypeProject::getCategoryGroupName, categoryGroupName);
            }
            return this;
        }

        public BuilderUpdateWrapper createTimeEq(Date createTime) {
            if (null != createTime) {
                updateWrapper.eq(AlarmTypeProject::getCreateTime, createTime);
            }
            return this;
        }

        public BuilderUpdateWrapper createUserEq(String createUser) {
            if (StringUtils.isNotBlank(createUser)) {
                updateWrapper.eq(AlarmTypeProject::getCreateUser, createUser);
            }
            return this;
        }

        public BuilderUpdateWrapper updateTimeEq(Date updateTime) {
            if (null != updateTime) {
                updateWrapper.eq(AlarmTypeProject::getUpdateTime, updateTime);
            }
            return this;
        }

        public BuilderUpdateWrapper updateUserEq(String updateUser) {
            if (StringUtils.isNotBlank(updateUser)) {
                updateWrapper.eq(AlarmTypeProject::getUpdateUser, updateUser);
            }
            return this;
        }

        public BuilderUpdateWrapper sequenceEq(Integer sequence) {
            if (null != sequence) {
                updateWrapper.eq(AlarmTypeProject::getSequence, sequence);
            }
            return this;
        }

        public BuilderUpdateWrapper validEq(Integer valid) {
            if (null != valid) {
                updateWrapper.eq(AlarmTypeProject::getValid, valid);
            }
            return this;
        }

        public BuilderUpdateWrapper classStatusEq(Integer classStatus) {
            if (null != classStatus) {
                updateWrapper.eq(AlarmTypeProject::getClassStatus, classStatus);
            }
            return this;
        }

        public BuilderUpdateWrapper versionNumEq(Integer versionNum) {
            if (null != versionNum) {
                updateWrapper.eq(AlarmTypeProject::getVersionNum, versionNum);
            }
            return this;
        }

        public LambdaUpdateWrapper<AlarmTypeProject> builder() {
            return updateWrapper;
        }

    }

    public static class Builder {

        private AlarmTypeProject alarmTypeProject = new AlarmTypeProject();

        public Builder id(String id) {
            alarmTypeProject.setId(id);
            return this;
        }

        public Builder groupCode(String groupCode) {
            alarmTypeProject.setGroupCode(groupCode);
            return this;
        }

        public Builder projectId(String projectId) {
            alarmTypeProject.setProjectId(projectId);
            return this;
        }

        public Builder categoryGroupCode(String categoryGroupCode) {
            alarmTypeProject.setCategoryGroupCode(categoryGroupCode);
            return this;
        }

        public Builder categoryGroupName(String categoryGroupName) {
            alarmTypeProject.setCategoryGroupName(categoryGroupName);
            return this;
        }

        public Builder createUser(String createUser) {
            alarmTypeProject.setCreateUser(createUser);
            return this;
        }

        public Builder updateUser(String updateUser) {
            alarmTypeProject.setUpdateUser(updateUser);
            return this;
        }

        public Builder sequence(Integer sequence) {
            alarmTypeProject.setSequence(sequence);
            return this;
        }

        public Builder classStatus(Integer classStatus) {
            alarmTypeProject.setClassStatus(classStatus);
            return this;
        }

        public Builder versionNumEq(Integer versionNum) {
            alarmTypeProject.setVersionNum(versionNum);
            return this;
        }

        public AlarmTypeProject build() {
            return alarmTypeProject;
        }
    }
}



