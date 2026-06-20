package com.flower.bean;

//公告

public class Gonggao {

	private int id;//主键
	private String biaoti;//标题
	private String neirong;//内容
	private String shijian;//添加时间
	private int zhiding;//是否置顶 0否 1是
	private String guoqishijian;//过期时间

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getBiaoti() { return biaoti; }
	public void setBiaoti(String biaoti) { this.biaoti = biaoti; }

	public String getNeirong() { return neirong; }
	public void setNeirong(String neirong) { this.neirong = neirong; }

	public String getShijian() { return shijian; }
	public void setShijian(String shijian) { this.shijian = shijian; }

	public int getZhiding() { return zhiding; }
	public void setZhiding(int zhiding) { this.zhiding = zhiding; }

	public String getGuoqishijian() { return guoqishijian; }
	public void setGuoqishijian(String guoqishijian) { this.guoqishijian = guoqishijian; }
}
