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

    <%@ include file="head.jsp" %>

    <div class="center_content">

    <div id="right_wrap">
    <div id="right_content">
    <h2>鲜花信息详情</h2>

    <div id="tab1" class="tabcontent">

        <form action="indexServlet/gouwucheadd2?pid=${bean.id }" method="post" >

        <div class="form">

            <div class="form_row">
            <label>鲜花名:</label>
           ${fn:escapeXml(bean.pname) }
            </div>

            <div class="form_row">
            <label>鲜花图片:</label>
         <img src="<%=basePath %>uploadfile/${bean.imgpath }" width="300" height="300" />
            </div>

            <c:if test="${bean.imgpath2 != null && bean.imgpath2 != ''}">
            <div class="form_row">
            <label>图片2:</label>
         <img src="<%=basePath %>uploadfile/${bean.imgpath2 }" width="300" height="300" />
            </div>
            </c:if>

            <c:if test="${bean.imgpath3 != null && bean.imgpath3 != ''}">
            <div class="form_row">
            <label>图片3:</label>
         <img src="<%=basePath %>uploadfile/${bean.imgpath3 }" width="300" height="300" />
            </div>
            </c:if>

            <div class="form_row">
            <label>上架时间:</label>
           ${bean.createtime }
            </div>

            <div class="form_row">
            <label>分类名:</label>
           ${fn:escapeXml(bean.fname) }
            </div>

            <div class="form_row">
            <label>鲜花价格:</label>
          ￥ ${bean.jiage }
            </div>

            <div class="form_row">
            <label>库存:</label>
           <c:choose>
               <c:when test="${bean.kucun > 0}">${bean.kucun }</c:when>
               <c:otherwise><span style="color:red;">缺货</span></c:otherwise>
           </c:choose>
            </div>

            <div class="form_row">
            <label>是否推荐 :</label>
           ${bean.tuijian }
            </div>

            <div class="form_row">
            <label>鲜花点击数:</label>
           ${bean.dianjishu }
            </div>

            <div class="form_row">
            <label>鲜花销量:</label>
           ${bean.xiaoliang }
            </div>

            <div class="form_row">
            <label>鲜花介绍:</label>
           ${fn:escapeXml(bean.miaoshu) }
            </div>

            <div class="form_row">
            <c:if test="${user!=null && bean.kucun > 0}">
            <input type="submit" class="form_submit" onclick="return confirm('确定要加入购物车吗?'); " value="加入购物车" />
            </c:if>
            <c:if test="${user!=null}">
            <a href="indexServlet/shoucangadd?productid=${bean.id }" onclick="return confirm('确定要收藏吗?');">收藏</a>
            </c:if>
            </div>
            <div class="clear"></div>
        </div>
        </form>

    </div>

    <!-- 评价列表 -->
    <h3>用户评价</h3>
    <c:if test="${empty pinglunList}">
    <p>暂无评价</p>
    </c:if>
    <c:forEach items="${pinglunList}" var="pinglun">
    <div style="border-bottom:1px solid #ccc;padding:10px 0;">
        <strong>${fn:escapeXml(pinglun.username) }</strong>
        <span style="color:#f60;">评分：${pinglun.pinfen }分</span>
        <span style="color:#999;float:right;">${pinglun.shijian }</span>
        <p>${fn:escapeXml(pinglun.content) }</p>
    </div>
    </c:forEach>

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
