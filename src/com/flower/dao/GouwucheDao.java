package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Gouwuche;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class GouwucheDao extends BaseDao {

	private static final RowMapper<Gouwuche> GOUWUCHE_MAPPER = new RowMapper<Gouwuche>() {
		@Override
		public Gouwuche mapRow(ResultSet rs) throws SQLException {
			Gouwuche bean = new Gouwuche();
			bean.setId(rs.getInt("id"));
			bean.setJiage(rs.getDouble("jiage"));
			bean.setPid(rs.getInt("pid"));
			bean.setPname(rs.getString("pname"));
			bean.setShuliang(rs.getInt("shuliang"));
			bean.setUserid(rs.getInt("userid"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Gouwuche bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_Gouwuche(userid,pid,pname,jiage,shuliang) values(?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setInt(2, bean.getPid());
			ps.setString(3, bean.getPname());
			ps.setDouble(4, bean.getJiage());
			ps.setInt(5, bean.getShuliang());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Gouwuche bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_Gouwuche set userid=?,pid=?,pname=?,jiage=?,shuliang=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getUserid());
			ps.setInt(2, bean.getPid());
			ps.setString(3, bean.getPname());
			ps.setDouble(4, bean.getJiage());
			ps.setInt(5, bean.getShuliang());
			ps.setInt(6, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Gouwuche bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_Gouwuche where id=?";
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
	public Map<String, List<Gouwuche>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_Gouwuche", where, params, pagenum, pagesize, url, GOUWUCHE_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Gouwuche> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Gouwuche> list = new ArrayList<Gouwuche>();
		try {
			String sql = "SELECT * from t_Gouwuche" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(GOUWUCHE_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Gouwuche selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Gouwuche bean = null;
		try {
			String sql = "SELECT * from t_Gouwuche" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = GOUWUCHE_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_Gouwuche" + buildWhere(params);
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
