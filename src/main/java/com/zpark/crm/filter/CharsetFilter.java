package com.zpark.crm.filter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 字符编码过滤器
 * - 字符编码优化，主要针对的是后端接口的字符编码问题
 */
@WebFilter({"/auth/*","/customer/*",
        "/follow/*","/interaction/*",
        "/privileges/*","/statistics/*",
        "/salesman/*"})
public class CharsetFilter extends HttpFilter {
    @Override
    protected void doFilter(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws IOException, ServletException {
        System.out.println("====================CharsetFilter.doFilter()====================");
        //1. 设置请求字符编码
        req.setCharacterEncoding("UTF-8");
        //2. 设置响应字符编码
        res.setCharacterEncoding("UTF-8");
        res.setContentType("text/json;charset=UTF-8");
        //3. 继续执行下一个过滤器
        chain.doFilter(req, res);
    }
}
