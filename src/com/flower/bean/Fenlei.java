package com.flower.bean;

//分类

public class Fenlei {

	private int id;//主键
	private String fname;//分类名称
	private int parentid;//父分类ID，0表示顶级分类

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public String getFname() { return fname; }
	public void setFname(String fname) { this.fname = fname; }

	public int getParentid() { return parentid; }
	public void setParentid(int parentid) { this.parentid = parentid; }
}
