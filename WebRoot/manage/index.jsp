<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE html>
<html>
<head>
<base href="<%=basePath %>"/>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>网上花店管理后台</title>
<link rel="stylesheet" type="text/css" href="style.css" />

<script src="js/jquery.min.js"></script>
<script src="js/jquery.tabify.js" type="text/javascript" charset="utf-8"></script>
<script type="text/javascript">
var $ = jQuery.noConflict();
$(function() {
$('#tabsmenu').tabify();
$(".toggle_container").hide();
$(".trigger").click(function(){
	$(this).toggleClass("active").next().slideToggle("slow");
	return false;
});
});
</script>

<style>
.stat-box {
    display: inline-block;
    width: 200px;
    margin: 10px;
    padding: 20px;
    background: #fff;
    border: 1px solid #ddd;
    border-radius: 5px;
    text-align: center;
    box-shadow: 0 2px 5px rgba(0,0,0,0.1);
}
.stat-box .num {
    font-size: 36px;
    font-weight: bold;
    color: #2c7;
}
.stat-box .label {
    font-size: 14px;
    color: #666;
    margin-top: 10px;
}
</style>
</head>
<body>
<div id="panelwrap">

	<%@ include file="head.jsp" %>

    <div class="submenu">

    </div>

    <div class="center_content">

    <div id="right_wrap">

    <div id="right_content">
    <h2>数据统计仪表盘</h2>

    <div style="margin: 20px 0;">
        <div class="stat-box">
            <div class="num">${todayOrders }</div>
            <div class="label">今日订单数</div>
        </div>
        <div class="stat-box">
            <div class="num">￥${todaySales }</div>
            <div class="label">今日销售额</div>
        </div>
        <div class="stat-box">
            <div class="num">${totalUsers }</div>
            <div class="label">注册用户数</div>
        </div>
        <div class="stat-box">
            <div class="num">${totalProducts }</div>
            <div class="label">商品总数</div>
        </div>
    </div>

    <div style="margin: 20px 0;">
        <div class="stat-box">
            <div class="num" style="color:#f60;">${unprocessedOrders }</div>
            <div class="label">待处理订单</div>
        </div>
        <div class="stat-box">
            <div class="num" style="color:#f00;">${lowStockProducts }</div>
            <div class="label">库存不足商品</div>
        </div>
    </div>

    <br/>
    <p>欢迎 <strong>${manage.username }</strong> 使用花店管理系统</p>
    <p>您可以通过左侧菜单管理系统的各项功能。</p>

    </div>


     </div><!-- end of right content-->


    <%@ include file="left.jsp" %>


    <div class="clear"></div>
    </div>


</div>


</body>
</html>
