package com.flower.bean;

//通知

public class Tongzhi {

	private int id;//主键
	private int userid;//用户ID
	private String title;//标题
	private String content;//内容
	private int status;//状态 0未读 1已读
	private String shijian;//创建时间

	public int getId() { return id; }
	public void setId(int id) { this.id = id; }

	public int getUserid() { return userid; }
	public void setUserid(int userid) { this.userid = userid; }

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }

	public String getContent() { return content; }
	public void setContent(String content) { this.content = content; }

	public int getStatus() { return status; }
	public void setStatus(int status) { this.status = status; }

	public String getShijian() { return shijian; }
	public void setShijian(String shijian) { this.shijian = shijian; }
}
