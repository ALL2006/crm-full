package com.zpark.crm.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import javax.servlet.annotation.WebServlet;

/**
 * 统计分析模块
 * - 客户数量统计           /statistics/customerCount    customerCount()
 * - 客户跟进情况的统计分析   /statistics/followStatus    followStatus()
 * - 客户的性别统计分析       /statistics/gender    gender()
 */
@WebServlet("/statistics/*")
public class StatisticsServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1. 获取请求路径
        String uri = req.getRequestURI();
        //2. 通过路径判断来分发不同的方法
        switch (uri){
            case "/statistics/customerCount":
                customerCount(req,resp);
                break;
            case "/statistics/followStatus":
                followStatus(req,resp);
                break;
            case "/statistics/gender":
                gender(req,resp);
                break;
            default:
                resp.sendError(404);
        }
    }

    private void customerCount(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========StatisticsServlet.customerCount()===========");
    }
    private void followStatus(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========StatisticsServlet.followStatus()===========");
    }
    private void gender(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========StatisticsServlet.gender()===========");
    }
}
