package com.zpark.crm.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import javax.servlet.annotation.WebServlet;

/**
 * 跟进记录模块
 * - 新增跟进记录      /follow/add            add()
 * - 跟进状态标记      /follow/status      status()
 * - 跟进时间标记      /follow/time          time()
 * - 展示跟进记录      /follow/list          list()
 */
@WebServlet("/follow/*")
public class FollowServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1. 获取请求路径
        String uri = req.getRequestURI();
        //2. 通过路径判断来分发不同的方法
        switch (uri){
            case "/follow/add":
                add(req,resp);
                break;
            case "/follow/status":
                status(req,resp);
                break;
            case "/follow/time":
                time(req,resp);
                break;
            case "/follow/list":
                list(req,resp);
                break;
            default:
                resp.sendError(404);
        }
    }

    private void add(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========FollowServlet.add()===========");
    }
    private void status(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========FollowServlet.status()===========");
    }
    private void time(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========FollowServlet.time()===========");
    }
    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========FollowServlet.list()===========");
    }
}
