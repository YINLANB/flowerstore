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

<script type="text/javascript" language="javascript">

function checkform(){
	if(document.getElementById("pingfenid").value==""){
		alert('请选择评分');
		return false;
	}

	if(document.getElementById("contentid").value==""){
		alert('评价内容不能为空');
		return false;
	}

	if(document.getElementById("contentid").value.length>500){
		alert('评价内容不能超过500个字符');
		return false;
	}

	return true;
}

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
    <h2>添加评价</h2>



    <div id="tab1" class="tabcontent">

        <form action="indexServlet/pinglunadd2" method="post" onsubmit="return checkform()">

        <div class="form">

            <input type="hidden" name="dingdanid" value="${dingdanid }" />
            <input type="hidden" name="productid" value="${productid }" />

            <div class="form_row">
            <label>评分:</label>
            <select name="pingfen" id="pingfenid" class="form_input">
                <option value="">请选择评分</option>
                <option value="1">1分</option>
                <option value="2">2分</option>
                <option value="3">3分</option>
                <option value="4">4分</option>
                <option value="5">5分</option>
            </select>
            </div>

            <div class="form_row">
            <label>评价内容:</label>
            <textarea name="content" id="contentid" class="form_input" rows="6" cols="40"></textarea>
            </div>

            <div class="form_row">
            <input type="submit" class="form_submit" value="提交评价" />
            </div>
            <div class="clear"></div>
        </div>
        </form>

    </div>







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
