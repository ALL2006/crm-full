package com.zpark.crm.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import javax.servlet.annotation.WebServlet;

/**
 * 客户权益模块
 * - 客户权益查询           /privileges/query    query()
 */
@WebServlet("/privileges/*")
public class PrivilegesServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1. 获取请求路径
        String uri = req.getRequestURI();
        //2. 通过路径判断来分发不同的方法
        switch (uri){
            case "/privileges/query":
                query(req,resp);
                break;
            default:
                resp.sendError(404);
        }
    }
    private void query(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========PrivilegesServlet.query()===========");
    }
}
