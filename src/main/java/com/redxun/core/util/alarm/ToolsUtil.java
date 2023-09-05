package com.redxun.core.util.alarm;

import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.apache.poi.ss.usermodel.Workbook;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.util.UUID;


/**
 * 功能描述： 常用工具方法
 */
public class ToolsUtil {

    /**
     * 把项目中的Pj去掉
     */

    public static String splitProjectId(String projectId) {
        String[] projectIdArr = projectId.split("Pj");
        String projectId1 = projectIdArr[1];
        return projectId1;
    }

    public static String getUuid() {
        String uuid = UUID.randomUUID().toString().replace("-", "");
        return uuid;
    }

    public static String getRecordId(String prefix) {
        String recordId = "";
        if (!StrUtil.isEmpty(prefix)) {
            recordId = prefix;
        }
        recordId = recordId + UUID.randomUUID().toString().replace("-", "");
        return recordId;
    }

    public static String getRecordId(String prefix, String projectId) {
        String recordId = "";
        if (!StrUtil.isEmpty(prefix)) {
            recordId = prefix;
        }
        if (!StrUtil.isEmpty(projectId)) {
            projectId = projectId.substring(2);
        }
        recordId = recordId + projectId + UUID.randomUUID().toString().replace("-", "");
        return recordId;
    }

    /**
     * 倒序排序
     */
    public static JSONArray sortDesc(JSONArray array) {
        JSONArray newArray = new JSONArray();
        for (int i = array.size() - 1; i > -1; i--) {
            newArray.add(array.get(i));
        }
        return newArray;
    }

    /**
     * 根据条件过滤数组字段
     */
    public static JSONArray filterRemind(JSONArray array, JSONArray filterCondition) {
        JSONArray newArray = new JSONArray();
        JSONObject item, newItem;
        if (array != null) {
            for (int i = 0; i < array.size(); i++) {
                item = array.getJSONObject(i);
                newItem = new JSONObject();
                for (int j = 0; j < filterCondition.size(); j++) {
                    newItem.put(filterCondition.getString(j), item.get(filterCondition.getString(j)));
                }
                newArray.add(newItem);
            }
        }
        return newArray;
    }

    /**
     * 根据条件过滤数组字段
     */
    public static JSONObject filterRemind(JSONObject jsonObject, JSONArray filterCondition) {
        JSONObject newItem = new JSONObject();
        if (jsonObject != null) {
            for (int j = 0; j < filterCondition.size(); j++) {
                newItem.put(filterCondition.getString(j), jsonObject.get(filterCondition.getString(j)));
            }
        }
        return newItem;
    }

    /**
     * 根据条件过滤数组字段
     */
    public static JSONArray filterRemind(JSONArray array, String... filterConditions) {
        JSONArray newArray = new JSONArray();
        JSONObject item, newItem;
        if (array != null) {
            for (int i = 0; i < array.size(); i++) {
                item = array.getJSONObject(i);
                newItem = new JSONObject();
                for (String filterCondition : filterConditions) {
                    newItem.put(filterCondition, item.get(filterCondition));
                }
                newArray.add(newItem);
            }
        }
        return newArray;
    }


    /**
     * 数组分页处理
     */
    public static JSONArray arrayPaging(JSONArray array, Integer current, Integer pageSize) {
        if (array.isEmpty()) {
            return array;
        }

        int totalCount = array.size(); //总条数
        int pageCount = totalCount % pageSize == 0 ? totalCount / pageSize : totalCount / pageSize + 1; //总页数

        int start = (current - 1) * pageSize; //初始下标
        int end = (current == pageCount) ? totalCount : (current * pageSize); //结束下标

        //初始下标超过总条数
        if (start >= totalCount) {
            return new JSONArray();
        }

        return JSONArray.parseArray(JSON.toJSONString(array.subList(start, end)));
    }

    public static void exportExcel(Workbook wb, String fileName, HttpServletResponse response) throws Exception {
        // 中文附件名编码
        fileName = URLEncoder.encode(fileName, "utf-8");
        fileName = fileName.replace("+", " ");
        ServletOutputStream outputStream = response.getOutputStream();
        response.reset();
        response.setStatus(200);
        response.setContentType("application/vnd.ms-excel");
        response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
        response.setHeader("Cache-Control", "no-cache");
        response.addHeader("Pargam", "no-cache");
        wb.write(outputStream);
        outputStream.flush();
        outputStream.close();
    }

