package com.redxun.core.util.alarm;

import com.redxun.core.constant.alarm.LogSourceEnum;
import com.redxun.core.constant.alarm.ModuleEnum;
import com.redxun.core.constant.alarm.SystemTypeEnum;
import com.redxun.core.entity.SystemOperationLogSaveDto;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;

@Component
public class OperatorLogUtil {

    public static SystemOperationLogSaveDto fillLogDto(String groupCode, String projectId, String userId, LogSourceEnum logSource, SystemTypeEnum systemType, ModuleEnum module, String details) {
        HttpServletRequest request = null;
        try {
            request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        } catch (Exception e) {
        }
        return new SystemOperationLogSaveDto(request, groupCode, projectId, userId, logSource.name(), systemType.name(), module.name(), details);
    }
}