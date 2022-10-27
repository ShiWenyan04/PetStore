<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="header.jsp"%>

<div class="container">
    <div class="row">
        <div class="offset-3 col-6">
            <form class="form-signin" action="${ctx}/LoginServlet" method="post">
                <div class="text-center">
                    <img width="72" height="72" class="mb-4" alt="logo" src="${ctx}/img/logo.png">
                </div>
                <label class="sr-only" for="inputEmail">邮箱</label>
                <input class="form-control" id="inputEmail" name="email" autofocus="" required="" type="email" placeholder="邮箱">
                <label class="sr-only" for="inputPassword">密码</label>
                <input class="form-control" id="inputPassword" name="pwd" required="" type="password" placeholder="密码">
                <button class="btn btn-lg btn-warning btn-block" type="submit">登录</button>
                <div class="text-center">
                    <span>${msg}</span>
                </div>
            </form>
        </div>
    </div>
</div>
<%@ include file="footer.jsp"%>