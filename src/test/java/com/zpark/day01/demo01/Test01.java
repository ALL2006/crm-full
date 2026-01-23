package com.zpark.day01.demo01;

import java.sql.*;

public class Test01 {
    /**
     * 准备数据库连接信息的数据
     */
    private static final String URL = "jdbc:mysql://localhost:3306/crm";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        //1. 加载数据库驱动
        // 注意自己的MySQL版本，不同版本的驱动类名不同
            // MySQL 5.x 驱动类名：com.mysql.jdbc.Driver
            // MySQL 8.x 驱动类名：com.mysql.cj.jdbc.Driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        //2. 链接对应数据库服务
        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        //3. 获取语句操作对象
        Statement statement = connection.createStatement();
        //4. 执行SQL语句
        String sql = "select * from sys_salesman";
        ResultSet resultSet = statement.executeQuery(sql);
        //5. 获取返回结果对象
        while (resultSet.next()) {
            String salesmanName = resultSet.getString("salesman_name");
            //6. 将结果展示在控制台
            System.out.println(salesmanName);
        }
        //7. 关闭数据库连接
        statement.close();
        connection.close();
    }
}
