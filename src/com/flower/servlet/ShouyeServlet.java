package com.flower.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.flower.bean.Product;
import com.flower.dao.ProductDao;
import com.flower.util.QueryParam;
import com.flower.util.Util;


//首页Servlet
public class ShouyeServlet extends HttpServlet {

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

		int pagenum = 1;
		int pagesize = 10;

		ProductDao productDao = new ProductDao();

		String pname = request.getParameter("pname");
		String fenleiid = request.getParameter("fenleiid");
		String tuijian = request.getParameter("tuijian");
		String jiage1 = request.getParameter("jiage1");
		String jiage2 = request.getParameter("jiage2");

		String url = "shouye";

		if (request.getParameter("pagenum") != null) {
			pagenum = Util.parseInt(request.getParameter("pagenum"), 1);
		}

		// 使用参数化查询，防止SQL注入
		List<QueryParam> params = new ArrayList<QueryParam>();

		if (jiage1 != null && !"".equals(jiage1)) {
			params.add(new QueryParam("jiage", ">=", Util.parseDouble(jiage1, 0)));
			request.setAttribute("jiage1", jiage1);
		}

		if (jiage2 != null && !"".equals(jiage2)) {
			params.add(new QueryParam("jiage", "<=", Util.parseDouble(jiage2, 0)));
			request.setAttribute("jiage2", jiage2);
		}

		if (pname != null && !"".equals(pname)) {
			params.add(new QueryParam("pname", "like", "%" + pname + "%"));
			request.setAttribute("pname", pname);
		}

		if (fenleiid != null && !"".equals(fenleiid)) {
			params.add(new QueryParam("fenleiid", "like", "%" + fenleiid + "%"));
			request.setAttribute("fenleiid", fenleiid);
		}

		if (tuijian != null && !"".equals(tuijian)) {
			params.add(new QueryParam("tuijian", "=", "已推荐"));
			request.setAttribute("tuijian", tuijian);
		}

		Map<String, List<Product>> map = productDao.getList(pagenum, pagesize, url, params);

		String pagerinfo = map.keySet().iterator().next();
		List<Product> list = map.get(pagerinfo);

		request.setAttribute("pagerinfo", pagerinfo);
		request.setAttribute("list", list);

		RequestDispatcher dispatcher = request.getRequestDispatcher("/index.jsp");
		dispatcher.forward(request, response);
	}
}
