package com.flower.bean;

//优惠券

public class Youhuijuan {

	private int id;//主键
	private String mingcheng;//券名称
	private double jine;//抵扣金额
	private double menkan;//满减门槛
	private int shuliang;//发放数量
	private int status;//状态 0有效 1已失效
	private String shijian;//创建时间

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getMingcheng() { return mingcheng; }
	public void setMingcheng(String mingcheng) { this.mingcheng = mingcheng; }

	public double getJine() { return jine; }
	public void setJine(double jine) { this.jine = jine; }

	public double getMenkan() { return menkan; }
	public void setMenkan(double menkan) { this.menkan = menkan; }

	public int getShuliang() { return shuliang; }
	public void setShuliang(int shuliang) { this.shuliang = shuliang; }

	public int getStatus() { return status; }
	public void setStatus(int status) { this.status = status; }

	public String getShijian() { return shijian; }
	public void setShijian(String shijian) { this.shijian = shijian; }
}
