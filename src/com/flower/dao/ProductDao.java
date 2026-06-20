package com.flower.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.flower.bean.Product;
import com.flower.util.DBConn;
import com.flower.util.QueryParam;

public class ProductDao extends BaseDao {

	private static final RowMapper<Product> PRODUCT_MAPPER = new RowMapper<Product>() {
		@Override
		public Product mapRow(ResultSet rs) throws SQLException {
			Product bean = new Product();
			bean.setId(rs.getInt("id"));
			bean.setCreatetime(rs.getString("createtime"));
			bean.setDianjishu(rs.getInt("dianjishu"));
			bean.setFenleiid(rs.getString("fenleiid"));
			bean.setFname(rs.getString("fname"));
			bean.setImgpath(rs.getString("imgpath"));
			bean.setJiage(rs.getDouble("jiage"));
			bean.setMiaoshu(rs.getString("miaoshu"));
			bean.setPname(rs.getString("pname"));
			bean.setTuijian(rs.getString("tuijian"));
			bean.setXiaoliang(rs.getInt("xiaoliang"));
			bean.setKucun(rs.getInt("kucun"));
			bean.setImgpath2(rs.getString("imgpath2"));
			bean.setImgpath3(rs.getString("imgpath3"));
			return bean;
		}
	};

	// 插入记录
	public void insertBean(Product bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "insert into t_Product(pname,imgpath,imgpath2,imgpath3,createtime,fenleiid,fname,jiage,tuijian,dianjishu,xiaoliang,miaoshu,kucun) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getPname());
			ps.setString(2, bean.getImgpath());
			ps.setString(3, bean.getImgpath2());
			ps.setString(4, bean.getImgpath3());
			ps.setString(5, bean.getCreatetime());
			ps.setString(6, bean.getFenleiid());
			ps.setString(7, bean.getFname());
			ps.setDouble(8, bean.getJiage());
			ps.setString(9, bean.getTuijian());
			ps.setInt(10, bean.getDianjishu());
			ps.setInt(11, bean.getXiaoliang());
			ps.setString(12, bean.getMiaoshu());
			ps.setInt(13, bean.getKucun());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 更新记录（参数化，防注入）
	public void updateBean(Product bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "update t_Product set pname=?,imgpath=?,imgpath2=?,imgpath3=?,createtime=?,fenleiid=?,fname=?,jiage=?,tuijian=?,dianjishu=?,xiaoliang=?,miaoshu=?,kucun=? where id=?";
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			ps.setString(1, bean.getPname());
			ps.setString(2, bean.getImgpath());
			ps.setString(3, bean.getImgpath2());
			ps.setString(4, bean.getImgpath3());
			ps.setString(5, bean.getCreatetime());
			ps.setString(6, bean.getFenleiid());
			ps.setString(7, bean.getFname());
			ps.setDouble(8, bean.getJiage());
			ps.setString(9, bean.getTuijian());
			ps.setInt(10, bean.getDianjishu());
			ps.setInt(11, bean.getXiaoliang());
			ps.setString(12, bean.getMiaoshu());
			ps.setInt(13, bean.getKucun());
			ps.setInt(14, bean.getId());
			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, null);
		}
	}

	// 删除记录（参数化，防注入）
	public void deleteBean(Product bean) {
		Connection conn = null;
		PreparedStatement ps = null;
		try {
			String sql = "delete from t_Product where id=?";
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
	public Map<String, List<Product>> getList(int pagenum, int pagesize, String url, List<QueryParam> params) {
		String where = buildWhere(params);
		return getPagedList("t_Product", where, params, pagenum, pagesize, url, PRODUCT_MAPPER);
	}

	// 查询列表（不分页，参数化）
	public List<Product> getList(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		List<Product> list = new ArrayList<Product>();
		try {
			String sql = "SELECT * from t_Product" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			while (rs.next()) {
				list.add(PRODUCT_MAPPER.mapRow(rs));
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			DBConn.close(conn, ps, rs);
		}
		return list;
	}

	// 查询单条记录（参数化）
	public Product selectBean(List<QueryParam> params) {
		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Product bean = null;
		try {
			String sql = "SELECT * from t_Product" + buildWhere(params);
			conn = DBConn.getConn();
			ps = conn.prepareStatement(sql);
			setParams(ps, params);
			rs = ps.executeQuery();
			if (rs.next()) {
				bean = PRODUCT_MAPPER.mapRow(rs);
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
			String sql = "SELECT count(*) from t_Product" + buildWhere(params);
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
