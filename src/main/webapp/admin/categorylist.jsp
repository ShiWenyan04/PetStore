<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="header_admin.jsp"%>

<div class="row container">
    <%@ include file="sidebar_admin.jsp"%>
    <div class="col-9">
        <div class="card">
            <div class="card-header">
                <h6>个人信息</h6>
            </div>
            <div class="card-body">
                <c:forEach items="${categoryList}" var="category">
                    <div class="card">
                        <div class="card-body">
                            <h6>
                                编号：<span class="mr-2">${category.id}</span>
                                日期：<span class="mr-2">${order.createdate}</span>
                                <button type="button" class="btn btn-outline-secondary float-right" data-id="${order.id}">订单详情</button>
                            </h6>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>
</div>
<%@ include file="footer_admin.jsp"%>