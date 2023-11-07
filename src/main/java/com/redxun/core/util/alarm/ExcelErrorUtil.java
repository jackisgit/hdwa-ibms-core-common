package com.redxun.core.util.alarm;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Excel错误数据处理工具类
 **/
@Component
@Slf4j
public class ExcelErrorUtil {

    /**
     * 根据文件名的前缀获取最新创建的文件
     *
     * @param filePath 文件路径
     * @param prefix   文件名前缀
     * @return File
     */
    public static File getLatestFileByPrefix(String filePath, String prefix) {
        if (StringUtils.isBlank(filePath) || StringUtils.isBlank(prefix)) {
            log.warn("根据文件名的前缀获取最新创建的文件,参数filePath和prefix都不能为空");
            return null;
        }
        File file = new File(filePath);
        File[] files = file.listFiles(); // 获取指定路径下的所有文件
        File latestFile = null; // 最新的文件
        for (int i = 0; i < files.length; i++) {
            if (files[i].getName().startsWith(prefix)) { // 只取文件名前缀匹配的数据
                if (latestFile == null || files[i].lastModified() > latestFile.lastModified()) { // 通过最新修改时间判断
                    latestFile = files[i];
                }
            }
        }
        if (latestFile != null) {
            log.debug("路径{}下文件名前缀为{}的最新文件是：{}", filePath, prefix, latestFile.getName());
        }
        return latestFile;
    }

    /**
     * 判断路径是否存在，不存在就创建
     *
     * @param path 路径
     */
    public static void pathExistOrCreate(String path) {
        if (StringUtils.isNotBlank(path)) {
            File file = new File(path);
            if (!file.exists()) {
                file.mkdir();
            }
        }
    }

    /**
     * 根据文件名的前缀删除文件
     *
     * @param filePath 文件路径
     * @param prefix   文件名前缀
     * @return void
     */
    public static void deleteFileByPrefix(String filePath, String prefix) {
        if (StringUtils.isBlank(filePath) || StringUtils.isBlank(prefix)) {
            log.warn("根据文件名的前缀删除文件,参数filePath和prefix都不能为空");
            return;
        }
        File file = new File(filePath);
        if (file == null) {
            return;
        }
        File[] files = file.listFiles(); // 获取指定路径下的所有文件
        if (files == null || files.length == 0) {
            return;
        }
        for (int i = 0; i < files.length; i++) {
            if (files[i].getName().startsWith(prefix)) { // 文件名前缀匹配
                log.debug("将要被删除的文件名：{}", files[i].getName());
                deleteFile(filePath + files[i].getName()); // 删除文件
            }
        }
    }

    /**
     * 根据文件的全路径和完整文件名删除文件
     *
     * @param fullPath 文件的全路径和完整文件名（包含扩展名）
     * @return boolean
     */
    public static boolean deleteFile(String fullPath) {
        if (StringUtils.isBlank(fullPath)) {
            log.warn("根据文件的全路径和完整文件名删除文件,参数fullPath不能为空");
            return false;
        }
        File file = new File(fullPath);
        if (file.isFile()) {
            file.delete();
            log.debug("根据文件的全路径和完整文件名删除文件，删除成功，fullPath：{}", fullPath);
            return true;
        } else {
            log.warn("根据文件的全路径和完整文件名删除文件，删除失败，fullPath：{}不是有效的文件", fullPath);
            return false;
        }
    }

    /**
     * 列索引转字母
     *
     * @param columnIndex 列索引
     * @return String
     */
    public static String excelColIndexToStr(int columnIndex) {
        if (columnIndex <= 0) {
            return null;
        }
        String columnStr = StringUtils.EMPTY;
        columnIndex--;
        do {
            if (columnStr.length() > 0) {
                columnIndex--;
            }
            columnStr = ((char) (columnIndex % 26 + (int) 'A')) + columnStr;
            columnIndex = (int) ((columnIndex - columnIndex % 26) / 26);
        } while (columnIndex > 0);
        return columnStr;
    }

