package com.flower.servlet;

import java.io.IOException;
import java.io.PrintWriter;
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

import com.flower.bean.Dingdan;
import com.flower.bean.Dizhi;
import com.flower.bean.Gonggao;
import com.flower.bean.Gouwuche;
import com.flower.bean.Liulan;
import com.flower.bean.Pinglun;
import com.flower.bean.Product;
import com.flower.bean.Shoucang;
import com.flower.bean.Tongzhi;
import com.flower.bean.User;
import com.flower.bean.UserYouhuijuan;
import com.flower.bean.Youhuijuan;
import com.flower.dao.DingdanDao;
import com.flower.dao.DizhiDao;
import com.flower.dao.GonggaoDao;
import com.flower.dao.GouwucheDao;
import com.flower.dao.LiulanDao;
import com.flower.dao.PinglunDao;
import com.flower.dao.ProductDao;
import com.flower.dao.ShoucangDao;
import com.flower.dao.TongzhiDao;
import com.flower.dao.UserDao;
import com.flower.dao.UserYouhuijuanDao;
import com.flower.dao.YouhuijuanDao;
import com.flower.util.PasswordUtil;
import com.flower.util.QueryParam;
import com.flower.util.Util;
import com.jspsmart.upload.SmartUpload;
import com.jspsmart.upload.SmartUploadException;


//前台servlet，用于处理前台的所有请求
public class IndexServlet extends HttpServlet {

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
		ProductDao productDao = new ProductDao();
		GonggaoDao gonggaoDao = new GonggaoDao();
		GouwucheDao gouwucheDao = new GouwucheDao();
		DingdanDao dingdanDao = new DingdanDao();
		ShoucangDao shoucangDao = new ShoucangDao();
		PinglunDao pinglunDao = new PinglunDao();
		YouhuijuanDao youhuijuanDao = new YouhuijuanDao();
		UserYouhuijuanDao userYouhuijuanDao = new UserYouhuijuanDao();
		DizhiDao dizhiDao = new DizhiDao();
		LiulanDao liulanDao = new LiulanDao();
		TongzhiDao tongzhiDao = new TongzhiDao();

		// ========== 不需要登录的操作 ==========
		if ("register".equals(method)) {
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			String xingming = request.getParameter("xingming");
			String dianhua = request.getParameter("dianhua");
			String dizhi = request.getParameter("dizhi");
			User bean = userDao.selectBean(Collections.singletonList(new QueryParam("username", "=", username)));
			if (bean == null) {
				bean = new User();
				bean.setDianhua(dianhua);
				bean.setDizhi(dizhi);
				bean.setPassword(PasswordUtil.encrypt(password));
				bean.setRole(0);
				bean.setUsername(username);
				bean.setXingming(xingming);
				userDao.insertBean(bean);
				writer.print("<script language='javascript'>alert('注册成功，请妥善保管您的账户');window.location.href='" + basePath + "login.jsp'; </script>");
			} else {
				writer.print("<script language='javascript'>alert('用户名已存在，请更换用户名');window.location.href='" + basePath + "register.jsp';</script>");
			}
		}

		else if ("login".equals(method)) {
			String username = request.getParameter("username");
			String password = request.getParameter("password");
			User bean = userDao.selectBean(Arrays.asList(
					new QueryParam("username", "=", username),
					new QueryParam("password", "=", PasswordUtil.encrypt(password)),
					new QueryParam("role", "=", 0)
			));
			if (bean != null) {
				// 登录成功后重新生成Session，防止Session固定攻击
				HttpSession oldSession = request.getSession(false);
				if (oldSession != null) {
					oldSession.invalidate();
				}
				HttpSession session = request.getSession(true);
				session.setAttribute("user", bean);
				writer.print("<script language='javascript'>alert('登录成功');window.location.href='" + basePath + ".'; </script>");
			} else {
				writer.print("<script language='javascript'>alert('用户名或者密码错误');window.location.href='" + basePath + "login.jsp';</script>");
			}
		}

