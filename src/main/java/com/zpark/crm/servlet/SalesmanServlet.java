package com.zpark.crm.servlet;

import com.alibaba.fastjson2.JSON;
import com.zpark.crm.common.R;
import com.zpark.crm.entity.Salesman;
import com.zpark.crm.service.SalesmanService;
import com.zpark.crm.service.impl.SalesmanServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 业务员管理
 * - 如果访问其他的路径，返回404错误（资源不存在）
 * - 销售人员信息维护
 * -- 添加        /salesman/add           add()
 * -- 注销        /salesman/remove        remove()
 * -- 修改        /salesman/edit          edit()
 * -- 列表查询     /salesman/list          list()
 *
 */

@WebServlet("/salesman/*")
public class SalesmanServlet extends HttpServlet {
    // 声明所需要的业务层对象
    private SalesmanService  salesmanService = new SalesmanServiceImpl();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1. 获取请求路径
        String uri = req.getRequestURI();
        //2. 通过路径判断来分发不同的方法
        switch (uri){
            case "/salesman/add":
                add(req,resp);
                break;
            case "/salesman/remove":
                remove(req,resp);
                break;
            case "/salesman/edit":
                edit(req,resp);
                break;
            case "/salesman/list":
                list(req,resp);
                break;
            default:
                resp.sendError(404);
        }
    }

    private void add(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========SalesmanServlet.add()===========");
    }

    private void remove(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========SalesmanServlet.remove()===========");
    }

    private void edit(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========SalesmanServlet.edit()===========");
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========SalesmanServlet.list()===========");
        //1. 获取用户提交的信息
        String name = req.getParameter("name");
        String number = req.getParameter("number");
        String department = req.getParameter("department");
        //2. 调用业务层方法来处理功能
        List<Salesman> allSalesman = salesmanService.getAllSalesman(name, number, department);
        //3. 返回处理结果
        resp.getWriter().write(R.ok(allSalesman));
    }
}
