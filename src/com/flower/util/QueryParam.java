package com.flower.util;

/**
 * 查询参数封装类，用于安全的参数化查询，防止SQL注入
 */
public class QueryParam {

	private String field;      // 字段名
	private String operator;   // 操作符：=, like, >=, <=
	private Object value;      // 参数值

	public QueryParam(String field, String operator, Object value) {
		this.field = field;
		this.operator = operator;
		this.value = value;
	}

	public String getField() {
		return field;
	}

	public String getOperator() {
		return operator;
	}

	public Object getValue() {
		return value;
	}

	/**
	 * 构建WHERE子句片段（使用?占位符）
	 */
	public String toSql() {
		if ("like".equalsIgnoreCase(operator)) {
			return field + " like ?";
		}
		return field + " " + operator + " ?";
	}
}
