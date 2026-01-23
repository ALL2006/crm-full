package com.zpark.day02.demo03;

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





        // 4. 创建传入的Java数据对象
        Customer customer = new Customer();
        customer.setCustomer_name("测试修改01");

        customer.setCustomer_id(8);
        // 5. 调用映射语句
        // int insert = sqlSession.insert("customerMapper.save", customer);
        sqlSession.delete("customerMapper.remove", customer);
        sqlSession.commit();
    }
}
