package com.zpark.day03.demo01;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class MainClass {
    public static void main(String[] args) throws IOException {
        //1. 加载配置文件到框架里
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        //2. 通过构建器获取SqlSession工厂对象
        SqlSessionFactory sqlSessionFactory = new
                SqlSessionFactoryBuilder().build(inputStream);
        //3. 通过工厂对象获取SqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //========================================================
        // 通过会话找到对应的映射类
        CustomerMapper mapper = sqlSession.getMapper(CustomerMapper.class);

        List<Customer> customers = mapper.selectAll();

        System.out.println(customers);
    }
}
