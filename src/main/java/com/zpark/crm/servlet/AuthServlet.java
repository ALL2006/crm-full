package com.zpark.crm.servlet;

import com.alibaba.fastjson2.JSON;
import com.zpark.crm.common.R;
import com.zpark.crm.entity.Salesman;
import com.zpark.crm.service.AuthService;
import com.zpark.crm.service.impl.AuthServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 账号管理模块
 * - 登录             /auth/login            login()
 * - 个人修改密码      /auth/changePassword   changePassword()
 * - 管理员重置密码    /auth/resetPassword    resetPassword()
 * ----
 * - 获取当前登录用户的信息    /auth/getLoginUser    getLoginUser()
 */
@WebServlet("/auth/*")
public class AuthServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1. 获取请求路径
        String uri = req.getRequestURI();
        //2. 通过路径判断来分发不同的方法
        switch (uri){
            case "/auth/login":
                login(req,resp);
                break;
            case "/auth/changePassword":
                changePassword(req,resp);
                break;
            case "/auth/resetPassword":
                resetPassword(req,resp);
                break;
            case "/auth/getLoginUser":
                getLoginUser(req,resp);
                break;
            default:
                resp.sendError(404);
        }
    }
    private void login(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========AuthServlet.login()===========");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        AuthService authService = new AuthServiceImpl();
        Salesman login = authService.login(username, password);
        if(login != null){
            //登录成功
            //- 将登录成功的用户信息 保存在Session中
            HttpSession session = req.getSession();
            session.setAttribute("LOGIN_USER", login);
            resp.getWriter().println(R.ok());
        }else{
            //登录失败
            resp.getWriter().println(R.fail());
        }
    }

    private void changePassword(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========AuthServlet.changePassword()===========");
    }

    private void resetPassword(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========AuthServlet.resetPassword()===========");
    }

    private void getLoginUser(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========AuthServlet.getLoginUser()===========");
        HttpSession session = req.getSession();
        Salesman loginUser = (Salesman) session.getAttribute("LOGIN_USER");
        if(loginUser != null){
            resp.getWriter().println(R.ok(loginUser));
        }else{
            resp.getWriter().println(R.fail());
        }
    }
}
