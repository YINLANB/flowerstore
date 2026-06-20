<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>
<!DOCTYPE html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>网上花店</title>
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
</head>
<body>
<div id="panelwrap">

    <%@ include file="head.jsp" %>

    <div class="center_content">

    <div id="right_wrap">
    <div id="right_content">
    <h2>鲜花列表</h2>

    <!-- 价格快捷筛选 -->
    <div style="margin-bottom:10px;">
    价格快捷筛选：
    <a href="shouye?jiage2=50">50元以下</a> |
    <a href="shouye?jiage1=50&jiage2=100">50-100元</a> |
    <a href="shouye?jiage1=100&jiage2=200">100-200元</a> |
    <a href="shouye?jiage1=200">200元以上</a> |
    <a href="shouye">全部</a>
    </div>

<table id="rounded-corner">
    <thead>
    	<tr>
            <th>鲜花名</th>
            <th>图片</th>
            <th>分类名</th>
            <th>鲜花价格</th>
            <th>库存</th>
            <th>操作</th>
        </tr>
    </thead>
        <tfoot>
    	<tr>
        	<td colspan="12">${pagerinfo }</td>
        </tr>
    </tfoot>
    <tbody>
    <c:forEach items="${list}" var="bean">
    	<tr class="odd">
            <td align="center">${fn:escapeXml(bean.pname) }</td>
            <td align="center">
            <img src="<%=basePath %>uploadfile/${bean.imgpath }" width="100" height="100" />
            </td>
            <td align="center">${fn:escapeXml(bean.fname) }</td>
            <td align="center">￥${bean.jiage }</td>
            <td align="center">
            <c:choose>
                <c:when test="${bean.kucun > 0}">${bean.kucun }</c:when>
                <c:otherwise><span style="color:red;">缺货</span></c:otherwise>
            </c:choose>
            </td>
            <td align="center">
             <a href="indexServlet/productupdate?id=${bean.id }">查看详情</a> &nbsp;
             <c:if test="${user!=null}">
             <a href="indexServlet/shoucangadd?productid=${bean.id }" onclick="return confirm('确定要收藏吗?');">收藏</a> &nbsp;
             <c:if test="${bean.kucun > 0}">
  			<a href="indexServlet/gouwucheadd2?pid=${bean.id }" onclick="return confirm('确定要加入购物车吗?'); ">加入购物车</a>
             </c:if>
             </c:if>
            </td>
        </tr>
     </c:forEach>
    </tbody>
</table>

     </div>
     </div><!-- end of right content-->


    <%@ include file="left.jsp" %>


    <div class="clear"></div>
    </div> <!--end of center_content-->

    <div class="footer">
<a href="manage/login.jsp">管理后台</a>
</div>

</div>


</body>
</html>
