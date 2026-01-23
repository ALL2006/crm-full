package com.zpark.crm.service;

import com.zpark.crm.entity.Salesman;

public interface AuthService {
    /**
     * 登录功能
     * @param username 用户名
     * @param password 密码
     * @return
     *      登录成功返回当前登录的用户数据对象
     *      登录失败返回null
     */
    Salesman login(String username, String password);
}
