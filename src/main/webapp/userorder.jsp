<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="header.jsp"%>

<div class="row container">
    <%@ include file="sidebar.jsp"%>
    <div class="col-9">
        <div class="card">
            <div class="card-header">
                <h6>我的订单</h6>
            </div>
            <div class="card-body">
                <c:forEach items="${orderList}" var="order">
                    <div class="card">
                        <div class="card-header">
                            <h6>
                                编号：<span class="mr-2">${order.id}</span>
                                日期：<span class="mr-2">${order.createdate}</span>
                                金额：¥ <span class="mr-2">${order.totalprice}</span>
                                <button type="button" class="btn btn-outline-secondary ml-2" data-id="${order.id}">订单详情</button>
                            </h6>
                        </div>
                        <%--订单明细 默认无内容，单击 订单详情 按钮后再加载显示--%>
                       <div class="card-body d-none">
                            <table class="table panel-body ">
                                <thead>
                                <tr>
                                    <td></td>
                                    <td>商品名称</td>
                                    <td>单价</td>
                                    <td>数量</td>
                                </tr>
                                </thead>
                                <tbody>

                                </tbody>
                            </table>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>
</div>
<%@ include file="footer.jsp"%>