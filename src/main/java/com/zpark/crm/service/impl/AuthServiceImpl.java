package com.zpark.crm.service.impl;

import com.zpark.crm.config.MyBatisConfig;
import com.zpark.crm.dao.SalesmanMapper;
import com.zpark.crm.entity.Salesman;
import com.zpark.crm.service.AuthService;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class AuthServiceImpl implements AuthService {

    /**
     * 登录功能
     * @param username 用户名
     * @param password 密码
     * @return
     *      登录成功返回当前登录的用户数据对象
     *      登录失败返回null
     */
    @Override
    public Salesman login(String username, String password) {
        //1.获取对应的数据层对象
        SqlSession sqlSession = MyBatisConfig.getSqlSession();
        SalesmanMapper mapper = sqlSession.getMapper(SalesmanMapper.class);
        //------------------------------------------------------
        //2.调用数据层方法查询用户信息(根据用户名和密码查询)
        // 不符合条件自然就是null
        Salesman salesmen = mapper.selectByEmployeeNoAndPassword(username, password);

        sqlSession.close();
        return salesmen;
    }
}
