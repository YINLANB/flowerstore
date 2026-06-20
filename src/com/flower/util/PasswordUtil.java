package com.flower.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * 密码加密工具类，使用SHA-256哈希算法
 */
public class PasswordUtil {

	private static final String SALT = "flowerstore2024";

	/**
	 * 对密码进行SHA-256加密
	 */
	public static String encrypt(String password) {
		if (password == null) {
			return null;
		}
		try {
			MessageDigest md = MessageDigest.getInstance("SHA-256");
			md.update((SALT + password).getBytes());
			byte[] digest = md.digest();
			StringBuilder sb = new StringBuilder();
			for (byte b : digest) {
				sb.append(String.format("%02x", b & 0xff));
			}
			return sb.toString();
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			return password;
		}
	}

	/**
	 * 验证密码是否匹配
	 */
	public static boolean verify(String rawPassword, String encryptedPassword) {
		if (rawPassword == null || encryptedPassword == null) {
			return false;
		}
		return encrypt(rawPassword).equals(encryptedPassword);
	}
}
