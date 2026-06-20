package com.flower.util;


import java.text.SimpleDateFormat;
import java.util.Date;

public class Util {

	
	
	
	
	//获取当前系统时间
	public static String getTime(){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		return sdf.format(date.getTime());
	}
	
	//获取当前系统时间
	public static String getTime2(){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
		Date date = new Date();
		return sdf.format(date.getTime());
	}

	/**
	 * 安全的整数解析，解析失败返回默认值
	 * @param str 要解析的字符串
	 * @param defaultValue 解析失败时的默认值
	 * @return 解析结果或默认值
	 */
	public static int parseInt(String str, int defaultValue) {
		if (str == null || str.trim().isEmpty()) {
			return defaultValue;
		}
		try {
			return Integer.parseInt(str.trim());
		} catch (NumberFormatException e) {
			return defaultValue;
		}
	}

	/**
	 * 安全的双精度浮点数解析，解析失败返回默认值
	 */
	public static double parseDouble(String str, double defaultValue) {
		if (str == null || str.trim().isEmpty()) {
			return defaultValue;
		}
		try {
			return Double.parseDouble(str.trim());
		} catch (NumberFormatException e) {
			return defaultValue;
		}
	}

	/**
	 * HTML转义，防止XSS攻击
	 * @param input 原始字符串
	 * @return 转义后的安全字符串
	 */
	public static String escapeHtml(String input) {
		if (input == null) {
			return "";
		}
		return input.replace("&", "&amp;")
				.replace("<", "&lt;")
				.replace(">", "&gt;")
				.replace("\"", "&quot;")
				.replace("'", "&#39;");
	}

}
