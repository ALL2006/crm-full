package com.zpark.day01.demo03;

import java.sql.*;
import java.util.Scanner;

public class Test03 {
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
        Class.forName("com.mysql.jdbc.Driver");
        //2. 链接对应数据库服务
        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        //3. 获取语句操作对象
        Statement statement = connection.createStatement();
        //4. 执行SQL语句
        //-------------------------------------------------------
        // 控制台输入工具
        String username,password;
        Scanner scanner = new Scanner(System.in);
        System.out.println("输入用户名：");
        username = scanner.nextLine();
        System.out.println("输入密码：");
        password = scanner.nextLine();

        String sql = "select * from sys_salesman where employee_no = '"+username+"' and password = '"+password+"'";
        System.out.println("SQL语句："+sql);
        ResultSet resultSet = statement.executeQuery(sql);
        //5. 获取返回结果对象
        while (resultSet.next()) {
            //6. 将结果展示在控制台
            //6. 将结果展示在控制台
            System.out.println(resultSet.getString("salesman_name"));
        }
        //7. 关闭数据库连接
        statement.close();
        connection.close();
    }
}
