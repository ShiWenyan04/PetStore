<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="ctx" value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no">
    <title>宠物商城-Plus</title>
    <link rel="shortcut icon" href="img/favicon.ico" />
    <link rel="stylesheet" href="css/bootstrap4.3.1.css" />
    <link rel="stylesheet" href="css/base.css" />
    <link rel="stylesheet" href="css/index.css">
</head>
<body>
<div class="d-flex flex-column flex-md-row align-items-center p-3 px-md-4 mb-3 bg-white border-bottom shadow-sm">
    <img src="img/logo.png" width="64" height="64" class="mb-2">
    <h5 class="my-0 mr-md-auto font-weight-normal">宠物商城</h5>
    <nav class="my-2 my-md-0 mr-md-3">
        <a class="p-2 text-dark" href="#">首页</a>
        <a class="p-2 text-dark" href="#">购物车</a>
        <a class="p-2 text-dark" href="#">联系客服</a>
    </nav>
</div>

<div class="container">
    <div class="card-deck mb-3 text-center">
        <c:forEach items="${petList}" var="pet">
            <div class="card mb-4 shadow-sm">
                <div class="card-header">
                    <a href="${ctx}/DetailServlet?id=${pet.id}">
                        <img src="${ctx}/petimg/${pet.photo}" class="pet-pic">
                    </a>
                </div>
                <div class="card-body">
                    <h1 class="card-title pricing-card-title"><small class="text-muted">${pet.title}</small></h1>
                    <p class="pet-desc">${pet.descs}</p>
                    <p><span class="pet-tag">${pet.tag}</span></p>
                    <p class="pet-price">￥${pet.price}</p>
                    <a class="btn btn-lg btn-block btn-outline-primary" href="${ctx}/DetailServlet?id=${pet.id}">查看详情</a>
                </div>
            </div>
        </c:forEach>
    </div>
</div>
<footer class="footer mt-auto py-3">
    <div class="container">
        <div class="row">
            <div class="col-12 col-md">
                <img src="img/logo.png" width="24" height="24" class="mb-2">
                <small class="d-block mb-3 text-muted">© 2019-2012</small>
            </div>
            <div class="col-6 col-md">
                <h5>备案信息</h5>
                <ul class="list-unstyled text-small">
                    <li><a class="text-muted" href="#">备案号</a></li>
                </ul>
            </div>
            <div class="col-6 col-md">
                <h5>工商信息</h5>
                <ul class="list-unstyled text-small">
                    <li><a class="text-muted" href="#">商业资质</a></li>
                </ul>
            </div>
            <div class="col-6 col-md">
                <h5>关于我们</h5>
                <ul class="list-unstyled text-small">
                    <li><a class="text-muted" href="#">宠物商城有限公司</a></li>
                </ul>
            </div>
        </div>
    </div>
</footer>
</body>
</html>
