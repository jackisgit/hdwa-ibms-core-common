package com.redxun.core.constant.alarm;

import java.util.HashMap;
import java.util.Map;

/**
 * 对象类型的前缀与全名的来回映射，以及根据边类型获取对应的对象类型前缀
 */
public class ObjectTypeMapping {

	public static final Map<String, String> FULLNAME_PREFIX = new HashMap<String, String>();

	static {
		FULLNAME_PREFIX.put("project", "Pj");
		FULLNAME_PREFIX.put("building", "Bd");
		FULLNAME_PREFIX.put("floor", "Fl");
		FULLNAME_PREFIX.put("space", "Sp");
		FULLNAME_PREFIX.put("system", "Sy");
		FULLNAME_PREFIX.put("equipment", "Eq");
		FULLNAME_PREFIX.put("shaft", "Sh");
		FULLNAME_PREFIX.put("component", "Ec");
		FULLNAME_PREFIX.put("property", "Pe");
	}
}