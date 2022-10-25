<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
    <title>宠物商城</title>
    <style>
        .petbox{
            width: 600px;
            margin: 0 auto;
            padding: 20px 20px;
        }
    </style>
</head>
<body>
    <h1>"宠物详情"</h1>
    <div class="petbox">
        <img src="${ctx}/petimg/${pet.photo}" width="200px" height="250px" />
        <p>${pet.title}</p>
        <p>${pet.descs}</p>
        <p>${pet.tag}</p>
        <p>${pet.price}</p>
        <p><a href="${ctx}/DetailServlet?id=${pet.id}">加入购物车</a></p>
    </div>
</body>
</html>