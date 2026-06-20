package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Fenlei;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class FenleiDao extends BaseDao {

	private static final RowMapper<Fenlei> FENLEI_MAPPER = new RowMapper<Fenlei>() {
		@Override
		public Fenlei mapRow(ResultSet rs) throws SQLException {
			Fenlei bean = new Fenlei();
			bean.setId(rs.getInt("id"));
			bean.setFname(rs.getString("fname"));
			bean.setParentid(rs.getInt("parentid"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Fenlei bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_Fenlei(fname,parentid) values(?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getFname());
			ps.setInt(2, bean.getParentid());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Fenlei bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_Fenlei set fname=?,parentid=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getFname());
			ps.setInt(2, bean.getParentid());
			ps.setInt(3, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Fenlei bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_Fenlei where id=?";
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
	public Map<String, List<Fenlei>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_Fenlei", where, params, pagenum, pagesize, url, FENLEI_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Fenlei> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Fenlei> list = new ArrayList<Fenlei>();
		try {
			String sql = "SELECT * from t_Fenlei" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(FENLEI_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Fenlei selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Fenlei bean = null;
		try {
			String sql = "SELECT * from t_Fenlei" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = FENLEI_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_Fenlei" + buildWhere(params);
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