    /**
     * 数据重复处理
     *
     * @param errorPosition    错误坐标 key:行索引 value:列索引
     * @param rowIndex         当前行索引
     * @param cellIndex        当前单元格索引
     * @param errorHeaderSize  表头错误坐标起始行索引
     * @param totalHeaderSize  表头总行数
     * @param i                被比对的数据行索引
     * @param repeatedPosition 重复的运行参数坐标 用于处理2行以上重复时一条错误信息提示 key：类型名称或编码 value：【key：列索引，value：行索引】
     * @param repeatedStr      重复的值
     */
    public static void repeatableError(LinkedList<LinkedHashMap<Integer, Integer>> errorPosition, int rowIndex, int cellIndex,
                                       int errorHeaderSize, int totalHeaderSize, int i, LinkedHashMap<String, LinkedHashMap<Integer, LinkedHashSet<Integer>>> repeatedPosition, String repeatedStr) {
        errorPosition.add(ExcelErrorUtil.getEleOfError((rowIndex + errorHeaderSize), cellIndex)); // 添加重复错误坐标
        errorPosition.add(ExcelErrorUtil.getEleOfError((i + totalHeaderSize), cellIndex)); // 添加重复错误坐标

        int currentRealRowIndex = rowIndex + totalHeaderSize; // 真实的当前行索引
        int relativeRowIndex = i + totalHeaderSize + 1; // 被比对的数据行真实索引
        int currentRealCellIndex = cellIndex + 1; // 真实的当前列索引

        if (repeatedPosition.size() > 0) {
            Iterator<Map.Entry<String, LinkedHashMap<Integer, LinkedHashSet<Integer>>>> iterator = repeatedPosition.entrySet().iterator();
            out:
            while (iterator.hasNext()) {
                Map.Entry<String, LinkedHashMap<Integer, LinkedHashSet<Integer>>> next = iterator.next();
                LinkedHashMap<Integer, LinkedHashSet<Integer>> repeatedIndex = next.getValue(); // 值重复的索引 key：列索引 value：行索引
                Iterator<Map.Entry<Integer, LinkedHashSet<Integer>>> sub_iterator = repeatedIndex.entrySet().iterator();
                inner:
                while (sub_iterator.hasNext()) {
                    Map.Entry<Integer, LinkedHashSet<Integer>> sub_next = sub_iterator.next(); // 值重复的索引 key：列索引 value：行索引
                    LinkedHashSet<Integer> sub_value = sub_next.getValue(); // 重复的行索引
                    if (next.getKey().equals(repeatedStr) && currentRealCellIndex == sub_next.getKey()) {
                        // 如果与当前重复值一样并且列索引一样 那么把当前比对的行索引添加到value中
                        sub_value.add(currentRealRowIndex);
                        sub_value.add(relativeRowIndex);
                        break out;
                    } else if (!iterator.hasNext() && !sub_iterator.hasNext()) { // 否则 添加当前重复元素
                        LinkedHashMap<Integer, LinkedHashSet<Integer>> sub = new LinkedHashMap<>();
                        LinkedHashSet<Integer> objects = new LinkedHashSet<>();
                        objects.add(currentRealRowIndex);
                        objects.add(relativeRowIndex);
                        sub.put(currentRealCellIndex, objects); // key：列索引 value：行索引
                        repeatedPosition.put(repeatedStr, sub);
                    }
                }
            }
        } else { // 否则 添加当前重复元素
            LinkedHashMap<Integer, LinkedHashSet<Integer>> sub = new LinkedHashMap<>();
            LinkedHashSet<Integer> objects = new LinkedHashSet<>();
            objects.add(currentRealRowIndex);
            objects.add(relativeRowIndex);
            sub.put(currentRealCellIndex, objects); // key：列索引 value：行索引
            repeatedPosition.put(repeatedStr, sub);
        }
    }

