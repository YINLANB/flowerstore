package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.flower.bean.User;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class UserDao extends BaseDao {

	private static final RowMapper<User> USER_MAPPER = new RowMapper<User>() {
		@Override
		public User mapRow(ResultSet rs) throws SQLException {
			User bean = new User();
			bean.setId(rs.getInt("id"));
			bean.setDianhua(rs.getString("dianhua"));
			bean.setDizhi(rs.getString("dizhi"));
			bean.setPassword(rs.getString("password"));
			bean.setRole(rs.getInt("role"));
			bean.setUsername(rs.getString("username"));
			bean.setXingming(rs.getString("xingming"));
			bean.setTouxiang(rs.getString("touxiang"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(User bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_User(username,password,xingming,role,dianhua,dizhi,touxiang) values(?,?,?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getUsername());
			ps.setString(2, bean.getPassword());
			ps.setString(3, bean.getXingming());
			ps.setInt(4, bean.getRole());
			ps.setString(5, bean.getDianhua());
			ps.setString(6, bean.getDizhi());
			ps.setString(7, bean.getTouxiang());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(User bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_User set username=?,password=?,xingming=?,role=?,dianhua=?,dizhi=?,touxiang=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getUsername());
			ps.setString(2, bean.getPassword());
			ps.setString(3, bean.getXingming());
			ps.setInt(4, bean.getRole());
			ps.setString(5, bean.getDianhua());
			ps.setString(6, bean.getDizhi());
			ps.setString(7, bean.getTouxiang());
			ps.setInt(8, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(User bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_User where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 按查询条件查询列表信息（支持分页，使用SQL LIMIT/OFFSET）
	public Map<String, List<User>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_User", where, params, pagenum, pagesize, url, USER_MAPPER);
	}

	// 查询单条记录（参数化）
	public User selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		User bean = null;
		try {
			String sql = "SELECT * from t_User" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = USER_MAPPER.mapRow(rs);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return bean;
	}

	// 查询记录数（参数化，修复rs.next() bug）
	public int selectBeancount(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int count = 0;
		try {
			String sql = "SELECT count(*) from t_User" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				count = rs.getInt(1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return count;
	}
}