    /**
     * 导出流
     */
    public static void download(HttpServletResponse response, File file, String fileName) throws Exception {
        // 中文附件名编码
        fileName = URLEncoder.encode(fileName, "utf-8");
        fileName = fileName.replace("+", " ");
        response.reset();
        response.setStatus(200);
        response.setHeader("Content-disposition", "attachment;filename=" + fileName);
        response.setHeader("Cache-Control", "no-cache");

        byte[] buff = new byte[1024];
        BufferedInputStream bis = null;
        OutputStream os = null;

        try {
            os = response.getOutputStream();
            bis = new BufferedInputStream(new FileInputStream(file));
            int i = bis.read(buff);

            while (i != -1) {
                os.write(buff, 0, buff.length);
                os.flush();
                i = bis.read(buff);
            }
        } catch (IOException e) {
            // e.printStackTrace();
        } finally {
            if (bis != null) {
                try {
                    bis.close();
                } catch (IOException e) {
                    // e.printStackTrace();
                }
            }
            if (os != null) {
                try {
                    os.close();
                } catch (IOException e) {
                    //e.printStackTrace();
                }
            }
        }
        System.out.println("export file finish");
    }

    /**
     * 日志处理的公共块
     */
//    public static OperatorLogVO getOperationLogDTO(OperatorLogVO.JWTUserVO jwtUserDto, String projectId, String groupCode){
//        OperatorLogVO operationLogDTO = new OperatorLogVO();
//        operationLogDTO.setCreateTime(new Date());
//        operationLogDTO.setIpAddress(jwtUserDto.getIp());
//        operationLogDTO.setUserName(jwtUserDto.getName());
//        operationLogDTO.setUserId(jwtUserDto.getUserId());
//        DeptJobIdVO deptJobId = new DeptJobIdVO();
//        deptJobId.setDeptName(jwtUserDto.getRoleName());
//        operationLogDTO.setDeptJobIds(Lists.newArrayList(deptJobId));
//        operationLogDTO.setProjectId(projectId);
//        operationLogDTO.setGroupCode(groupCode);
//        return operationLogDTO;
//    }

    /**
     * 日志参数处理
     */
//    public static OperationLogDTO handleParam(OperationLogDTO operationLogDTO,String functionType,
//                                              String operateType,Integer sourceType){
//        operationLogDTO.setFunctionType(functionType);
//        operationLogDTO.setOperateType(operateType);
//        operationLogDTO.setSourceType(sourceType);
//        return operationLogDTO;
//    }

    //转译报警批注
    /**
     * 转换报警批注的key为对应的描述
     */
    public static String convertComment2Str(JSONArray comments) {
        if (comments == null || comments.size() == 0) {
            return null;
        }
        JSONArray result = new JSONArray();
        for (int i = 0; i < comments.size(); i++) {
            JSONObject convert = new JSONObject();
            JSONObject comment = comments.getJSONObject(i);
            if (comment !=null){
                convert.put("批注人", comment.getString("name"));
                convert.put("批注日期", comment.getString("commentTime"));
                convert.put("批注内容", comment.getString("content"));
            }
            result.add(convert);
        }
        return result.toJSONString();
    }


    public  static  String getDateStr(long times) {
        String resultTimes = "";
        long day = times / (24 * 60 * 60 * 1000);
        long hour = (times / (60 * 60 * 1000) - day * 24);
        long min = ((times / (60 * 1000)) - day * 24 * 60 - hour * 60);
        long sec = (times / 1000 - day * 24 * 60 * 60 - hour * 60 * 60 - min * 60);
        StringBuffer sb = new StringBuffer();
        if (day > 0) {
            sb.append(day + "天");
        }
        if (hour > 0) {
            sb.append(hour + "小时");
        }
        if (min > 0) {
            sb.append(min + "分钟");
        }
        if (sec > 0) {
            sb.append(sec + "秒");
        }
        resultTimes = sb.toString();
        return resultTimes;
    }
}
