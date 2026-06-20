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

<script type="text/javascript" language="javascript">

function checkform(){
	if(document.getElementById("xingmingid").value==""){
		alert('姓名不能为空');
		return false;
	}
	if(document.getElementById("dizhiid").value==""){
		alert('收货地址不能为空');
		return false;
	}
	if(document.getElementById("dianhuaid").value==""){
		alert('手机不能为空');
		return false;
	}
	valid = /^0?1[3,5,8][0,1,2,3,4,5,6,7,8,9]\d{8}$/;
	if(!valid.test(document.getElementById("dianhuaid").value)){
		alert('请输入正确的手机格式');
		return false;
	}
	return true;
}

function fillAddress(xingming, dianhua, dizhi){
	document.getElementById("xingmingid").value = xingming;
	document.getElementById("dianhuaid").value = dianhua;
	document.getElementById("dizhiid").value = dizhi;
}

</script>

</head>
<body>
<div id="panelwrap">

    <%@ include file="head.jsp" %>

    <div class="center_content">

    <div id="right_wrap">
    <div id="right_content">
    <h2>生成订单</h2>

    <div id="tab1" class="tabcontent">

        <form action="indexServlet/dingdanadd2?userid=${bean.id }" method="post" onsubmit="return checkform()">

        <div class="form">

            <!-- 常用地址选择 -->
            <c:if test="${not empty dizhiList}">
            <div class="form_row">
            <label>常用地址:</label>
            <select onchange="if(this.value)fillAddress(this.options[this.selectedIndex].dataset.xm, this.options[this.selectedIndex].dataset.dh, this.options[this.selectedIndex].dataset.dz)">
                <option value="">--选择常用地址--</option>
                <c:forEach items="${dizhiList}" var="dz">
                <option value="${dz.id }" data-xm="${dz.xingming }" data-dh="${dz.dianhua }" data-dz="${dz.dizhi }">
                    ${fn:escapeXml(dz.xingming) } - ${fn:escapeXml(dz.dizhi) }
                </option>
                </c:forEach>
            </select>
            </div>
            </c:if>

            <div class="form_row">
            <label>收货人姓名:</label>
            <input type="text" class="form_input" name="xingming"  id="xingmingid" value="${fn:escapeXml(bean.xingming) }" />
            </div>

            <div class="form_row">
            <label>收货地址:</label>
            <input type="text" class="form_input" name="dizhi"  id="dizhiid" value="${fn:escapeXml(bean.dizhi) }"/>
            </div>

            <div class="form_row">
            <label>收货人手机:</label>
            <input type="text" class="form_input" name="dianhua"  id="dianhuaid" value="${fn:escapeXml(bean.dianhua) }"/>
            </div>

            <!-- 优惠券选择 -->
            <c:if test="${not empty youhuijuanList}">
            <div class="form_row">
            <label>优惠券:</label>
            <select name="youhuijuanid">
                <option value="">--不使用优惠券--</option>
                <c:forEach items="${youhuijuanList}" var="yhj">
                <option value="${yhj.id }">${fn:escapeXml(yhj.mingcheng) } (满${yhj.menkan }减${yhj.jine })</option>
                </c:forEach>
            </select>
            </div>
            </c:if>

            <div class="form_row">
            <label>备注:</label>
            <input type="text" class="form_input" name="beizhu"  />
            </div>

            <div class="form_row">
            <input type="submit" class="form_submit" value="提交" />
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
