package com.redxun.core.util.common;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import com.alibaba.fastjson.JSONObject;
import net.sourceforge.pinyin4j.PinyinHelper;
import org.apache.commons.lang3.StringUtils;

/**
 * Description: 自定义工具类
 * All Rights Reserved.
 * @version 1.0  2016年6月28日 下午6:55:48
 */
public class ToolsUtil {
	
	/**
	 * Description: 可变偶数参数转换map
	 * Format:"custId", 123, "status", 2, "domain", "www.baidu.com", "postId", 123456
	 * @Version1.0 2016年6月17日 下午4:38:16
	 * @param params
	 * @return
	 */
	public static Map<String, Object> builderMapParams(final Object ...params) {
		if(params.length <= 0){
			throw new IllegalArgumentException("builderParams params is empty!");
		}
		if(params.length % 2 !=0){
			throw new IllegalArgumentException("builderParams params length must be even numbers!");
		}
		Map<String, Object> paramsMap = new HashMap<String, Object>();
		List<Object> objectList = Arrays.asList(params);
		int size = objectList.size();
		for(int i=0; i<size; i=i+2){
			Object k = objectList.get(i);
			if(k instanceof String){
				Object v = objectList.get(i+1);
				paramsMap.put((String)k, v);
			}
		}
		return paramsMap;
	}

	/**
	 * Description: 可变偶数参数转换map
	 * Format:"custId", 123, "status", 2, "domain", "www.baidu.com", "postId", 123456
	 * @Version1.0 2016年6月17日 下午4:38:16
	 * @param params
	 * @return
	 */
	public static Map<String, String> builderStringMapParams(final String... params) {
		if (params.length <= 0) {
			throw new IllegalArgumentException("builderParams params is empty!");
		}
		if (params.length % 2 != 0) {
			throw new IllegalArgumentException("builderParams params length must be even numbers!");
		}
		Map<String, String> paramsMap = new HashMap<>();
		List<String> objectList = Arrays.asList(params);
		int size = objectList.size();
		for (int i = 0; i < size; i = i + 2) {
			String k = objectList.get(i);
			String v = objectList.get(i + 1);
			paramsMap.put(k, v);
		}
		return paramsMap;
	}
	
	/**
	 * 隐藏手机号码中间四位
	 * @param phoneNumber
	 * @return
	 */
	public static String hidenMobilePhoneNumer(String phoneNumber) {
		if(checkMobilePhone(phoneNumber)){
			StringBuffer sb = new StringBuffer();
			sb.append(phoneNumber.substring(0, 3));
			sb.append("****");
			sb.append(phoneNumber.substring(7, phoneNumber.length()));
			return sb.toString();
		}
		return phoneNumber;
	}
	
	/**
	 * Description: 正则校验邮箱
	 * @Version1.0 2015年6月12日 下午4:24:28
	 * @param email
	 * @return
	 */
	public static boolean checkEmail(String email){
		if(StringUtils.isBlank(email)){
			return false;
		}
		String mail_regex = "^\\w+((\\.\\w+)|(-\\w+))*\\@[a-zA-Z0-9]+((\\.|-|__|_)[a-zA-Z0-9]+)*\\.[a-zA-Z0-9]+$";
		Pattern mail_pattern = Pattern.compile(mail_regex);
		return mail_pattern.matcher(email).matches();
	}
	
	/**
	 * Description: 正则校验手机号
	 * @Version1.0 2015年6月12日 下午4:24:46
	 * @param phoneNum
	 * @return
	 */
	public static boolean checkMobilePhone(String phoneNum){
		if(StringUtils.isBlank(phoneNum)){
			return false;
		}
		String phone_regex = "^1[23456789]\\d{9}$";
		Pattern phone_pattern = Pattern.compile(phone_regex);
		return phone_pattern.matcher(phoneNum).matches();
	}
	
	/**
	 * 过滤内容中字母
	 * @param inputString
	 * @return
	 */
	public static String filterBookReviewContentForAlphabet(String inputString){
		if(inputString == null || inputString.length() == 0){
			return "";
		}
		inputString = inputString.replaceAll("[(A-Za-z)]", "");
		return inputString;
	}
	
	/**
	 * 过滤除了汉字、数字、字母之外所有字符
	 * @param inputString
	 * @return
	 */
	public static String reservedCharacters(String inputString){
		if(inputString == null || inputString.length() == 0){
			return "";
		}
		String reg = "[^\\u4e00-\\u9fa5A-Za-z0-9]";
        return inputString.replaceAll(reg, "");
	}
	
	/**
	 * Description: 判断字符串只包含某些特殊字符
	 * @Version1.0 2016年4月1日 下午5:42:07
	 * @param source
	 * @param chars
	 * @return
	 */
	public static boolean stringJustIncludeChars(String source, char... chars){
		if(StringUtils.isNotBlank(source) && chars.length > 0 ){
			int cnt = 0;
			int charCount = source.length();
			for(int i = 0; i < charCount; i++){
				char item = source.charAt(i);
				for(int j = 0; j < chars.length; j++){
					if(chars[j] == item){
						cnt++;
						break;
					}
				}
			}
			if(cnt == charCount){
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Description: 检查必传参数都不为空
	 * @Version1.0 2016年7月7日 下午1:36:30
	 * @param params
	 * @return
	 */
	public static boolean checkParamsNotEmpty(String... params){
		if(null == params || params.length <= 0){
			return false;
		}
		for(String str:params){
			if(StringUtils.isBlank(str)){
				return false;
			}
		}
		return true;
	}
	
	/**
	 * Description: 校验vsn格式：总长度10位，必须且只包含至少1位数字和至少1位大小写字母
	 * @Version1.0 2018年3月23日 下午3:23:21
	 * @param vsn
	 * @return 
	 */
	public static boolean checkVSNFormat(String vsn) {
		if (vsn == null || vsn == "") {
			return false;
		} 
		// 格式不满足数字加大小写字母
		// String regex = "^(?![0-9]+$)(?![A-Z]+$)[0-9A-Z]{10}$";
		String regex = "^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{10}$";
		return vsn.matches(regex);
	}

	/**
	 * 首字母排序功能
	 */
	public static List<JSONObject> sortFirst(List<JSONObject> objectInfoDTOS) {
		objectInfoDTOS.sort((v1, v2) -> {
			char[] chars1 = null;
			char[] chars2 = null;
			chars1 = v1.getString("id").toCharArray();
			chars2 = v2.getString("id").toCharArray();
			String c1 = Character.toString(chars1[0]);
			String c2 = Character.toString(chars2[0]);
			if (Character.toString(chars1[0]).matches("[\\u4E00-\\u9FA5]+")) {
				c1 = PinyinHelper.toHanyuPinyinStringArray(chars1[0])[0];
			}
			if (Character.toString(chars2[0]).matches("[\\u4E00-\\u9FA5]+")) {
				c2 = PinyinHelper.toHanyuPinyinStringArray(chars2[0])[0];
			}
			return c1.compareTo(c2);
		});
		return objectInfoDTOS;
	}

}