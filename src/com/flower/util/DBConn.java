package com.flower.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 数据库连接工具类
 * 使用连接池管理数据库连接，提供安全的资源关闭方法
 */
public class DBConn {

	private static String username = "root";
	private static String password = "123456";
	private static String url = "jdbc:mysql://localhost:3306/flowershop?characterEncoding=utf-8&serverTimezone=GMT%2B8";
	private static String jdbc = "com.mysql.cj.jdbc.Driver";

	// 简易连接池（固定大小）
	private static final int POOL_SIZE = 10;
	private static final Connection[] pool = new Connection[POOL_SIZE];
	private static final boolean[] used = new boolean[POOL_SIZE];
	private static boolean initialized = false;

	static {
		try {
			Class.forName(jdbc);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	/**
	 * 从连接池获取数据库连接
	 */
	public static synchronized Connection getConn() {
		if (!initialized) {
			initPool();
		}
		for (int i = 0; i < POOL_SIZE; i++) {
			if (!used[i]) {
				try {
					if (pool[i] == null || pool[i].isClosed()) {
						pool[i] = DriverManager.getConnection(url, username, password);
					}
					// 验证连接是否有效
					if (pool[i].isValid(1)) {
						used[i] = true;
						return pool[i];
					} else {
						pool[i] = DriverManager.getConnection(url, username, password);
						used[i] = true;
						return pool[i];
					}
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
		}
		// 池满时创建临时连接
		try {
			return DriverManager.getConnection(url, username, password);
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * 初始化连接池
	 */
	private static void initPool() {
		for (int i = 0; i < POOL_SIZE; i++) {
			try {
				pool[i] = DriverManager.getConnection(url, username, password);
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		initialized = true;
	}

	/**
	 * 归还连接到连接池
	 */
	public static synchronized void release(Connection conn) {
		if (conn == null) return;
		for (int i = 0; i < POOL_SIZE; i++) {
			if (pool[i] == conn) {
				used[i] = false;
				return;
			}
		}
		// 不是池中的连接（池满时创建的临时连接），直接关闭
		closeQuietly(conn);
	}

	/**
	 * 关闭数据库资源（兼容旧代码）
	 */
	public static void close(Connection conn, PreparedStatement ps, ResultSet rs) {
		closeQuietly(rs);
		closeQuietly(ps);
		release(conn);
	}

	/**
	 * 安静地关闭ResultSet
	 */
	private static void closeQuietly(ResultSet rs) {
		if (rs != null) {
			try { rs.close(); } catch (SQLException ignored) {}
		}
	}

	/**
	 * 安静地关闭PreparedStatement
	 */
	private static void closeQuietly(PreparedStatement ps) {
		if (ps != null) {
			try { ps.close(); } catch (SQLException ignored) {}
		}
	}

	/**
	 * 安静地关闭Connection
	 */
	private static void closeQuietly(Connection conn) {
		if (conn != null) {
			try { conn.close(); } catch (SQLException ignored) {}
		}
	}
}
