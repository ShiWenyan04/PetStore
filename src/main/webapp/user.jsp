<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="header.jsp"%>

<div class="row container">
     <div class="col-3">
            <ul class="list-group">
               <%--使用了Font Awesome字体图标--%>
               <li class="list-group-item"><i class="icon-user mr-2"></i><a href="${ctx}/UserInfoServlet">个人信息</a></li>
               <li class="list-group-item"><i class="icon-list mr-2"></i><a href="${ctx}/UserInfoServlet">我的订单</a></li>
               <li class="list-group-item"><i class="icon-key mr-2"></i><a href="${ctx}/UserInfoServlet">修改密码</a></li>
               <li class="list-group-item"><i class="icon-money mr-2"></i><a href="${ctx}/UserInfoServlet">账户充值</a></li>
               <li class="list-group-item"><i class="icon-spinner mr-2"></i><a href="${ctx}/UserInfoServlet">退出系统</a></li>
            </ul>
        </div>
     <div class="col-9">
            <div class="card">
                <div class="card-header">
                    <h6>个人信息</h6>
                </div>
                <div class="card-body">
                    <form action="${ctx}/EditUserServlet" method="post">
                        <div class="form-group col-6">
                            <label class="form-control-label">用户名称</label>
                            <input type="text" class="form-control" name="username" value="${user.username}" >
                        </div>
                        <div class="form-group col-6">
                            <label class="form-control-label">Email</label>
                            <input type="text" class="form-control" name="email" value="${user.email}" >
                        </div>
                        <div class="form-group col-6">
                            <label class="form-control-label">真实姓名</label>
                            <input type="text" class="form-control" name="realname" value="${user.realname}" >
                        </div>
                        <div class="form-group col-6">
                            <label class="form-control-label">手机号码</label>
                            <input type="text" class="form-control" name="phone" value="${user.phone}" >
                        </div>
                        <div class="form-group col-12">
                            <label class="form-control-label">联系地址</label>
                            <input type="text" class="form-control" name="address" value="${user.address}" >
                        </div>
                        <div class="form-group col-6">
                            <input type="hidden" name="id" value="${user.id}">
                            <input type="submit" class="btn btn-primary" value="保存">
                        </div>
                    </form>
                    <div class="text-center">
                        <span class="text-danger">${msg}</span>
                    </div>
                </div>
            </div>
        </div>
</div>


<%@ include file="footer.jsp"%>