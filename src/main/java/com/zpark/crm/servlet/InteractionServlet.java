package com.zpark.crm.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 客户交互模块
 * - 客户交互记录新增           /interaction/add    add()
 * - 客户反馈情况记录           /interaction/feedback    feedback()
 * - 客户满意度记录            /interaction/satisfaction    satisfaction()
 * - 客户记录信息详情           /interaction/detail    detail()
 * - 客户交互记录列表           /interaction/list    list()
 */
@WebServlet("/interaction/*")
public class InteractionServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1. 获取请求路径
        String uri = req.getRequestURI();
        //2. 通过路径判断来分发不同的方法
        switch (uri){
            case "/interaction/add":
                add(req,resp);
                break;
            case "/interaction/feedback":
                feedback(req,resp);
                break;
            case "/interaction/satisfaction":
                satisfaction(req,resp);
                break;
            case "/interaction/detail":
                detail(req,resp);
                break;
            case "/interaction/list":
                list(req,resp);
                break;
            default:
                resp.sendError(404);
        }
    }
    private void add(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========InteractionServlet.add()===========");
    }
    private void feedback(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========InteractionServlet.feedback()===========");
    }
    private void satisfaction(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========InteractionServlet.satisfaction()===========");
    }
    private void detail(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========InteractionServlet.detail()===========");
    }
    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========InteractionServlet.list()===========");
    }
}
