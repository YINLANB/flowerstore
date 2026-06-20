<%@ page language="java" import="java.util.*" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<head>
<base href="<%=basePath %>"/>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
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

    <div class="submenu">

    </div>

    <div class="center_content">

    <div id="right_wrap">
    <div id="right_content">

    <h2>我的收货地址</h2>

    <a href="indexServlet/dizhiadd">新增地址</a>

<table id="rounded-corner">
    <thead>
    	<tr>

            <th align="left">收货人</th>
            <th align="left">手机</th>
            <th align="left">地址</th>
            <th align="left">是否默认</th>
            <th align="left">操作</th>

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

            <td>
            ${fn:escapeXml(bean.xingming) }&nbsp;
            </td>
            <td>
            ${fn:escapeXml(bean.dianhua) }&nbsp;
            </td>
            <td>
            ${fn:escapeXml(bean.dizhi) }&nbsp;
            </td>
            <td>
            <c:choose>
                <c:when test="${bean.isdefault==1 }">是</c:when>
                <c:otherwise>否</c:otherwise>
            </c:choose>
            &nbsp;
            </td>
            <td>
            <a href="indexServlet/dizhiupdate?id=${bean.id }">编辑</a>
            &nbsp;
            <a href="indexServlet/dizhidelete?id=${bean.id }" onclick="return confirm('确定要删除吗?');">删除</a>
            &nbsp;
            <c:if test="${bean.isdefault!=1 }">
                <a href="indexServlet/dizhisetdefault?id=${bean.id }">设为默认</a>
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
