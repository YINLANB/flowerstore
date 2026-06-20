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

    <h2>我的优惠券</h2>



<table id="rounded-corner">
    <thead>
    	<tr>

            <th align="left">券名称</th>
            <th align="left">抵扣金额</th>
            <th align="left">满减门槛</th>
            <th align="left">状态</th>
            <th align="left">领取时间</th>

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
            ${fn:escapeXml(bean.name) }&nbsp;
            </td>
            <td>
            ￥${bean.dikoujine }&nbsp;
            </td>
            <td>
            ￥${bean.manjianmenejian }&nbsp;
            </td>
            <td>
            <c:choose>
                <c:when test="${bean.status==0 }">未使用</c:when>
                <c:when test="${bean.status==1 }">已使用</c:when>
                <c:otherwise>${bean.status }</c:otherwise>
            </c:choose>
            &nbsp;
            </td>
            <td>
            ${bean.shijian }&nbsp;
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
