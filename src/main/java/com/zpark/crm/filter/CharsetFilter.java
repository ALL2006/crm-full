package com.zpark.crm.filter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 字符编码过滤器
 * - 统一设置请求和响应的字符编码为 UTF-8
 */
public class CharsetFilter extends HttpFilter {
    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {
        //1. 设置请求字符编码
        req.setCharacterEncoding("UTF-8");
        //2. 设置响应字符编码
        res.setCharacterEncoding("UTF-8");
        //3. 设置响应内容类型
        res.setContentType("text/html;charset=UTF-8");
        //4. 继续执行下一个过滤器
        chain.doFilter(req, res);
    }
}
