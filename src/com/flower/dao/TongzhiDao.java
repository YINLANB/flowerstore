package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Tongzhi;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class TongzhiDao extends BaseDao {

	private static final RowMapper<Tongzhi> TONGZHI_MAPPER = new RowMapper<Tongzhi>() {
		@Override
		public Tongzhi mapRow(ResultSet rs) throws SQLException {
			Tongzhi bean = new Tongzhi();
			bean.setId(rs.getInt("id"));
			bean.setUserid(rs.getInt("userid"));
			bean.setTitle(rs.getString("title"));
			bean.setContent(rs.getString("content"));
			bean.setStatus(rs.getInt("status"));
			bean.setShijian(rs.getString("shijian"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Tongzhi bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_tongzhi(userid,title,content,status,shijian) values(?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setString(2, bean.getTitle());
			ps.setString(3, bean.getContent());
			ps.setInt(4, bean.getStatus());
			ps.setString(5, bean.getShijian());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Tongzhi bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_tongzhi set userid=?,title=?,content=?,status=?,shijian=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setString(2, bean.getTitle());
			ps.setString(3, bean.getContent());
			ps.setInt(4, bean.getStatus());
			ps.setString(5, bean.getShijian());
			ps.setInt(6, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Tongzhi bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_tongzhi where id=?";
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
	public Map<String, List<Tongzhi>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_tongzhi", where, params, pagenum, pagesize, url, TONGZHI_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Tongzhi> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Tongzhi> list = new ArrayList<Tongzhi>();
		try {
			String sql = "SELECT * from t_tongzhi" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(TONGZHI_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Tongzhi selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Tongzhi bean = null;
		try {
			String sql = "SELECT * from t_tongzhi" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = TONGZHI_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_tongzhi" + buildWhere(params);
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
