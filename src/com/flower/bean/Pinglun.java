package com.flower.bean;

//订单评价

public class Pinglun {

	private int id;//主键
	private int dingdanid;//订单ID
	private int userid;//用户ID
	private int productid;//商品ID
	private String username;//用户名
	private String pname;//商品名
	private String content;//评价内容
	private int pinfen;//评分1-5
	private String shijian;//评价时间

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public int getDingdanid() { return dingdanid; }
	public void setDingdanid(int dingdanid) { this.dingdanid = dingdanid; }

	public int getUserid() { return userid; }
	public void setUserid(int userid) { this.userid = userid; }

	public int getProductid() { return productid; }
	public void setProductid(int productid) { this.productid = productid; }

	public String getUsername() { return username; }
	public void setUsername(String username) { this.username = username; }

	public String getPname() { return pname; }
	public void setPname(String pname) { this.pname = pname; }

	public String getContent() { return content; }
	public void setContent(String content) { this.content = content; }

	public int getPinfen() { return pinfen; }
	public void setPinfen(int pinfen) { this.pinfen = pinfen; }

	public String getShijian() { return shijian; }
	public void setShijian(String shijian) { this.shijian = shijian; }
}
