package com.zpark.day02.demo02;

import com.zpark.day02.demo02.entity.Salesman;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class MainClass {
    //测试配置Myabits配置是否正确
    public static void main(String[] args) throws IOException {
        //1. 加载配置文件到框架里
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        //2. 通过构建器获取SqlSession工厂对象
        SqlSessionFactory sqlSessionFactory = new
                SqlSessionFactoryBuilder().build(inputStream);
        //3. 通过工厂对象获取SqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //4. 通过SqlSession执行映射
        List<Salesman> salesmanlist = sqlSession.selectList("salesmanMapper.selectAll");
        //5. 获取结果
        salesmanlist.forEach(System.out::println);
        System.out.println("============================");
        Salesman salesman = sqlSession.selectOne( "salesmanMapper.selectById",1);
        System.out.println(salesman);
    }
}