		else if ("loginout".equals(method)) {
			HttpSession session = request.getSession();
			session.removeAttribute("user");
			writer.print("<script language='javascript'>alert('退出成功');window.location.href='" + basePath + ".';</script>");
		}

		// 查看商品详情（不需要登录）
		else if ("productupdate".equals(method)) {
			String id = request.getParameter("id");
			Product bean = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			bean.setDianjishu(bean.getDianjishu() + 1);
			productDao.updateBean(bean);
			// 记录浏览历史（如果用户已登录）
			try {
				HttpSession tmpSession = request.getSession(false);
				if (tmpSession != null) {
					User loginUser = (User) tmpSession.getAttribute("user");
					if (loginUser != null) {
						Liulan liulan = new Liulan();
						liulan.setUserid(loginUser.getId());
						liulan.setProductid(bean.getId());
						liulan.setPname(bean.getPname());
						liulan.setShijian(Util.getTime());
						liulanDao.insertBean(liulan);
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
			request.setAttribute("bean", bean);
			RequestDispatcher dispatcher = request.getRequestDispatcher("/product.jsp");
			dispatcher.forward(request, response);
		}

		// 查看公告（不需要登录）
		else if ("gonggaoupdate".equals(method)) {
			String id = request.getParameter("id");
			Gonggao bean = gonggaoDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
			request.setAttribute("bean", bean);
			RequestDispatcher dispatcher = request.getRequestDispatcher("/gonggao.jsp");
			dispatcher.forward(request, response);
		}

		// 密码找回页面（不需要登录）
		else if ("passwordfind".equals(method)) {
			RequestDispatcher dispatcher = request.getRequestDispatcher("/passwordfind.jsp");
			dispatcher.forward(request, response);
		}

		// 密码找回处理（不需要登录）
		else if ("passwordfind2".equals(method)) {
			String username = request.getParameter("username");
			String dianhua = request.getParameter("dianhua");
			User bean = userDao.selectBean(Arrays.asList(
					new QueryParam("username", "=", username),
					new QueryParam("dianhua", "=", dianhua)
			));
			if (bean != null) {
				String newPassword = request.getParameter("password");
				bean.setPassword(PasswordUtil.encrypt(newPassword));
				userDao.updateBean(bean);
				writer.print("<script language='javascript'>alert('密码重置成功，请使用新密码登录');window.location.href='" + basePath + "login.jsp'; </script>");
			} else {
				writer.print("<script language='javascript'>alert('用户名和电话不匹配，找回失败');window.location.href='" + basePath + "indexServlet/passwordfind'; </script>");
			}
		}

		// 领取优惠券（不需要登录校验，但需要登录）
		else if ("youhuijuanling".equals(method)) {
			HttpSession tmpSession = request.getSession(false);
			if (tmpSession == null || tmpSession.getAttribute("user") == null) {
				writer.print("<script language='javascript'>alert('请先登录');window.location.href='" + basePath + "login.jsp';</script>");
				return;
			}
			User tmpUser = (User) tmpSession.getAttribute("user");
			String youhuijuanid = request.getParameter("youhuijuanid");
			Youhuijuan youhuijuan = youhuijuanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(youhuijuanid, 0))));
			if (youhuijuan == null || youhuijuan.getShuliang() <= 0) {
				writer.print("<script language='javascript'>alert('优惠券已领完');window.location.href='" + basePath + ".'; </script>");
				return;
			}
			UserYouhuijuan existing = userYouhuijuanDao.selectBean(Arrays.asList(
					new QueryParam("userid", "=", tmpUser.getId()),
					new QueryParam("youhuijuanid", "=", youhuijuan.getId())
			));
			if (existing != null) {
				writer.print("<script language='javascript'>alert('您已领取过该优惠券');window.location.href='" + basePath + ".'; </script>");
				return;
			}
			UserYouhuijuan uyj = new UserYouhuijuan();
			uyj.setUserid(tmpUser.getId());
			uyj.setYouhuijuanid(youhuijuan.getId());
			uyj.setMingcheng(youhuijuan.getMingcheng());
			uyj.setJine(youhuijuan.getJine());
			uyj.setMenkan(youhuijuan.getMenkan());
			uyj.setStatus(0);
			uyj.setShijian(Util.getTime());
			userYouhuijuanDao.insertBean(uyj);
			youhuijuan.setShuliang(youhuijuan.getShuliang() - 1);
			youhuijuanDao.updateBean(youhuijuan);
			writer.print("<script language='javascript'>alert('领取成功');window.location.href='" + basePath + ".'; </script>");
		}

