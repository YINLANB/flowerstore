package com.flower.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.flower.bean.*;
import com.flower.dao.*;
import com.flower.util.DBConn;
import com.flower.util.PasswordUtil;
import com.flower.util.QueryParam;
import com.flower.util.Util;
import com.jspsmart.upload.SmartUpload;
import com.jspsmart.upload.SmartUploadException;


//后台servlet，用于处理后台的所有请求
public class ManageServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public void init(ServletConfig config) throws ServletException {
		super.init(config);
	}

	public void destroy() {
		super.destroy();
	}

	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		this.doPost(req, resp);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("utf-8");

		String path = request.getContextPath();
		String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + path + "/";
		response.setCharacterEncoding("utf-8");
		response.setContentType("text/html; charset=utf-8");
		PrintWriter writer = response.getWriter();
		String uri = request.getRequestURI();
		String[] s = uri.split("/");
		String method = s.length > 3 ? s[3] : "";

		String url = "";
		int pagenum = 1;
		int pagesize = 15;

		// 初始化DAO对象
		UserDao userDao = new UserDao();
		FenleiDao fenleiDao = new FenleiDao();
		ProductDao productDao = new ProductDao();
		GonggaoDao gonggaoDao = new GonggaoDao();
		DingdanDao dingdanDao = new DingdanDao();
		PinglunDao pinglunDao = new PinglunDao();
		YouhuijuanDao youhuijuanDao = new YouhuijuanDao();
		UserYouhuijuanDao userYouhuijuanDao = new UserYouhuijuanDao();
		LogDao logDao = new LogDao();
		DizhiDao dizhiDao = new DizhiDao();

		// ========== 管理员登录和退出不需要权限验证 ==========
		if ("login".equals(method)) {
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			User bean = userDao.selectBean(Arrays.asList(
					new QueryParam("username", "=", username),
					new QueryParam("password", "=", PasswordUtil.encrypt(password)),
					new QueryParam("role", "=", 1)
			));
			if (bean != null) {
				// 登录成功后重新生成Session，防止Session固定攻击
				HttpSession oldSession = request.getSession(false);
				if (oldSession != null) {
					oldSession.invalidate();
				}
				HttpSession session = request.getSession(true);
				session.setAttribute("manage", bean);
				writer.print("<script language='javascript'>alert('登录成功');window.location.href='" + basePath + "manage/index.jsp'; </script>");
			} else {
				writer.print("<script language='javascript'>alert('用户名或者密码错误');window.location.href='" + basePath + "manage/login.jsp';</script>");
			}
			return;
		}

		// ========== 以下操作需要管理员权限验证 ==========
		HttpSession session = request.getSession();
		User adminUser = (User) session.getAttribute("manage");
		if (adminUser == null) {
			writer.print("<script language='javascript'>alert('请先登录');window.location.href='" + basePath + "manage/login.jsp';</script>");
			return;
		}

		// 退出操作
		if ("loginout".equals(method)) {
			session.removeAttribute("manage");
			writer.print("<script language='javascript'>alert('退出成功');window.location.href='" + basePath + "manage/login.jsp';</script>");
		}

		// 跳转到修改密码页面
		else if ("passwordupdate".equals(method)) {
			request.setAttribute("biaoti", "修改密码");
			request.setAttribute("url", "manageServlet/passwordupdate2");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/passwordupdate.jsp");
			dispatcher.forward(request, response);
		}

		// 修改密码操作
		else if ("passwordupdate2".equals(method)) {
			String password1 = request.getParameter("password1");
			String password2 = request.getParameter("password2");
			User u = userDao.selectBean(Arrays.asList(
					new QueryParam("username", "=", adminUser.getUsername()),
					new QueryParam("password", "=", PasswordUtil.encrypt(password1))
			));
			if (u != null) {
				u.setPassword(PasswordUtil.encrypt(password2));
				userDao.updateBean(u);
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/passwordupdate'; </script>");
			} else {
				writer.print("<script language='javascript'>alert('操作失败，原密码错误！');window.location.href='" + basePath + "manageServlet/passwordupdate'; </script>");
			}
		}

		// ========== 分类管理 ==========
		else if ("fenleilist".equals(method)) {
			url = "manageServlet/fenleilist";
			String fname = request.getParameter("fname");
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (fname != null && !"".equals(fname)) {
				params.add(new QueryParam("fname", "like", "%" + fname + "%"));
				request.setAttribute("fname", fname);
			}
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<Fenlei>> map = fenleiDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<Fenlei> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "分类信息列表");
			request.setAttribute("url", "manageServlet/fenleilist");
			request.setAttribute("url2", "manageServlet/fenlei");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/fenlei/fenleilist.jsp");
			dispatcher.forward(request, response);
		}

		else if ("fenleiadd".equals(method)) {
			request.setAttribute("biaoti", "添加分类信息");
			request.setAttribute("url", "manageServlet/fenleiadd2");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/fenlei/fenleiadd.jsp");
			dispatcher.forward(request, response);
		}

		else if ("fenleiadd2".equals(method)) {
			String fname = request.getParameter("fname");
			Fenlei bean = new Fenlei();
			bean.setFname(fname);
			fenleiDao.insertBean(bean);
			logAction(request, "添加分类");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/fenleilist'; </script>");
		}

		else if ("fenleiupdate".equals(method)) {
			String id = request.getParameter("id");
			Fenlei bean = fenleiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			request.setAttribute("biaoti", "更新分类信息");
			request.setAttribute("url", "manageServlet/fenleiupdate2?id=" + bean.getId());
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/fenlei/fenleiupdate.jsp");
			dispatcher.forward(request, response);
		}

		else if ("fenleiupdate2".equals(method)) {
			String fname = request.getParameter("fname");
			String id = request.getParameter("id");
			Fenlei bean = fenleiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setFname(fname);
			fenleiDao.updateBean(bean);
			logAction(request, "更新分类");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/fenleilist'; </script>");
		}

		else if ("fenleidelete".equals(method)) {
			String id = request.getParameter("id");
			Fenlei bean = fenleiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			fenleiDao.deleteBean(bean);
			logAction(request, "删除分类");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/fenleilist'; </script>");
		}

		else if ("fenleiupdate3".equals(method)) {
			request.setAttribute("biaoti", "查看分类信息");
			String id = request.getParameter("id");
			Fenlei bean = fenleiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/fenlei/fenleiupdate3.jsp");
			dispatcher.forward(request, response);
		}

		// ========== 商品管理 ==========
		else if ("productlist".equals(method)) {
			url = "manageServlet/productlist";
			String fname = request.getParameter("fname");
			String pname = request.getParameter("pname");
			request.setAttribute("fenleilist", fenleiDao.getList(null));
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (fname != null && !"".equals(fname)) {
				params.add(new QueryParam("fname", "like", "%" + fname + "%"));
				request.setAttribute("fname", fname);
			}
			if (pname != null && !"".equals(pname)) {
				params.add(new QueryParam("pname", "like", "%" + pname + "%"));
				request.setAttribute("pname", pname);
			}
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<Product>> map = productDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<Product> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "商品信息列表");
			request.setAttribute("url", "manageServlet/productlist");
			request.setAttribute("url2", "manageServlet/product");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/product/productlist.jsp");
			dispatcher.forward(request, response);
		}

		else if ("productadd".equals(method)) {
			request.setAttribute("biaoti", "添加商品信息");
			request.setAttribute("url", "manageServlet/productadd2");
			request.setAttribute("fenleilist", fenleiDao.getList(null));
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/product/productadd.jsp");
			dispatcher.forward(request, response);
		}

		else if ("productadd2".equals(method)) {
			String fenleiid = request.getParameter("fenleiid");
			String jiage = request.getParameter("jiage");
			String miaoshu = request.getParameter("miaoshu");
			String pname = request.getParameter("pname");
			Fenlei fenlei = fenleiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(fenleiid, 0))));
			Product bean = new Product();
			bean.setCreatetime(Util.getTime());
			bean.setDianjishu(0);
			bean.setFenleiid(fenlei.getId() + "");
			bean.setFname(fenlei.getFname());
			bean.setJiage(Util.parseDouble(jiage, 0));
			bean.setMiaoshu(miaoshu);
			bean.setPname(pname);
			bean.setTuijian("未推荐");
			bean.setXiaoliang(0);
			productDao.insertBean(bean);
			logAction(request, "添加商品");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/productlist'; </script>");
		}

		else if ("productupdate".equals(method)) {
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("fenleilist", fenleiDao.getList(null));
			request.setAttribute("bean", bean);
			request.setAttribute("biaoti", "更新商品信息");
			request.setAttribute("url", "manageServlet/productupdate2?id=" + bean.getId());
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/product/productupdate.jsp");
			dispatcher.forward(request, response);
		}

		else if ("productupdate2".equals(method)) {
			String fenleiid = request.getParameter("fenleiid");
			String imgpath = request.getParameter("imgpath");
			String jiage = request.getParameter("jiage");
			String miaoshu = request.getParameter("miaoshu");
			String pname = request.getParameter("pname");
			Fenlei fenlei = fenleiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(fenleiid, 0))));
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setFenleiid(fenlei.getId() + "");
			bean.setFname(fenlei.getFname());
			bean.setImgpath(imgpath);
			bean.setJiage(Util.parseDouble(jiage, 0));
			bean.setMiaoshu(miaoshu);
			bean.setPname(pname);
			productDao.updateBean(bean);
			logAction(request, "更新商品");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/productlist'; </script>");
		}

		else if ("productupdate5".equals(method)) {
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			request.setAttribute("biaoti", "上传商品图片");
			request.setAttribute("url", "manageServlet/productupdate6?id=" + bean.getId());
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/product/productupdate5.jsp");
			dispatcher.forward(request, response);
		}

		else if ("productupdate6".equals(method)) {
			SmartUpload su = new SmartUpload();
			su.initialize(this.getServletConfig(), request, response);
			su.setMaxFileSize(1500000 * 8);
			su.setAllowedFilesList("jpg,gif,bmp,JPG,GIF,BMP");
			String imgpath = "";
			try {
				su.upload();
				com.jspsmart.upload.File file = su.getFiles().getFile(0);
				if (!file.isMissing()) {
					java.text.SimpleDateFormat dateFormatter = new java.text.SimpleDateFormat("yyyyMMddHHmmss");
					String sNowTime = dateFormatter.format(new java.util.Date());
					imgpath = sNowTime + "." + file.getFileExt();
					file.saveAs("/uploadfile/" + imgpath);
				}
			} catch (SmartUploadException e) {
				e.printStackTrace();
			}
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setImgpath(imgpath);
			productDao.updateBean(bean);
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/productlist'; </script>");
		}

		// 删除商品
		else if ("productdelete".equals(method)) {
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			productDao.deleteBean(bean);
			logAction(request, "删除商品");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/productlist'; </script>");
		}

		// 推荐商品（原productdelete2，方法名已修正）
		else if ("productrecommend".equals(method)) {
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setTuijian("已推荐");
			productDao.updateBean(bean);
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/productlist'; </script>");
		}

		// 取消推荐商品（原productdelete3，方法名已修正）
		else if ("productunrecommend".equals(method)) {
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setTuijian("未推荐");
			productDao.updateBean(bean);
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/productlist'; </script>");
		}

		else if ("productupdate3".equals(method)) {
			request.setAttribute("biaoti", "查看商品信息");
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/product/productupdate3.jsp");
			dispatcher.forward(request, response);
		}

		// ========== 公告管理 ==========
		else if ("gonggaolist".equals(method)) {
			url = "manageServlet/gonggaolist";
			String biaotibiaoti = request.getParameter("biaotibiaoti");
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (biaotibiaoti != null && !"".equals(biaotibiaoti)) {
				params.add(new QueryParam("biaoti", "like", "%" + biaotibiaoti + "%"));
				request.setAttribute("biaoti", biaotibiaoti);
			}
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<Gonggao>> map = gonggaoDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<Gonggao> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "公告信息列表");
			request.setAttribute("url", "manageServlet/gonggaolist");
			request.setAttribute("url2", "manageServlet/gonggao");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/gonggao/gonggaolist.jsp");
			dispatcher.forward(request, response);
		}

		else if ("gonggaoadd".equals(method)) {
			request.setAttribute("biaoti", "添加公告信息");
			request.setAttribute("url", "manageServlet/gonggaoadd2");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/gonggao/gonggaoadd.jsp");
			dispatcher.forward(request, response);
		}

		else if ("gonggaoadd2".equals(method)) {
			String biaoti = request.getParameter("biaoti");
			String neirong = request.getParameter("neirong");
			Gonggao bean = new Gonggao();
			bean.setBiaoti(biaoti);
			bean.setNeirong(neirong);
			bean.setShijian(Util.getTime());
			gonggaoDao.insertBean(bean);
			logAction(request, "添加公告");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/gonggaolist'; </script>");
		}

		else if ("gonggaoupdate".equals(method)) {
			String id = request.getParameter("id");
			Gonggao bean = gonggaoDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			request.setAttribute("biaoti", "更新公告信息");
			request.setAttribute("url", "manageServlet/gonggaoupdate2?id=" + bean.getId());
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/gonggao/gonggaoupdate.jsp");
			dispatcher.forward(request, response);
		}

		else if ("gonggaoupdate2".equals(method)) {
			String biaoti = request.getParameter("biaoti");
			String neirong = request.getParameter("neirong");
			String id = request.getParameter("id");
			Gonggao bean = gonggaoDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setBiaoti(biaoti);
			bean.setNeirong(neirong);
			gonggaoDao.updateBean(bean);
			logAction(request, "更新公告");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/gonggaolist'; </script>");
		}

		else if ("gonggaodelete".equals(method)) {
			String id = request.getParameter("id");
			Gonggao bean = gonggaoDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			gonggaoDao.deleteBean(bean);
			logAction(request, "删除公告");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/gonggaolist'; </script>");
		}

		else if ("gonggaoupdate3".equals(method)) {
			request.setAttribute("biaoti", "查看公告信息");
			String id = request.getParameter("id");
			Gonggao bean = gonggaoDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/gonggao/gonggaoupdate3.jsp");
			dispatcher.forward(request, response);
		}

		// ========== 订单管理 ==========
		else if ("dingdanlist".equals(method)) {
			url = "manageServlet/dingdanlist";
			String status = request.getParameter("status");
			String orderid = request.getParameter("orderid");
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (orderid != null && !"".equals(orderid)) {
				params.add(new QueryParam("orderid", "like", "%" + orderid + "%"));
				request.setAttribute("orderid", orderid);
			}
			if (status != null && !"".equals(status)) {
				params.add(new QueryParam("status", "like", "%" + status + "%"));
				request.setAttribute("status", status);
			}
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<Dingdan>> map = dingdanDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<Dingdan> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "订单信息列表");
			request.setAttribute("url", "manageServlet/dingdanlist");
			request.setAttribute("url2", "manageServlet/dingdan");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/dingdan/dingdanlist.jsp");
			dispatcher.forward(request, response);
		}

		// 处理订单（原dingdandelete，方法名已修正为dingdanprocess）
		else if ("dingdanprocess".equals(method)) {
			String id = request.getParameter("id");
			Dingdan bean = dingdanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setStatus("已处理");
			dingdanDao.updateBean(bean);
			logAction(request, "处理订单");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/dingdanlist'; </script>");
		}

		else if ("dingdanupdate3".equals(method)) {
			request.setAttribute("biaoti", "查看订单信息");
			String id = request.getParameter("id");
			Dingdan bean = dingdanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/dingdan/dingdanupdate3.jsp");
			dispatcher.forward(request, response);
		}

		// ========== 用户管理 ==========
		else if ("userlist".equals(method)) {
			url = "manageServlet/userlist";
			String username = request.getParameter("username");
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (username != null && !"".equals(username)) {
				params.add(new QueryParam("username", "like", "%" + username + "%"));
				request.setAttribute("username", username);
			}
			params.add(new QueryParam("role", "=", 0));
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<User>> map = userDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<User> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "用户信息列表");
			request.setAttribute("url", "manageServlet/userlist");
			request.setAttribute("url2", "manageServlet/user");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/user/userlist.jsp");
			dispatcher.forward(request, response);
		}

		else if ("userdelete".equals(method)) {
			String id = request.getParameter("id");
			User bean = userDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			userDao.deleteBean(bean);
			logAction(request, "删除用户");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/userlist'; </script>");
		}

		// ========== 订单取消 ==========
		else if ("dingdancancel".equals(method)) {
			try {
				String id = request.getParameter("id");
				Dingdan bean = dingdanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
				bean.setStatus("已取消");
				dingdanDao.updateBean(bean);
				// 恢复商品库存
				String xiangqing = bean.getXiangqing();
				if (xiangqing != null && !"".equals(xiangqing)) {
					String[] items = xiangqing.split(";");
					for (String item : items) {
						String[] parts = item.split(",");
						if (parts.length >= 2) {
							int productId = Util.parseInt(parts[0].trim(), 0);
							int quantity = Util.parseInt(parts[1].trim(), 0);
							if (productId > 0 && quantity > 0) {
								Product p = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", productId)));
								if (p != null) {
									p.setKucun(p.getKucun() + quantity);
									productDao.updateBean(p);
								}
							}
						}
					}
				}
				logAction(request, "取消订单");
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/dingdanlist'; </script>");
			} catch (Exception e) {
				e.printStackTrace();
				writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "manageServlet/dingdanlist'; </script>");
			}
		}

		// ========== 批量删除商品 ==========
		else if ("productbatchdelete".equals(method)) {
			try {
				String[] ids = request.getParameterValues("ids");
				if (ids != null) {
					for (String id : ids) {
						Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
						if (bean != null) {
							productDao.deleteBean(bean);
						}
					}
				}
				logAction(request, "批量删除商品");
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/productlist'; </script>");
			} catch (Exception e) {
				e.printStackTrace();
				writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "manageServlet/productlist'; </script>");
			}
		}

		// ========== 批量删除订单 ==========
		else if ("dingdanbatchdelete".equals(method)) {
			try {
				String[] ids = request.getParameterValues("ids");
				if (ids != null) {
					for (String id : ids) {
						Dingdan bean = dingdanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
						if (bean != null) {
							dingdanDao.deleteBean(bean);
						}
					}
				}
				logAction(request, "批量删除订单");
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/dingdanlist'; </script>");
			} catch (Exception e) {
				e.printStackTrace();
				writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "manageServlet/dingdanlist'; </script>");
			}
		}

		// ========== 批量删除用户 ==========
		else if ("userbatchdelete".equals(method)) {
			try {
				String[] ids = request.getParameterValues("ids");
				if (ids != null) {
					for (String id : ids) {
						User bean = userDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
						if (bean != null) {
							userDao.deleteBean(bean);
						}
					}
				}
				logAction(request, "批量删除用户");
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/userlist'; </script>");
			} catch (Exception e) {
				e.printStackTrace();
				writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "manageServlet/userlist'; </script>");
			}
		}

		// ========== 评论管理 ==========
		else if ("pinglunlist".equals(method)) {
			url = "manageServlet/pinglunlist";
			String username = request.getParameter("username");
			String pname = request.getParameter("pname");
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (username != null && !"".equals(username)) {
				params.add(new QueryParam("username", "like", "%" + username + "%"));
				request.setAttribute("username", username);
			}
			if (pname != null && !"".equals(pname)) {
				params.add(new QueryParam("pname", "like", "%" + pname + "%"));
				request.setAttribute("pname", pname);
			}
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<Pinglun>> map = pinglunDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<Pinglun> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "评论信息列表");
			request.setAttribute("url", "manageServlet/pinglunlist");
			request.setAttribute("url2", "manageServlet/pinglun");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/pinglun/pinglunlist.jsp");
			dispatcher.forward(request, response);
		}

		else if ("pinglundelete".equals(method)) {
			String id = request.getParameter("id");
			Pinglun bean = pinglunDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			pinglunDao.deleteBean(bean);
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/pinglunlist'; </script>");
		}

		// ========== 优惠券管理 ==========
		else if ("youhuijuanlist".equals(method)) {
			url = "manageServlet/youhuijuanlist";
			String mingcheng = request.getParameter("mingcheng");
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (mingcheng != null && !"".equals(mingcheng)) {
				params.add(new QueryParam("mingcheng", "like", "%" + mingcheng + "%"));
				request.setAttribute("mingcheng", mingcheng);
			}
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<Youhuijuan>> map = youhuijuanDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<Youhuijuan> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "优惠券信息列表");
			request.setAttribute("url", "manageServlet/youhuijuanlist");
			request.setAttribute("url2", "manageServlet/youhuijuan");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/youhuijuan/youhuijuanlist.jsp");
			dispatcher.forward(request, response);
		}

		else if ("youhuijuanadd".equals(method)) {
			request.setAttribute("biaoti", "添加优惠券");
			request.setAttribute("url", "manageServlet/youhuijuanadd2");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/youhuijuan/youhuijuanadd.jsp");
			dispatcher.forward(request, response);
		}

		else if ("youhuijuanadd2".equals(method)) {
			String mingcheng = request.getParameter("mingcheng");
			String jine = request.getParameter("jine");
			String menkan = request.getParameter("menkan");
			String shuliang = request.getParameter("shuliang");
			Youhuijuan bean = new Youhuijuan();
			bean.setMingcheng(mingcheng);
			bean.setJine(Util.parseDouble(jine, 0));
			bean.setMenkan(Util.parseDouble(menkan, 0));
			bean.setShuliang(Util.parseInt(shuliang, 0));
			bean.setStatus(0);
			bean.setShijian(Util.getTime());
			youhuijuanDao.insertBean(bean);
			logAction(request, "添加优惠券");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/youhuijuanlist'; </script>");
		}

		else if ("youhuijuanupdate".equals(method)) {
			String id = request.getParameter("id");
			Youhuijuan bean = youhuijuanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			request.setAttribute("biaoti", "更新优惠券");
			request.setAttribute("url", "manageServlet/youhuijuanupdate2?id=" + bean.getId());
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/youhuijuan/youhuijuanupdate.jsp");
			dispatcher.forward(request, response);
		}

		else if ("youhuijuanupdate2".equals(method)) {
			String mingcheng = request.getParameter("mingcheng");
			String jine = request.getParameter("jine");
			String menkan = request.getParameter("menkan");
			String shuliang = request.getParameter("shuliang");
			String status = request.getParameter("status");
			String id = request.getParameter("id");
			Youhuijuan bean = youhuijuanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setMingcheng(mingcheng);
			bean.setJine(Util.parseDouble(jine, 0));
			bean.setMenkan(Util.parseDouble(menkan, 0));
			bean.setShuliang(Util.parseInt(shuliang, 0));
			bean.setStatus(Util.parseInt(status, 0));
			youhuijuanDao.updateBean(bean);
			logAction(request, "更新优惠券");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/youhuijuanlist'; </script>");
		}

		else if ("youhuijuandelete".equals(method)) {
			String id = request.getParameter("id");
			Youhuijuan bean = youhuijuanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			youhuijuanDao.deleteBean(bean);
			logAction(request, "删除优惠券");
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/youhuijuanlist'; </script>");
		}

		// ========== 发放优惠券 ==========
		else if ("youhuijuanfa".equals(method)) {
			try {
				String youhuijuanid = request.getParameter("youhuijuanid");
				Youhuijuan yhj = youhuijuanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(youhuijuanid, 0))));
				String[] userids = request.getParameterValues("userids");
				if (yhj != null && userids != null) {
					for (String userid : userids) {
						UserYouhuijuan uyhj = new UserYouhuijuan();
						uyhj.setUserid(Util.parseInt(userid, 0));
						uyhj.setYouhuijuanid(yhj.getId());
						uyhj.setMingcheng(yhj.getMingcheng());
						uyhj.setJine(yhj.getJine());
						uyhj.setMenkan(yhj.getMenkan());
						uyhj.setStatus(0);
						uyhj.setShijian(Util.getTime());
						userYouhuijuanDao.insertBean(uyhj);
					}
				}
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/youhuijuanlist'; </script>");
			} catch (Exception e) {
				e.printStackTrace();
				writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "manageServlet/youhuijuanlist'; </script>");
			}
		}

		// ========== 公告置顶 ==========
		else if ("gonggaozhiding".equals(method)) {
			String id = request.getParameter("id");
			Gonggao bean = gonggaoDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			if (bean.getZhiding() == 0) {
				bean.setZhiding(1);
			} else {
				bean.setZhiding(0);
			}
			gonggaoDao.updateBean(bean);
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/gonggaolist'; </script>");
		}

		// ========== 操作日志 ==========
		else if ("loglist".equals(method)) {
			url = "manageServlet/loglist";
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<Log>> map = logDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<Log> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "操作日志列表");
			request.setAttribute("url", "manageServlet/loglist");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/log/loglist.jsp");
			dispatcher.forward(request, response);
		}

		// ========== 统计信息 ==========
		else if ("tongji".equals(method)) {
			try {
				String today = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
				String todayPrefix = today + "%";
				Connection conn = null;
				PreparedStatement ps = null;
				ResultSet rs = null;

				int todayOrderCount = 0;
				double todaySales = 0;
				int totalUsers = 0;
				int totalProducts = 0;

				try {
					conn = DBConn.getConn();

					// 今日订单数
					ps = conn.prepareStatement("SELECT count(*) FROM t_Dingdan WHERE shijian LIKE ?");
					ps.setString(1, todayPrefix);
					rs = ps.executeQuery();
					if (rs.next()) {
						todayOrderCount = rs.getInt(1);
					}
					rs.close();
					ps.close();

					// 今日销售额
					ps = conn.prepareStatement("SELECT IFNULL(SUM(zongjia),0) FROM t_Dingdan WHERE shijian LIKE ?");
					ps.setString(1, todayPrefix);
					rs = ps.executeQuery();
					if (rs.next()) {
						todaySales = rs.getDouble(1);
					}
					rs.close();
					ps.close();

					// 用户总数
					ps = conn.prepareStatement("SELECT count(*) FROM t_User WHERE role=0");
					rs = ps.executeQuery();
					if (rs.next()) {
						totalUsers = rs.getInt(1);
					}
					rs.close();
					ps.close();

					// 商品总数
					ps = conn.prepareStatement("SELECT count(*) FROM t_Product");
					rs = ps.executeQuery();
					if (rs.next()) {
						totalProducts = rs.getInt(1);
					}
					rs.close();
					ps.close();
				} finally {
					DBConn.close(conn, ps, rs);
				}

				request.setAttribute("todayOrderCount", todayOrderCount);
				request.setAttribute("todaySales", todaySales);
				request.setAttribute("totalUsers", totalUsers);
				request.setAttribute("totalProducts", totalProducts);
				request.setAttribute("biaoti", "统计信息");
				RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/index.jsp");
				dispatcher.forward(request, response);
			} catch (Exception e) {
				e.printStackTrace();
				writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "manage/index.jsp'; </script>");
			}
		}

		// ========== 地址管理 ==========
		else if ("dizhilist".equals(method)) {
			url = "manageServlet/dizhilist";
			List<QueryParam> params = new ArrayList<QueryParam>();
			if (request.getParameter("pagenum") != null) {
				pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
			}
			Map<String, List<Dizhi>> map = dizhiDao.getList(pagenum, pagesize, url, params);
			String pagerinfo = map.keySet().iterator().next();
			List<Dizhi> list = map.get(pagerinfo);
			request.setAttribute("pagerinfo", pagerinfo);
			request.setAttribute("list", list);
			request.setAttribute("biaoti", "地址信息列表");
			request.setAttribute("url", "manageServlet/dizhilist");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/manage/dizhi/dizhilist.jsp");
			dispatcher.forward(request, response);
		}

		else if ("dizhidelete".equals(method)) {
			String id = request.getParameter("id");
			Dizhi bean = dizhiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			dizhiDao.deleteBean(bean);
			writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "manageServlet/dizhilist'; </script>");
		}
	}

	private void logAction(HttpServletRequest request, String action) {
		try {
			HttpSession session = request.getSession();
			User admin = (User) session.getAttribute("manage");
			LogDao logDao = new LogDao();
			Log log = new Log();
			log.setUserid(admin.getId());
			log.setUsername(admin.getUsername());
			log.setAction(action);
			log.setIp(request.getRemoteAddr());
			log.setShijian(Util.getTime());
			logDao.insertBean(log);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
