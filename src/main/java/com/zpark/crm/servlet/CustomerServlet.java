package com.zpark.crm.servlet;

import com.alibaba.fastjson2.JSON;
import com.zpark.crm.common.R;
import com.zpark.crm.entity.Customer;
import com.zpark.crm.service.CustomerService;
import com.zpark.crm.service.impl.CustomerServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 客户管理模块
 * - 添加客户             /customer/add          add()
 * - 修改客户             /customer/edit       edit()
 * - 删除客户             /customer/remove       remove()
 * - 查询客户列表          /customer/list         list()    PS: 多维度的查询方式都通过该接口实现
 *
 * - 添加客户的标签        /customer/addTag       addTag()
 * - 修改客户的标签        /customer/updateTag    updateTag()
 * - 删除客户的标签        /customer/deleteTag    deleteTag()
 */
@WebServlet("/customer/*")
public class CustomerServlet extends HttpServlet {

    private CustomerService customerService = new CustomerServiceImpl();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //1. 获取请求路径
        String uri = req.getRequestURI();
        //2. 通过路径判断来分发不同的方法
        switch (uri){
            case "/customer/add":
                add(req, resp);
                break;
            case "/customer/edit":
                edit(req, resp);
                break;
            case "/customer/remove":
                remove(req, resp);
                break;
            case "/customer/list":
                list(req, resp);
                break;
            case "/customer/addTag":
                addTag(req, resp);
                break;
            case "/customer/updateTag":
                updateTag(req, resp);
                break;
            case "/customer/deleteTag":
                deleteTag(req, resp);
                break;
            default:
                resp.sendError(HttpServletResponse.SC_NOT_FOUND);
                break;
        }
    }

    private void add(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========CustomerServlet.add()===========");
        //1.获取用户提交数据
        //2.1 从请求参数中获取客户信息
        String customerName = req.getParameter("customerName");
        String phone = req.getParameter("phone");

        String wechat = req.getParameter("phone");
        String email = req.getParameter("email");
        String industry = req.getParameter("industry");
        String region = req.getParameter("region");

        Integer customerType = Integer.parseInt(req.getParameter("customerType"));
        Integer sourceChannel = Integer.parseInt(req.getParameter("sourceChannel"));

        Integer createSalesmanId = Integer.parseInt(req.getParameter("salesmanId"));
        //2.2 封装客户对象
        Customer customer = new Customer();
        customer.setCustomerName(customerName);
        customer.setPhone(phone);
        customer.setWechat(wechat);
        customer.setEmail(email);
        customer.setIndustry(industry);
        customer.setCustomerType(customerType);
        customer.setSourceChannel(sourceChannel);
        customer.setRegion(region);
        customer.setCreateSalesmanId(createSalesmanId);
        //2.调用业务方法完成功能
        customerService.saveCustomer(customer);
        //3.返回响应结果
        resp.getWriter().write(R.ok());
    }

    private void remove(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========CustomerServlet.remove()===========");
    }

    private void edit(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========CustomerServlet.edit()===========");
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========CustomerServlet.list()===========");
        //1. 获取用户提交数据
        String keyword = req.getParameter("keyword");
        String customerTypeStr = req.getParameter("customerType");
        String sourceChannelStr = req.getParameter("sourceChannel");
        Integer customerType = null;
        Integer sourceChannel = null;
        if(customerTypeStr!=null&&!customerTypeStr.isEmpty()){//校验用户提交的参数 避免出现代码错误
            customerType = Integer.parseInt(req.getParameter("customerType"));
        }
        if(sourceChannelStr!=null&&!sourceChannelStr.isEmpty()){//校验用户提交的参数 避免出现代码错误
            sourceChannel = Integer.parseInt(req.getParameter("sourceChannel"));
        }

        //2. 调用业务方法完成功能
        List<Customer> customerList = customerService.getCustomerList(keyword, customerType, sourceChannel);
        //3. 返回响应结果
        resp.getWriter().write(R.ok(customerList));
    }

    private void addTag(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========CustomerServlet.addTag()===========");
    }

    private void updateTag(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========CustomerServlet.updateTag()===========");
    }

    private void deleteTag(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("===========CustomerServlet.deleteTag()===========");
    }

}
