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
<base href="<%=basePath %>"/>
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


	<%@ include file="../head.jsp" %>


    <div class="submenu">

    </div>

    <div class="center_content">

    <div id="right_wrap">
    <div id="right_content">

    <h2>我的订单</h2>
      <form action="indexServlet/orderlist" method="post">

       订单号:<input type="text" size="10"  name="orderid"  value="${orderid }"/>
       订单状态:
       <select name="status">
       <option value="">所有选项</option>
       <option value="未处理" <c:if test="${status=='未处理' }">selected</c:if> >未处理</option>
       <option value="已处理" <c:if test="${status=='已处理' }">selected</c:if> >已处理</option>
       <option value="已取消" <c:if test="${status=='已取消' }">selected</c:if> >已取消</option>
       </select>
       <input type="submit"  value="查询" />
      </form>


<table id="rounded-corner">
    <thead>
    	<tr>
            <th align="left">订单号</th>
            <th align="left">收货人姓名</th>
            <th align="left">订单状态</th>
            <th align="left">生成时间</th>
            <th align="left">总价</th>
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
            ${fn:escapeXml(bean.orderid) }&nbsp;
            </td>
             <td>
            ${fn:escapeXml(bean.xingming) }&nbsp;
            </td>
             <td>
            ${bean.status }&nbsp;
            </td>
             <td>
            ${bean.shijian }&nbsp;
            </td>
             <td>
            ￥${bean.zongjia }&nbsp;
            </td>
            <td>
            <a href="indexServlet/dingdanupdate3?id=${bean.id }">查看</a>
            <c:if test="${bean.status == '未处理'}">
            &nbsp;<a href="indexServlet/dingdancancel?id=${bean.id }" onclick="return confirm('确定要取消订单吗?');">取消</a>
            </c:if>
            <c:if test="${bean.status == '已处理'}">
            &nbsp;<a href="indexServlet/pinglunadd?dingdanid=${bean.id }&productid=0">评价</a>
            </c:if>
            </td>
        </tr>
        </c:forEach>
    </tbody>
</table>

     </div>

     </div><!-- end of right content-->


     <%@ include file="../left.jsp" %>


    <div class="clear"></div>
    </div>

</div>


</body>
</html>
