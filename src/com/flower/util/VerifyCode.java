package com.flower.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;

/**
 * 验证码生成工具类
 */
public class VerifyCode {

	private static final int WIDTH = 100;
	private static final int HEIGHT = 35;
	private static final int CODE_LENGTH = 4;
	private static final String CODE_CHARS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

	/**
	 * 生成验证码图片
	 * @param code 输出参数，用于接收验证码字符串
	 * @return 验证码图片的字节数组（PNG格式）
	 */
	public static byte[] generate(String[] code) {
		BufferedImage image = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_INT_RGB);
		Graphics g = image.getGraphics();

		// 背景
		g.setColor(getRandomColor(200, 250));
		g.fillRect(0, 0, WIDTH, HEIGHT);

		// 边框
		g.setColor(getRandomColor(100, 200));
		g.drawRect(0, 0, WIDTH - 1, HEIGHT - 1);

		// 干扰线
		Random random = new Random();
		for (int i = 0; i < 30; i++) {
			g.setColor(getRandomColor(150, 200));
			int x1 = random.nextInt(WIDTH);
			int y1 = random.nextInt(HEIGHT);
			int x2 = random.nextInt(WIDTH);
			int y2 = random.nextInt(HEIGHT);
			g.drawLine(x1, y1, x2, y2);
		}

		// 生成验证码
		StringBuilder sb = new StringBuilder();
		g.setFont(new Font("Arial", Font.BOLD, 24));
		for (int i = 0; i < CODE_LENGTH; i++) {
			String str = String.valueOf(CODE_CHARS.charAt(random.nextInt(CODE_CHARS.length())));
			sb.append(str);
			g.setColor(new Color(20 + random.nextInt(110), 20 + random.nextInt(110), 20 + random.nextInt(110)));
			g.drawString(str, 20 * i + 10, 26);
		}

		if (code != null && code.length > 0) {
			code[0] = sb.toString();
		}

		g.dispose();

		try {
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(image, "png", baos);
			return baos.toByteArray();
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
	}

	private static Color getRandomColor(int fc, int bc) {
		Random random = new Random();
		if (fc > 255) fc = 255;
		if (bc > 255) bc = 255;
		int r = fc + random.nextInt(bc - fc);
		int g = fc + random.nextInt(bc - fc);
		int b = fc + random.nextInt(bc - fc);
		return new Color(r, g, b);
	}
}
