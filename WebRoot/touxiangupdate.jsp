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
	if(document.getElementById("fileid").value==""){
		alert('请选择头像文件');
		return false;
	}

	var fileName = document.getElementById("fileid").value;
	var ext = fileName.substring(fileName.lastIndexOf(".")).toLowerCase();
	if(ext!=".jpg" && ext!=".jpeg" && ext!=".png" && ext!=".gif"){
		alert('只支持jpg、jpeg、png、gif格式的图片');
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
    <h2>修改头像</h2>



    <div id="tab1" class="tabcontent">

        <form action="indexServlet/touxiangupdate2" method="post" enctype="multipart/form-data" onsubmit="return checkform()">

        <div class="form">

            <div class="form_row">
            <label>当前头像:</label>
            <c:if test="${not empty bean.touxiang }">
                <img src="${bean.touxiang }" width="100" height="100" />
            </c:if>
            <c:if test="${empty bean.touxiang }">
                暂无头像
            </c:if>
            </div>

            <div class="form_row">
            <label>选择新头像:</label>
            <input type="file" name="file" id="fileid" />
            </div>

            <div class="form_row">
            <input type="submit" class="form_submit" value="上传" />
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
