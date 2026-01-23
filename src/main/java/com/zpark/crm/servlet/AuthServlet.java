package com.zpark.crm.servlet;

import com.zpark.crm.common.R;
import com.zpark.crm.entity.Salesman;
import com.zpark.crm.service.AuthService;
import com.zpark.crm.service.impl.AuthServiceImpl;

import javax.servlet.ServletException;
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
public class AuthServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1. 获取请求路径
        String uri = req.getRequestURI();
        //2. 通过路径判断来分发不同的方法
        switch (uri){