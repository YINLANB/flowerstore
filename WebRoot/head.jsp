<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<div class="header">
    <div class="title"><a href="./">
    <span style="font-weight: bold;">网上花店</span>
    </a></div>

    <div class="header_right">
    <c:if test="${user!=null}">
    <c:if test="${user.touxiang!=null && user.touxiang!=''}">
    <img src="uploadfile/${user.touxiang}" width="30" height="30" style="border-radius:50%;vertical-align:middle;"/>
    </c:if>
    欢迎 ${user.xingming }, <a href="passwordupdate.jsp" class="settings">修改密码</a> <a href="indexServlet/loginout" class="logout">退出</a>
    </c:if>
    </div>



    </div>

    <div class="submenu">
    <ul>
    <li><a href=".">主页</a></li>
   	<c:if test="${user==null}">
    <li><a href="register.jsp">用户注册</a></li>
    <li><a href="login.jsp">用户登录</a></li>
    </c:if>
    <c:if test="${user!=null}">
    <li><a href="indexServlet/gouwuchelist">我的购物车</a></li>
    <li><a href="indexServlet/orderlist">我的订单</a></li>
    <li><a href="indexServlet/shoucanglist">我的收藏</a></li>
    <li><a href="indexServlet/youhuijuanlist">我的优惠券</a></li>
    <li><a href="indexServlet/liulanlist">浏览历史</a></li>
    <li><a href="indexServlet/tongzhilist">通知</a></li>
    <li><a href="indexServlet/dizhilist">收货地址</a></li>
    <li><a href="indexServlet/userupdate">个人信息</a></li>
    <li><a href="indexServlet/touxiangupdate">头像设置</a></li>
    <li><a href="indexServlet/loginout">用户退出</a></li>
   </c:if>
    </ul>
    </div>
