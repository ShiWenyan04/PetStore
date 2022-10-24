package com.example.servlet;

import com.example.dao.PetDao;
import com.example.domain.Pet;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/IndexServlet")
public class IndexServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //1.获取请求参数（本次请求处理中无参数）

        //2.使用模型（M）中的类执行业务方法，获取业务数据
        PetDao petDao = new PetDao();
        List<Pet> petList = petDao.getNewList();
        //3.将数据传递给视图（V）并展示（请求转发，浏览器的URL无变化）
        request.setAttribute("petList",petList);
        request.getRequestDispatcher("/index_plus.jsp").forward(request,response);
        //3.将数据传递给视图（V）并展示（重定向，浏览器的URL变化）
//        request.getSession().setAttribute("petList",petList);
//        response.sendRedirect(request.getContextPath()+"/index.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doGet(request, response);
    }
}
