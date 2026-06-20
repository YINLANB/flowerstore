package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.UserYouhuijuan;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class UserYouhuijuanDao extends BaseDao {

	private static final RowMapper<UserYouhuijuan> USERYOUHIJUAN_MAPPER = new RowMapper<UserYouhuijuan>() {
		@Override
		public UserYouhuijuan mapRow(ResultSet rs) throws SQLException {
			UserYouhuijuan bean = new UserYouhuijuan();
			bean.setId(rs.getInt("id"));
			bean.setUserid(rs.getInt("userid"));
			bean.setYouhuijuanid(rs.getInt("youhuijuanid"));
			bean.setMingcheng(rs.getString("mingcheng"));
			bean.setJine(rs.getDouble("jine"));
			bean.setMenkan(rs.getDouble("menkan"));
			bean.setStatus(rs.getInt("status"));
			bean.setShijian(rs.getString("shijian"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(UserYouhuijuan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_user_youhuijuan(userid,youhuijuanid,mingcheng,jine,menkan,status,shijian) values(?,?,?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setInt(2, bean.getYouhuijuanid());
			ps.setString(3, bean.getMingcheng());
			ps.setDouble(4, bean.getJine());
			ps.setDouble(5, bean.getMenkan());
			ps.setInt(6, bean.getStatus());
			ps.setString(7, bean.getShijian());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(UserYouhuijuan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_user_youhuijuan set userid=?,youhuijuanid=?,mingcheng=?,jine=?,menkan=?,status=?,shijian=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setInt(2, bean.getYouhuijuanid());
			ps.setString(3, bean.getMingcheng());
			ps.setDouble(4, bean.getJine());
			ps.setDouble(5, bean.getMenkan());
			ps.setInt(6, bean.getStatus());
			ps.setString(7, bean.getShijian());
			ps.setInt(8, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(UserYouhuijuan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_user_youhuijuan where id=?";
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
	public Map<String, List<UserYouhuijuan>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_user_youhuijuan", where, params, pagenum, pagesize, url, USERYOUHIJUAN_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<UserYouhuijuan> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<UserYouhuijuan> list = new ArrayList<UserYouhuijuan>();
		try {
			String sql = "SELECT * from t_user_youhuijuan" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(USERYOUHIJUAN_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public UserYouhuijuan selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		UserYouhuijuan bean = null;
		try {
			String sql = "SELECT * from t_user_youhuijuan" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = USERYOUHIJUAN_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_user_youhuijuan" + buildWhere(params);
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