		// ========== 以下操作需要用户登录 ==========
		else {
			HttpSession session = request.getSession();
			User user = (User) session.getAttribute("user");
			if (user == null) {
				writer.print("<script language='javascript'>alert('请先登录');window.location.href='" + basePath + "login.jsp';</script>");
				return;
			}

			// 修改密码操作
			if ("passwordupdate2".equals(method)) {
				String password1 = request.getParameter("password1");
				String password2 = request.getParameter("password2");
				User u = userDao.selectBean(Arrays.asList(
						new QueryParam("username", "=", user.getUsername()),
						new QueryParam("password", "=", PasswordUtil.encrypt(password1))
				));
				if (u != null) {
					u.setPassword(PasswordUtil.encrypt(password2));
					userDao.updateBean(u);
					writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "passwordupdate.jsp'; </script>");
				} else {
					writer.print("<script language='javascript'>alert('操作失败，原密码错误！');window.location.href='" + basePath + "passwordupdate.jsp'; </script>");
				}
			}

			// 跳转到修改个人信息页面
			else if ("userupdate".equals(method)) {
				User bean = userDao.selectBean(Collections.singletonList(new QueryParam("id", "=", user.getId())));
				request.setAttribute("bean", bean);
				request.setAttribute("url", "indexServlet/userupdate2?id=" + bean.getId());
				RequestDispatcher dispatcher = request.getRequestDispatcher("/userupdate.jsp");
				dispatcher.forward(request, response);
			}

