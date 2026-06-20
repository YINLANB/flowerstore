package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Pinglun;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class PinglunDao extends BaseDao {

	private static final RowMapper<Pinglun> PINGLUN_MAPPER = new RowMapper<Pinglun>() {
		@Override
		public Pinglun mapRow(ResultSet rs) throws SQLException {
			Pinglun bean = new Pinglun();
			bean.setId(rs.getInt("id"));
			bean.setDingdanid(rs.getInt("dingdanid"));
			bean.setUserid(rs.getInt("userid"));
			bean.setProductid(rs.getInt("productid"));
			bean.setUsername(rs.getString("username"));
			bean.setPname(rs.getString("pname"));
			bean.setContent(rs.getString("content"));
			bean.setPinfen(rs.getInt("pinfen"));
			bean.setShijian(rs.getString("shijian"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Pinglun bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_pinglun(dingdanid,userid,productid,username,pname,content,pinfen,shijian) values(?,?,?,?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getDingdanid());
			ps.setInt(2, bean.getUserid());
			ps.setInt(3, bean.getProductid());
			ps.setString(4, bean.getUsername());
			ps.setString(5, bean.getPname());
			ps.setString(6, bean.getContent());
			ps.setInt(7, bean.getPinfen());
			ps.setString(8, bean.getShijian());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Pinglun bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_pinglun set dingdanid=?,userid=?,productid=?,username=?,pname=?,content=?,pinfen=?,shijian=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setInt(1, bean.getDingdanid());
			ps.setInt(2, bean.getUserid());
			ps.setInt(3, bean.getProductid());
			ps.setString(4, bean.getUsername());
			ps.setString(5, bean.getPname());
			ps.setString(6, bean.getContent());
			ps.setInt(7, bean.getPinfen());
			ps.setString(8, bean.getShijian());
			ps.setInt(9, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Pinglun bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_pinglun where id=?";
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
	public Map<String, List<Pinglun>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_pinglun", where, params, pagenum, pagesize, url, PINGLUN_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Pinglun> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Pinglun> list = new ArrayList<Pinglun>();
		try {
			String sql = "SELECT * from t_pinglun" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(PINGLUN_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Pinglun selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Pinglun bean = null;
		try {
			String sql = "SELECT * from t_pinglun" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = PINGLUN_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_pinglun" + buildWhere(params);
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
