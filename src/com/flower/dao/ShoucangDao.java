package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Shoucang;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class ShoucangDao extends BaseDao {

	private static final RowMapper<Shoucang> SHOUCANG_MAPPER = new RowMapper<Shoucang>() {
		@Override
		public Shoucang mapRow(ResultSet rs) throws SQLException {
			Shoucang bean = new Shoucang();
			bean.setId(rs.getInt("id"));
			bean.setUserid(rs.getInt("userid"));
			bean.setProductid(rs.getInt("productid"));
			bean.setPname(rs.getString("pname"));
			bean.setShijian(rs.getString("shijian"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Shoucang bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_shoucang(userid,productid,pname,shijian) values(?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setInt(2, bean.getProductid());
			ps.setString(3, bean.getPname());
			ps.setString(4, bean.getShijian());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Shoucang bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_shoucang set userid=?,productid=?,pname=?,shijian=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setInt(2, bean.getProductid());
			ps.setString(3, bean.getPname());
			ps.setString(4, bean.getShijian());
			ps.setInt(5, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Shoucang bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_shoucang where id=?";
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
	public Map<String, List<Shoucang>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_shoucang", where, params, pagenum, pagesize, url, SHOUCANG_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Shoucang> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Shoucang> list = new ArrayList<Shoucang>();
		try {
			String sql = "SELECT * from t_shoucang" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(SHOUCANG_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Shoucang selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Shoucang bean = null;
		try {
			String sql = "SELECT * from t_shoucang" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = SHOUCANG_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_shoucang" + buildWhere(params);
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
