<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="header.jsp"%>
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
<%@ include file="footer.jsp"%>