    /**
     * 同一报警对象和报警类型重复推荐运行参数错误处理
     *
     * @param errorPosition    错误坐标 key:行索引 value:列索引
     * @param rowIndex         当前行索引
     * @param errorHeaderSize  表头错误坐标起始行索引
     * @param totalHeaderSize  表头总行数
     * @param i                被比对的数据行索引
     * @param repeatedPosition 重复的运行参数坐标 用于处理2行以上重复时一条错误信息提示
     */
    public static void repeatableRunParamError(LinkedList<LinkedHashMap<Integer, Integer>> errorPosition, int rowIndex, int errorHeaderSize, int totalHeaderSize, int i, LinkedHashMap<Integer, LinkedHashSet<Integer>> repeatedPosition) {
        for (int j = 1; j < 11; j++) { // B~K列（共10列）相同视为重复 所以都标红
            errorPosition.add(ExcelErrorUtil.getEleOfError((rowIndex + errorHeaderSize), j)); // 添加重复错误坐标
            errorPosition.add(ExcelErrorUtil.getEleOfError((i + totalHeaderSize), j)); // 添加重复错误坐标
        }
        int currentRealRowIndex = rowIndex + totalHeaderSize; // 真实的当前行索引
        int relativeRowIndex = i + totalHeaderSize + 1; // 被比对的数据行真实索引
        if (repeatedPosition.size() > 0) {
            Iterator<Map.Entry<Integer, LinkedHashSet<Integer>>> iterator = repeatedPosition.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<Integer, LinkedHashSet<Integer>> next = iterator.next();
                Set<Integer> value = next.getValue(); // 所有与next.getKey()重复的行索引
                if (next.getKey() == currentRealRowIndex || value.contains(currentRealRowIndex) || next.getKey() == relativeRowIndex || value.contains(relativeRowIndex)) {
                    // 如果当前重复的行索引已经存在重复的数据 那么把当前比对的行索引添加到value中
                    value.add(currentRealRowIndex);
                    break;
                } else if (!iterator.hasNext()) { // 否则 添加当前重复元素
                    LinkedHashSet<Integer> objects = new LinkedHashSet<>();
                    objects.add(relativeRowIndex);
                    repeatedPosition.put(currentRealRowIndex, objects);
                }
            }
        } else { // 否则 添加当前重复元素
            LinkedHashSet<Integer> objects = new LinkedHashSet<>();
            objects.add(relativeRowIndex);
            repeatedPosition.put(currentRealRowIndex, objects);
        }
    }

    /**
     * 正则校验失败处理
     *
     * @param errorPosition    错误坐标 key:行索引 value:列索引
     * @param contentErrorText 内容错误信息集合
     * @param rowIndex         当前行索引
     * @param cellIndex        当前单元格索引
     * @param errorHeaderSize  表头错误坐标起始行索引
     * @param totalHeaderSize  表头总行数
     * @param rule             正确的正则提示
     * @return void
     */
    public static void regError(LinkedList<LinkedHashMap<Integer, Integer>> errorPosition, LinkedList contentErrorText,
                                int rowIndex, int cellIndex, int errorHeaderSize, int totalHeaderSize, String rule) {
        errorPosition.add(ExcelErrorUtil.getEleOfError((rowIndex + errorHeaderSize), cellIndex)); // 添加错误坐标
        contentErrorText.add((contentErrorText.size() + 1) + "、第" + (rowIndex + totalHeaderSize) + "行第" + excelColIndexToStr(cellIndex + 1) + "列单元格数据格式不对，" + rule); // 添加错误信息
    }

    /**
     * 序号值校验失败处理
     *
     * @param errorPosition    错误坐标 key:行索引 value:列索引
     * @param contentErrorText 内容错误信息集合
     * @param rowIndex         当前行索引
     * @param cellIndex        当前单元格索引
     * @param errorHeaderSize  表头错误坐标起始行索引
     * @param totalHeaderSize  表头总行数
     * @param rule             正确的正则提示
     * @return void
     */
    public static void sequenceError(LinkedList<LinkedHashMap<Integer, Integer>> errorPosition, LinkedList contentErrorText,
                                int rowIndex, int cellIndex, int errorHeaderSize, int totalHeaderSize, String rule) {
        errorPosition.add(ExcelErrorUtil.getEleOfError((rowIndex + errorHeaderSize), cellIndex)); // 添加错误坐标
        contentErrorText.add((contentErrorText.size() + 1) + "、第" + (rowIndex + totalHeaderSize) + "行第" + excelColIndexToStr(cellIndex + 1) + rule); // 添加错误信息
    }

    /**
     * 空值错误处理
     *
     * @param errorPosition    错误坐标 key:行索引 value:列索引
     * @param contentErrorText 内容错误信息集合
     * @param rowIndex         当前行索引
     * @param cellIndex        当前单元格索引
     * @param errorHeaderSize  表头错误坐标起始行索引
     * @param totalHeaderSize  表头总行数
     * @return void
     */
    public static void emptyError(LinkedList<LinkedHashMap<Integer, Integer>> errorPosition, LinkedList contentErrorText, int rowIndex, int cellIndex, int errorHeaderSize, int totalHeaderSize) {
        errorPosition.add(ExcelErrorUtil.getEleOfError((rowIndex + errorHeaderSize), cellIndex)); // 添加错误坐标
        contentErrorText.add((contentErrorText.size() + 1) + "、第" + (rowIndex + totalHeaderSize) + "行第" + excelColIndexToStr(cellIndex + 1) + "列单元格数据不能为空"); // 添加错误信息
    }

    /**
     * 平台没有当前值的错误处理
     *
     * @param errorPosition    错误坐标 key:行索引 value:列索引
     * @param contentErrorText 内容错误信息集合
     * @param rowIndex         当前行索引
     * @param cellIndex        当前单元格索引
     * @param errorHeaderSize  表头错误坐标起始行索引
     * @param totalHeaderSize  表头总行数
     * @return void
     */
    public static void unIncludeError(LinkedList<LinkedHashMap<Integer, Integer>> errorPosition, LinkedList contentErrorText, int rowIndex, int cellIndex, int errorHeaderSize, int totalHeaderSize) {
        errorPosition.add(ExcelErrorUtil.getEleOfError((rowIndex + errorHeaderSize), cellIndex)); // 添加错误坐标
        contentErrorText.add((contentErrorText.size() + 1) + "、第" + (rowIndex + totalHeaderSize) + "行第" + excelColIndexToStr(cellIndex + 1) + "列单元格数据不属于平台报警类型库"); // 添加错误信息
    }

    /**
     * 设置每个错误坐标
     *
     * @param rowIndex 行索引
     * @param colIndex 列索引
     * @return LinkedHashMap<Integer, Integer>
     */
    public static LinkedHashMap<Integer, Integer> getEleOfError(Integer rowIndex, Integer colIndex) {
        LinkedHashMap<Integer, Integer> eleOfError = new LinkedHashMap<>();
        eleOfError.put(rowIndex, colIndex);
        return eleOfError;
    }

    /**
     * 处理错误信息总结，放在表头第一行
     *
     * @param headList  表头
     * @param errorText 错误信息
     * @return LinkedList<List < String>>
     */
    public static LinkedList<List<String>> handleErrorSummary(LinkedList<List<String>> headList, LinkedList errorText) {
        String errorSummary = "导入失败，文件内容校验错误。\n错误数量总计" + errorText.size() + "个，分别是：\n" + errorText.stream().collect(Collectors.joining(";\n"));
        for (int i = 0; i < headList.size(); i++) {
            headList.get(i).add(0, errorSummary); // 在第一行插入 每一列都插入方便单元格创建和样式处理
        }
        return headList;
    }

    /**
     * 判断泛型类型
     *
     * @param obj
     * @param b
     * @return boolean
     */
    private static <T> boolean instanceofFunc(Object obj, Class<T> b) {
        boolean result;
        if (obj == null) {
            result = false;
        } else {
            try {
                b.cast(obj);
                result = true;
            } catch (ClassCastException e) {
                result = false;
            }
        }
        return result;

    }

}
