package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Dingdan;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class DingdanDao extends BaseDao {

	private static final RowMapper<Dingdan> DINGDAN_MAPPER = new RowMapper<Dingdan>() {
		@Override
		public Dingdan mapRow(ResultSet rs) throws SQLException {
			Dingdan bean = new Dingdan();
			bean.setId(rs.getInt("id"));
			bean.setBeizhu(rs.getString("beizhu"));
			bean.setDianhua(rs.getString("dianhua"));
			bean.setDizhi(rs.getString("dizhi"));
			bean.setOrderid(rs.getString("orderid"));
			bean.setShijian(rs.getString("shijian"));
			bean.setStatus(rs.getString("status"));
			bean.setUserid(rs.getInt("userid"));
			bean.setXiangqing(rs.getString("xiangqing"));
			bean.setXingming(rs.getString("xingming"));
			bean.setZongjia(rs.getDouble("zongjia"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Dingdan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_Dingdan(status,userid,xingming,dianhua,dizhi,xiangqing,orderid,beizhu,shijian,zongjia) values(?,?,?,?,?,?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getStatus());
			ps.setInt(2, bean.getUserid());
			ps.setString(3, bean.getXingming());
			ps.setString(4, bean.getDianhua());
			ps.setString(5, bean.getDizhi());
			ps.setString(6, bean.getXiangqing());
			ps.setString(7, bean.getOrderid());
			ps.setString(8, bean.getBeizhu());
			ps.setString(9, bean.getShijian());
			ps.setDouble(10, bean.getZongjia());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Dingdan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_Dingdan set status=?,userid=?,xingming=?,dianhua=?,dizhi=?,xiangqing=?,orderid=?,beizhu=?,shijian=?,zongjia=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getStatus());
			ps.setInt(2, bean.getUserid());
			ps.setString(3, bean.getXingming());
			ps.setString(4, bean.getDianhua());
			ps.setString(5, bean.getDizhi());
			ps.setString(6, bean.getXiangqing());
			ps.setString(7, bean.getOrderid());
			ps.setString(8, bean.getBeizhu());
			ps.setString(9, bean.getShijian());
			ps.setDouble(10, bean.getZongjia());
			ps.setInt(11, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Dingdan bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_Dingdan where id=?";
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
	public Map<String, List<Dingdan>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_Dingdan", where, params, pagenum, pagesize, url, DINGDAN_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Dingdan> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Dingdan> list = new ArrayList<Dingdan>();
		try {
			String sql = "SELECT * from t_Dingdan" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(DINGDAN_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Dingdan selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Dingdan bean = null;
		try {
			String sql = "SELECT * from t_Dingdan" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = DINGDAN_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_Dingdan" + buildWhere(params);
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
