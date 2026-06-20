package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Dizhi;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class DizhiDao extends BaseDao {

	private static final RowMapper<Dizhi> DIZHI_MAPPER = new RowMapper<Dizhi>() {
		@Override
		public Dizhi mapRow(ResultSet rs) throws SQLException {
			Dizhi bean = new Dizhi();
			bean.setId(rs.getInt("id"));
			bean.setUserid(rs.getInt("userid"));
			bean.setXingming(rs.getString("xingming"));
			bean.setDianhua(rs.getString("dianhua"));
			bean.setDizhi(rs.getString("dizhi"));
			bean.setMoren(rs.getInt("moren"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Dizhi bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_dizhi(userid,xingming,dianhua,dizhi,moren) values(?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setString(2, bean.getXingming());
			ps.setString(3, bean.getDianhua());
			ps.setString(4, bean.getDizhi());
			ps.setInt(5, bean.getMoren());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Dizhi bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_dizhi set userid=?,xingming=?,dianhua=?,dizhi=?,moren=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setString(2, bean.getXingming());
			ps.setString(3, bean.getDianhua());
			ps.setString(4, bean.getDizhi());
			ps.setInt(5, bean.getMoren());
			ps.setInt(6, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Dizhi bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_dizhi where id=?";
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
	public Map<String, List<Dizhi>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_dizhi", where, params, pagenum, pagesize, url, DIZHI_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Dizhi> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Dizhi> list = new ArrayList<Dizhi>();
		try {
			String sql = "SELECT * from t_dizhi" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(DIZHI_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Dizhi selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Dizhi bean = null;
		try {
			String sql = "SELECT * from t_dizhi" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = DIZHI_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_dizhi" + buildWhere(params);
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