			// 修改个人信息操作
			else if ("userupdate2".equals(method)) {
				String xingming = request.getParameter("xingming");
				String dianhua = request.getParameter("dianhua");
				String dizhi = request.getParameter("dizhi");
				String id = request.getParameter("id");
				User bean = userDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
				bean.setXingming(xingming);
				bean.setDianhua(dianhua);
				bean.setDizhi(dizhi);
				userDao.updateBean(bean);
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "indexServlet/userupdate'; </script>");
			}

			// 添加商品到购物车操作
			else if ("gouwucheadd2".equals(method)) {
				Product pro = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(request.getParameter("pid"), 0))));
				Gouwuche bean = gouwucheDao.selectBean(Arrays.asList(
						new QueryParam("userid", "=", user.getId()),
						new QueryParam("pid", "=", pro.getId())
				));
				if (bean != null) {
					writer.print("<script language='javascript'>alert('该商品已经添加到购物车，请勿重复添加');window.location.href='" + basePath + "indexServlet/gouwuchelist';</script>");
					return;
				}
				bean = new Gouwuche();
				bean.setJiage(pro.getJiage());
				bean.setPid(pro.getId());
				bean.setPname(pro.getPname());
				bean.setShuliang(1);
				bean.setUserid(user.getId());
				gouwucheDao.insertBean(bean);
				writer.print("<script language='javascript'>alert('添加成功');window.location.href='" + basePath + "indexServlet/gouwuchelist';</script>");
			}

			// 我的购物车列表
			else if ("gouwuchelist".equals(method)) {
				url = "indexServlet/gouwuchelist";
				List<QueryParam> params = new ArrayList<QueryParam>();
				params.add(new QueryParam("userid", "=", user.getId()));
				if (request.getParameter("pagenum") != null) {
					pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
				}
				Map<String, List<Gouwuche>> map = gouwucheDao.getList(1, 999, url, params);
				String pagerinfo = map.keySet().iterator().next();
				List<Gouwuche> list = map.get(pagerinfo);
				request.setAttribute("pagerinfo", pagerinfo);
				request.setAttribute("list", list);
				double zongjia = 0;
				for (Gouwuche g : list) {
					zongjia = zongjia + (g.getJiage() * g.getShuliang());
				}
				request.setAttribute("zongjia", zongjia);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/gouwuchelist.jsp");
				dispatcher.forward(request, response);
			}

			// 修改购物商品数量操作
			else if ("gouwucheupdate2".equals(method)) {
				String id = request.getParameter("id");
				String number = request.getParameter("number");
				Gouwuche bean = gouwucheDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
				bean.setShuliang(Util.parseInt(number, 1));
				gouwucheDao.updateBean(bean);
				writer.print("<script language='javascript'>alert('变更成功');window.location.href='" + basePath + "indexServlet/gouwuchelist';</script>");
			}

			// 删除购买的商品操作
			else if ("gouwuchedelete".equals(method)) {
				String id = request.getParameter("id");
				Gouwuche bean = gouwucheDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
				gouwucheDao.deleteBean(bean);
				writer.print("<script language='javascript'>alert('删除成功');window.location.href='" + basePath + "indexServlet/gouwuchelist';</script>");
			}

			// 跳转到生成订单页面
			else if ("dingdanadd".equals(method)) {
				User bean = userDao.selectBean(Collections.singletonList(new QueryParam("id", "=", user.getId())));
				request.setAttribute("bean", bean);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/dingdanadd.jsp");
				dispatcher.forward(request, response);
			}

			// 生成订单操作（增加了库存检查和优惠券抵扣）
			else if ("dingdanadd2".equals(method)) {
				String userid = request.getParameter("userid");
				String xingming = request.getParameter("xingming");
				String dianhua = request.getParameter("dianhua");
				String dizhi = request.getParameter("dizhi");
				String beizhu = request.getParameter("beizhu");
				String youhuijuanidStr = request.getParameter("youhuijuanid");

				List<QueryParam> params = new ArrayList<QueryParam>();
				params.add(new QueryParam("userid", "=", user.getId()));
				Map<String, List<Gouwuche>> map = gouwucheDao.getList(1, 999, url, params);
				String pagerinfo = map.keySet().iterator().next();
				List<Gouwuche> list = map.get(pagerinfo);

				// 检查库存
				boolean stockOk = true;
				for (Gouwuche g : list) {
					Product p = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", g.getPid())));
					if (p.getKucun() < g.getShuliang()) {
						stockOk = false;
						break;
					}
				}
				if (!stockOk) {
					writer.print("<script language='javascript'>alert('商品库存不足，请修改购买数量');window.location.href='" + basePath + "indexServlet/gouwuchelist'; </script>");
					return;
				}

				Dingdan bean = new Dingdan();
				bean.setBeizhu(beizhu);
				bean.setDianhua(dianhua);
				bean.setDizhi(dizhi);
				bean.setOrderid(Util.getTime2());
				bean.setShijian(Util.getTime());
				bean.setStatus("未处理");
				bean.setUserid(Util.parseInt(userid, 0));
				bean.setXingming(xingming);

				StringBuilder sbsb = new StringBuilder();
				double zongjia = 0;
				for (Gouwuche g : list) {
					sbsb.append("商品ID：").append(g.getPid())
							.append(",商品名：").append(g.getPname())
							.append(",单价:").append(g.getJiage())
							.append(",购买数量：").append(g.getShuliang())
							.append(",小计：").append(g.getJiage() * g.getShuliang())
							.append("<br/>");
					zongjia = zongjia + (g.getJiage() * g.getShuliang());

					Product p = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", g.getPid())));
					p.setXiaoliang(p.getXiaoliang() + g.getShuliang());
					p.setKucun(p.getKucun() - g.getShuliang());
					productDao.updateBean(p);

					gouwucheDao.deleteBean(g);
				}

				// 优惠券抵扣
				double youhuijiane = 0;
				if (youhuijuanidStr != null && !"".equals(youhuijuanidStr)) {
					int youhuijuanid = Util.parseInt(youhuijuanidStr, 0);
					if (youhuijuanid > 0) {
						UserYouhuijuan uyj = userYouhuijuanDao.selectBean(Arrays.asList(
								new QueryParam("id", "=", youhuijuanid),
								new QueryParam("userid", "=", user.getId()),
								new QueryParam("status", "=", 0)
						));
						if (uyj != null && zongjia >= uyj.getMenkan()) {
							youhuijiane = uyj.getJine();
							uyj.setStatus(1);
							userYouhuijuanDao.updateBean(uyj);
						}
					}
				}
				zongjia = zongjia - youhuijiane;
				if (zongjia < 0) {
					zongjia = 0;
				}

				bean.setZongjia(zongjia);
				bean.setXiangqing(sbsb.toString());

				dingdanDao.insertBean(bean);
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "indexServlet/orderlist'; </script>");
			}

			// 我的订单列表
			else if ("orderlist".equals(method)) {
				url = "indexServlet/orderlist";
				String orderid = request.getParameter("orderid");
				String status = request.getParameter("status");
				List<QueryParam> params = new ArrayList<QueryParam>();
				if (orderid != null && !"".equals(orderid)) {
					params.add(new QueryParam("orderid", "like", "%" + orderid + "%"));
					request.setAttribute("orderid", orderid);
				}
				if (status != null && !"".equals(status)) {
					params.add(new QueryParam("status", "like", "%" + status + "%"));
					request.setAttribute("status", status);
				}
				params.add(new QueryParam("userid", "=", user.getId()));
				if (request.getParameter("pagenum") != null) {
					pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
				}
				Map<String, List<Dingdan>> map = dingdanDao.getList(pagenum, pagesize, url, params);
				String pagerinfo = map.keySet().iterator().next();
				List<Dingdan> list = map.get(pagerinfo);
				request.setAttribute("pagerinfo", pagerinfo);
				request.setAttribute("list", list);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/orderlist.jsp");
				dispatcher.forward(request, response);
			}

			// 跳转查看订单详情页面
			else if ("dingdanupdate3".equals(method)) {
				Dingdan bean = dingdanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Integer.parseInt(request.getParameter("id")))));
				request.setAttribute("bean", bean);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/dingdanupdate3.jsp");
				dispatcher.forward(request, response);
			}

			// ========== 新增操作 ==========

			// 用户取消订单
			else if ("dingdancancel".equals(method)) {
				try {
					String id = request.getParameter("id");
					Dingdan dingdan = dingdanDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
					if (dingdan == null || dingdan.getUserid() != user.getId()) {
						writer.print("<script language='javascript'>alert('订单不存在');window.location.href='" + basePath + "indexServlet/orderlist'; </script>");
						return;
					}
					if (!"未处理".equals(dingdan.getStatus())) {
						writer.print("<script language='javascript'>alert('只能取消未处理的订单');window.location.href='" + basePath + "indexServlet/orderlist'; </script>");
						return;
					}
					// 恢复库存：解析xiangqing获取商品ID和数量
					String xiangqing = dingdan.getXiangqing();
					if (xiangqing != null && !"".equals(xiangqing)) {
						String[] items = xiangqing.split("<br/>");
						for (String item : items) {
							if (item == null || item.trim().isEmpty()) continue;
							int pid = 0;
							int quantity = 0;
							// 解析 "商品ID：xxx,商品名：xxx,单价:xxx,购买数量：xxx,小计：xxx"
							String[] parts = item.split(",");
							for (String part : parts) {
								part = part.trim();
								if (part.startsWith("商品ID：")) {
									pid = Util.parseInt(part.substring("商品ID：".length()).trim(), 0);
								} else if (part.startsWith("购买数量：")) {
									quantity = Util.parseInt(part.substring("购买数量：".length()).trim(), 0);
								}
							}
							if (pid > 0 && quantity > 0) {
								Product p = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", pid)));
								if (p != null) {
									p.setKucun(p.getKucun() + quantity);
									productDao.updateBean(p);
								}
							}
						}
					}
					dingdan.setStatus("已取消");
					dingdanDao.updateBean(dingdan);
					writer.print("<script language='javascript'>alert('取消成功');window.location.href='" + basePath + "indexServlet/orderlist'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "indexServlet/orderlist'; </script>");
				}
			}

			// 批量更新购物车
			else if ("gouwucheupdate3".equals(method)) {
				try {
					String[] ids = request.getParameterValues("ids");
					String[] shuliangs = request.getParameterValues("shuliangs");
					if (ids != null && shuliangs != null) {
						for (int i = 0; i < ids.length; i++) {
							int cid = Util.parseInt(ids[i], 0);
							int sl = Util.parseInt(shuliangs[i], 1);
							if (cid > 0 && sl > 0) {
								Gouwuche g = gouwucheDao.selectBean(Collections.singletonList(new QueryParam("id", "=", cid)));
								if (g != null && g.getUserid() == user.getId()) {
									g.setShuliang(sl);
									gouwucheDao.updateBean(g);
								}
							}
						}
					}
					writer.print("<script language='javascript'>alert('修改成功');window.location.href='" + basePath + "indexServlet/gouwuchelist'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "indexServlet/gouwuchelist'; </script>");
				}
			}

			// 添加收藏
			else if ("shoucangadd".equals(method)) {
				try {
					String productid = request.getParameter("productid");
					int pid = Util.parseInt(productid, 0);
					Product pro = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", pid)));
					if (pro == null) {
						writer.print("<script language='javascript'>alert('商品不存在');window.location.href='" + basePath + ".'; </script>");
						return;
					}
					Shoucang existing = shoucangDao.selectBean(Arrays.asList(
							new QueryParam("userid", "=", user.getId()),
							new QueryParam("productid", "=", pid)
					));
					if (existing != null) {
						writer.print("<script language='javascript'>alert('已收藏该商品');window.location.href='" + basePath + ".'; </script>");
						return;
					}
					Shoucang sc = new Shoucang();
					sc.setUserid(user.getId());
					sc.setProductid(pid);
					sc.setPname(pro.getPname());
					sc.setShijian(Util.getTime());
					shoucangDao.insertBean(sc);
					writer.print("<script language='javascript'>alert('收藏成功');window.location.href='" + basePath + ".'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + ".'; </script>");
				}
			}

			// 删除收藏
			else if ("shoucangdelete".equals(method)) {
				try {
					String id = request.getParameter("id");
					Shoucang sc = shoucangDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
					if (sc != null && sc.getUserid() == user.getId()) {
						shoucangDao.deleteBean(sc);
					}
					writer.print("<script language='javascript'>alert('删除成功');window.location.href='" + basePath + "indexServlet/shoucanglist'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "indexServlet/shoucanglist'; </script>");
				}
			}

			// 收藏列表
			else if ("shoucanglist".equals(method)) {
				url = "indexServlet/shoucanglist";
				List<QueryParam> params = new ArrayList<QueryParam>();
				params.add(new QueryParam("userid", "=", user.getId()));
				if (request.getParameter("pagenum") != null) {
					pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
				}
				Map<String, List<Shoucang>> map = shoucangDao.getList(pagenum, pagesize, url, params);
				String pagerinfo = map.keySet().iterator().next();
				List<Shoucang> list = map.get(pagerinfo);
				request.setAttribute("pagerinfo", pagerinfo);
				request.setAttribute("list", list);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/shoucanglist.jsp");
				dispatcher.forward(request, response);
			}

			// 跳转评价页面
			else if ("pinglunadd".equals(method)) {
				String dingdanid = request.getParameter("dingdanid");
				String productid = request.getParameter("productid");
				request.setAttribute("dingdanid", dingdanid);
				request.setAttribute("productid", productid);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/pinglunadd.jsp");
				dispatcher.forward(request, response);
			}

			// 提交评价
			else if ("pinglunadd2".equals(method)) {
				try {
					String content = request.getParameter("content");
					String pinfen = request.getParameter("pinfen");
					String dingdanid = request.getParameter("dingdanid");
					String productid = request.getParameter("productid");
					Product pro = productDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(productid, 0))));
					Pinglun pl = new Pinglun();
					pl.setContent(content);
					pl.setDingdanid(Util.parseInt(dingdanid, 0));
					pl.setPinfen(Util.parseInt(pinfen, 5));
					pl.setProductid(Util.parseInt(productid, 0));
					pl.setShijian(Util.getTime());
					pl.setUserid(user.getId());
					pl.setUsername(user.getUsername());
					if (pro != null) {
						pl.setPname(pro.getPname());
					}
					pinglunDao.insertBean(pl);
					writer.print("<script language='javascript'>alert('评价成功');window.location.href='" + basePath + "indexServlet/orderlist'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "indexServlet/orderlist'; </script>");
				}
			}

			// 我的优惠券列表
			else if ("youhuijuanlist".equals(method)) {
				url = "indexServlet/youhuijuanlist";
				List<QueryParam> params = new ArrayList<QueryParam>();
				params.add(new QueryParam("userid", "=", user.getId()));
				if (request.getParameter("pagenum") != null) {
					pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
				}
				Map<String, List<UserYouhuijuan>> map = userYouhuijuanDao.getList(pagenum, pagesize, url, params);
				String pagerinfo = map.keySet().iterator().next();
				List<UserYouhuijuan> list = map.get(pagerinfo);
				request.setAttribute("pagerinfo", pagerinfo);
				request.setAttribute("list", list);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/youhuijuanlist.jsp");
				dispatcher.forward(request, response);
			}

			// 头像上传页面
			else if ("touxiangupdate".equals(method)) {
				User bean = userDao.selectBean(Collections.singletonList(new QueryParam("id", "=", user.getId())));
				request.setAttribute("bean", bean);
				request.setAttribute("url", "indexServlet/touxiangupdate2");
				RequestDispatcher dispatcher = request.getRequestDispatcher("/touxiangupdate.jsp");
				dispatcher.forward(request, response);
			}

			// 头像上传处理
			else if ("touxiangupdate2".equals(method)) {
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
				User bean = userDao.selectBean(Collections.singletonList(new QueryParam("id", "=", user.getId())));
				bean.setTouxiang(imgpath);
				userDao.updateBean(bean);
				session.setAttribute("user", bean);
				writer.print("<script language='javascript'>alert('操作成功');window.location.href='" + basePath + "indexServlet/touxiangupdate'; </script>");
			}

			// 地址列表
			else if ("dizhilist".equals(method)) {
				List<QueryParam> params = new ArrayList<QueryParam>();
				params.add(new QueryParam("userid", "=", user.getId()));
				List<Dizhi> list = dizhiDao.getList(params);
				request.setAttribute("list", list);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/dizhilist.jsp");
				dispatcher.forward(request, response);
			}

			// 添加地址页面
			else if ("dizhiadd".equals(method)) {
				RequestDispatcher dispatcher = request.getRequestDispatcher("/dizhiadd.jsp");
				dispatcher.forward(request, response);
			}

			// 提交添加地址
			else if ("dizhiadd2".equals(method)) {
				try {
					String xingming = request.getParameter("xingming");
					String dianhua = request.getParameter("dianhua");
					String dizhi = request.getParameter("dizhi");
					Dizhi bean = new Dizhi();
					bean.setUserid(user.getId());
					bean.setXingming(xingming);
					bean.setDianhua(dianhua);
					bean.setDizhi(dizhi);
					bean.setMoren(0);
					dizhiDao.insertBean(bean);
					writer.print("<script language='javascript'>alert('添加成功');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
				}
			}

			// 编辑地址页面
			else if ("dizhiupdate".equals(method)) {
				String id = request.getParameter("id");
				Dizhi bean = dizhiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
				if (bean == null || bean.getUserid() != user.getId()) {
					writer.print("<script language='javascript'>alert('地址不存在');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
					return;
				}
				request.setAttribute("bean", bean);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/dizhiupdate.jsp");
				dispatcher.forward(request, response);
			}

			// 提交编辑地址
			else if ("dizhiupdate2".equals(method)) {
				try {
					String id = request.getParameter("id");
					String xingming = request.getParameter("xingming");
					String dianhua = request.getParameter("dianhua");
					String dizhi = request.getParameter("dizhi");
					Dizhi bean = dizhiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
					if (bean == null || bean.getUserid() != user.getId()) {
						writer.print("<script language='javascript'>alert('地址不存在');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
						return;
					}
					bean.setXingming(xingming);
					bean.setDianhua(dianhua);
					bean.setDizhi(dizhi);
					dizhiDao.updateBean(bean);
					writer.print("<script language='javascript'>alert('修改成功');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
				}
			}

			// 删除地址
			else if ("dizhidelete".equals(method)) {
				try {
					String id = request.getParameter("id");
					Dizhi bean = dizhiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
					if (bean != null && bean.getUserid() == user.getId()) {
						dizhiDao.deleteBean(bean);
					}
					writer.print("<script language='javascript'>alert('删除成功');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
				}
			}

			// 设置默认地址
			else if ("dizhimoren".equals(method)) {
				try {
					String id = request.getParameter("id");
					List<QueryParam> params = new ArrayList<QueryParam>();
					params.add(new QueryParam("userid", "=", user.getId()));
					List<Dizhi> allDizhi = dizhiDao.getList(params);
					for (Dizhi d : allDizhi) {
						d.setMoren(0);
						dizhiDao.updateBean(d);
					}
					Dizhi bean = dizhiDao.selectBean(Collections.singletonList(new QueryParam("id", "=", Util.parseInt(id, 0))));
					if (bean != null && bean.getUserid() == user.getId()) {
						bean.setMoren(1);
						dizhiDao.updateBean(bean);
					}
					writer.print("<script language='javascript'>alert('设置成功');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
				} catch (Exception e) {
					e.printStackTrace();
					writer.print("<script language='javascript'>alert('操作失败');window.location.href='" + basePath + "indexServlet/dizhilist'; </script>");
				}
			}

			// 浏览历史列表
			else if ("liulanlist".equals(method)) {
				url = "indexServlet/liulanlist";
				List<QueryParam> params = new ArrayList<QueryParam>();
				params.add(new QueryParam("userid", "=", user.getId()));
				if (request.getParameter("pagenum") != null) {
					pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
				}
				Map<String, List<Liulan>> map = liulanDao.getList(pagenum, pagesize, url, params);
				String pagerinfo = map.keySet().iterator().next();
				List<Liulan> list = map.get(pagerinfo);
				request.setAttribute("pagerinfo", pagerinfo);
				request.setAttribute("list", list);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/liulanlist.jsp");
				dispatcher.forward(request, response);
			}

			// 通知列表
			else if ("tongzhilist".equals(method)) {
				url = "indexServlet/tongzhilist";
				List<QueryParam> params = new ArrayList<QueryParam>();
				params.add(new QueryParam("userid", "=", user.getId()));
				if (request.getParameter("pagenum") != null) {
					pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
				}
				Map<String, List<Tongzhi>> map = tongzhiDao.getList(pagenum, pagesize, url, params);
				String pagerinfo = map.keySet().iterator().next();
				List<Tongzhi> list = map.get(pagerinfo);
				// 标记为已读
				for (Tongzhi tz : list) {
					if (tz.getStatus() == 0) {
						tz.setStatus(1);
						tongzhiDao.updateBean(tz);
					}
				}
				request.setAttribute("pagerinfo", pagerinfo);
				request.setAttribute("list", list);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/tongzhilist.jsp");
				dispatcher.forward(request, response);
			}
		}
	}
}
