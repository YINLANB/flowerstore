package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Gonggao;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class GonggaoDao extends BaseDao {

	private static final RowMapper<Gonggao> GONGGAO_MAPPER = new RowMapper<Gonggao>() {
		@Override
		public Gonggao mapRow(ResultSet rs) throws SQLException {
			Gonggao bean = new Gonggao();
			bean.setId(rs.getInt("id"));
			bean.setBiaoti(rs.getString("biaoti"));
			bean.setNeirong(rs.getString("neirong"));
			bean.setShijian(rs.getString("shijian"));
			bean.setZhiding(rs.getInt("zhiding"));
			bean.setGuoqishijian(rs.getString("guoqishijian"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Gonggao bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_Gonggao(biaoti,neirong,shijian,zhiding,guoqishijian) values(?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getBiaoti());
			ps.setString(2, bean.getNeirong());
			ps.setString(3, bean.getShijian());
			ps.setInt(4, bean.getZhiding());
			ps.setString(5, bean.getGuoqishijian());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Gonggao bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_Gonggao set biaoti=?,neirong=?,shijian=?,zhiding=?,guoqishijian=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getBiaoti());
			ps.setString(2, bean.getNeirong());
			ps.setString(3, bean.getShijian());
			ps.setInt(4, bean.getZhiding());
			ps.setString(5, bean.getGuoqishijian());
			ps.setInt(6, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Gonggao bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_Gonggao where id=?";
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
	public Map<String, List<Gonggao>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_Gonggao", where, params, pagenum, pagesize, url, GONGGAO_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Gonggao> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Gonggao> list = new ArrayList<Gonggao>();
		try {
			String sql = "SELECT * from t_Gonggao" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(GONGGAO_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Gonggao selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Gonggao bean = null;
		try {
			String sql = "SELECT * from t_Gonggao" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = GONGGAO_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_Gonggao" + buildWhere(params);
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
