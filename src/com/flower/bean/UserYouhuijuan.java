package com.flower.bean;

//用户优惠券

public class UserYouhuijuan {

	private int id;//主键
	private int userid;//用户ID
	private int youhuijuanid;//优惠券ID
	private String mingcheng;//券名称
	private double jine;//抵扣金额
	private double menkan;//满减门槛
	private int status;//状态 0未使用 1已使用
	private String shijian;//领取时间

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public int getUserid() { return userid; }
	public void setUserid(int userid) { this.userid = userid; }

	public int getYouhuijuanid() { return youhuijuanid; }
	public void setYouhuijuanid(int youhuijuanid) { this.youhuijuanid = youhuijuanid; }

	public String getMingcheng() { return mingcheng; }
	public void setMingcheng(String mingcheng) { this.mingcheng = mingcheng; }

	public double getJine() { return jine; }
	public void setJine(double jine) { this.jine = jine; }

	public double getMenkan() { return menkan; }
	public void setMenkan(double menkan) { this.menkan = menkan; }

	public int getStatus() { return status; }
	public void setStatus(int status) { this.status = status; }

	public String getShijian() { return shijian; }
	public void setShijian(String shijian) { this.shijian = shijian; }
}
