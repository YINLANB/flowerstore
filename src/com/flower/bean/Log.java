package com.flower.bean;

//操作日志

public class Log {

	private int id;//主键
	private int userid;//操作人ID
	private String username;//操作人用户名
	private String action;//操作描述
	private String ip;//操作IP
	private String shijian;//操作时间

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public int getUserid() { return userid; }
	public void setUserid(int userid) { this.userid = userid; }

	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }

	public String getAction() { return action; }
	public void setAction(String action) { this.action = action; }

	public String getIp() { return ip; }
	public void setIp(String ip) { this.ip = ip; }

	public String getShijian() { return shijian; }
	public void setShijian(String shijian) { this.shijian = shijian; }
}
