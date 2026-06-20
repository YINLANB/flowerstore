package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Youhuijuan;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class YouhuijuanDao extends BaseDao {

	private static final RowMapper<Youhuijuan> YOUHIJUAN_MAPPER = new RowMapper<Youhuijuan>() {
		@Override
		public Youhuijuan mapRow(ResultSet rs) throws SQLException {
			Youhuijuan bean = new Youhuijuan();
			bean.setId(rs.getInt("id"));
			bean.setMingcheng(rs.getString("mingcheng"));
			bean.setJine(rs.getDouble("jine"));
			bean.setMenkan(rs.getDouble("menkan"));
			bean.setShuliang(rs.getInt("shuliang"));
			bean.setStatus(rs.getInt("status"));
			bean.setShijian(rs.getString("shijian"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Youhuijuan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_youhuijuan(mingcheng,jine,menkan,shuliang,status,shijian) values(?,?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getMingcheng());
			ps.setDouble(2, bean.getJine());
			ps.setDouble(3, bean.getMenkan());
			ps.setInt(4, bean.getShuliang());
			ps.setInt(5, bean.getStatus());
			ps.setString(6, bean.getShijian());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Youhuijuan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_youhuijuan set mingcheng=?,jine=?,menkan=?,shuliang=?,status=?,shijian=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getMingcheng());
			ps.setDouble(2, bean.getJine());
			ps.setDouble(3, bean.getMenkan());
			ps.setInt(4, bean.getShuliang());
			ps.setInt(5, bean.getStatus());
			ps.setString(6, bean.getShijian());
			ps.setInt(7, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Youhuijuan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_youhuijuan where id=?";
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
	public Map<String, List<Youhuijuan>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_youhuijuan", where, params, pagenum, pagesize, url, YOUHIJUAN_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Youhuijuan> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Youhuijuan> list = new ArrayList<Youhuijuan>();
		try {
			String sql = "SELECT * from t_youhuijuan" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(YOUHIJUAN_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Youhuijuan selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Youhuijuan bean = null;
		try {
			String sql = "SELECT * from t_youhuijuan" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = YOUHIJUAN_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_youhuijuan" + buildWhere(params);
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
