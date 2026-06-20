package com.flower.bean;

//商品收藏

public class Shoucang {

	private int id;//主键
	private int userid;//用户ID
	private int productid;//商品ID
	private String pname;//商品名
	private String shijian;//收藏时间

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public int getUserid() { return userid; }
	public void setUserid(int userid) { this.userid = userid; }

	public int getProductid() { return productid; }
	public void setProductid(int productid) { this.productid = productid; }

	public String getPname() { return pname; }
	public void setPname(String pname) { this.pname = pname; }

	public String getShijian() { return shijian; }
	public void setShijian(String shijian) { this.shijian = shijian; }
}
