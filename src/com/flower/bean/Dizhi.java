package com.flower.bean;

//收货地址

public class Dizhi {

	private int id;//主键
	private int userid;//用户ID
	private String xingming;//收货人姓名
	private String dianhua;//手机
	private String dizhi;//收货地址
	private int moren;//是否默认 0否 1是

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public int getUserid() { return userid; }
	public void setUserid(int userid) { this.userid = userid; }

	public String getXingming() { return xingming; }
	public void setXingming(String xingming) { this.xingming = xingming; }

	public String getDianhua() { return dianhua; }
	public void setDianhua(String dianhua) { this.dianhua = dianhua; }

	public String getDizhi() { return dizhi; }
	public void setDizhi(String dizhi) { this.dizhi = dizhi; }

	public int getMoren() { return moren; }
	public void setMoren(int moren) { this.moren = moren; }
}
