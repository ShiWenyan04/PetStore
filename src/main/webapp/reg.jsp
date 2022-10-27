<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="header.jsp"%>

<div class="container">
    <div class="row">
        <div class="offset-3 col-6">
            <form class="form-signin" action="${ctx}/RegServlet" method="post">
                <div class="text-center">
                    <img width="72" height="72" class="mb-4" alt="logo" src="${ctx}/img/logo.png">
                </div>
<%--                <label class="sr-only" for="inputName">用户名1</label>--%>
                <input class="form-control" id="inputName" name="username" required="" type="text" placeholder="用户名">
<%--                <label class="sr-only" for="inputEmail">邮箱</label>--%>
                <input class="form-control" id="inputEmail" name="email" required="" type="email" placeholder="邮箱">
<%--                <label class="sr-only" for="inputPassword">密码</label>--%>
                <input class="form-control" id="inputPassword" name="pwd" required="" type="password" placeholder="密码">
<%--                <label class="sr-only" for="inputPassword2">确认密码</label>--%>
                <input class="form-control" id="inputPassword2" name="pwd2" required="" type="password" placeholder="确认密码">
<%--                <label class="sr-only" for="inputRealName">真实姓名</label>--%>
                <input class="form-control" id="inputRealName" name="realname" required="" type="text" placeholder="真实姓名">
<%--                <label class="sr-only" for="inputPhone">手机号码</label>--%>
                <input class="form-control" id="inputPhone" name="phone" required="" type="text" placeholder="手机号码">
<%--                <label class="sr-only" for="inputAddress">联系地址</label>--%>
                <input class="form-control" id="inputAddress" name="address" required="" type="text" placeholder="联系地址">
                <button class="btn btn-lg btn-warning btn-block" type="submit">注册</button>
                <div class="text-center">
                    <span>${msg}</span>
                </div>
            </form>
        </div>
    </div>
</div>
<%@ include file="footer.jsp"%>