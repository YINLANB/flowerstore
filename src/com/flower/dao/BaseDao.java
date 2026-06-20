package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.flower.util.DBConn;
import com.flower.util.Pager;
import com.flower.util.QueryParam;

/**
 * DAO基类，提供通用的参数化查询构建方法
 */
public abstract class BaseDao {

	/**
	 * 根据查询参数构建WHERE子句（使用?占位符）
	 * @param params 查询参数列表
	 * @return WHERE子句（包含" where "前缀）
	 */
	protected String buildWhere(List<QueryParam> params) {
		if (params == null || params.isEmpty()) {
			return "";
		}
		StringBuilder sb = new StringBuilder(" where ");
		for (int i = 0; i < params.size(); i++) {
			if (i > 0) {
				sb.append(" and ");
			}
			sb.append(params.get(i).toSql());
		}
		return sb.toString();
	}

	/**
	 * 根据查询参数构建ORDER BY + LIMIT子句
	 * @param params 查询参数列表
	 * @param orderBy 排序字段，如 "id desc"
	 * @param limit 限制数量，-1表示不限制
	 * @return 完整的WHERE + ORDER BY + LIMIT子句
	 */
	protected String buildQuery(List<QueryParam> params, String orderBy, int limit) {
		StringBuilder sb = new StringBuilder();
		if (params != null && !params.isEmpty()) {
			sb.append(" where ");
			for (int i = 0; i < params.size(); i++) {
				if (i > 0) {
					sb.append(" and ");
				}
				sb.append(params.get(i).toSql());
			}
		}
		if (orderBy != null && !orderBy.isEmpty()) {
			sb.append(" order by ").append(orderBy);
		}
		if (limit > 0) {
			sb.append(" limit ").append(limit);
		}
		return sb.toString();
	}

	/**
	 * 设置PreparedStatement参数
	 */
	protected void setParams(PreparedStatement ps, List<QueryParam> params) throws SQLException {
		if (params != null) {
			for (int i = 0; i < params.size(); i++) {
				QueryParam param = params.get(i);
				Object val = param.getValue();
				if (val instanceof Integer) {
					ps.setInt(i + 1, (Integer) val);
				} else if (val instanceof Double) {
					ps.setDouble(i + 1, (Double) val);
				} else {
					ps.setString(i + 1, val == null ? null : val.toString());
				}
			}
		}
	}

	/**
	 * 通用分页查询
	 * @param tableName 表名
	 * @param where 带占位符的WHERE子句
	 * @param params 查询参数
	 * @param pagenum 当前页码
	 * @param pagesize 每页数量
	 * @param url 分页URL
	 * @param rowMapper 行映射器
	 * @return Map（key为分页HTML，value为数据列表）
	 */
	protected <T> Map<String, List<T>> getPagedList(String tableName, String where,
			List<QueryParam> params, int pagenum, int pagesize, String url, RowMapper<T> rowMapper) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<T> list = new ArrayList<T>();
		int total = 0;
		try {
			// 查询总数
			String countSql = "SELECT count(*) from " + tableName + where;
			conn = DBConn.getConn();
			ps = conn.prepareStatement(countSql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				total = rs.getInt(1);
			}
			rs.close();
			ps.close();

			// 使用LIMIT/OFFSET进行分页查询
			int offset = (pagenum - 1) * pagesize;
			String dataSql = "SELECT * from " + tableName + where + " limit ? offset ?";
			ps = conn.prepareStatement(dataSql);
			setParams(ps, params);
			ps.setInt(params == null ? 1 : params.size() + 1, pagesize);
			ps.setInt(params == null ? 2 : params.size() + 2, offset);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(rowMapper.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}

		Map<String, List<T>> map = new HashMap<String, List<T>>();
		String pagerinfo = Pager.getPagerNormal(total, pagesize, pagenum, url, "共有" + total + "条记录");
		map.put(pagerinfo, list);
		return map;
	}

	/**
	 * 行映射器接口
	 */
	public interface RowMapper<T> {
		T mapRow(ResultSet rs) throws SQLException;
	}
}
