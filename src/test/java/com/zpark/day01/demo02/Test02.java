package com.zpark.day01.demo02;

import com.zpark.day01.demo02.entity.Salesman;

import java.sql.*;

public class Test02 {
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
           //-- 将查询的数据结果字段封装到 Salesman 对象中

            Salesman salesman = new Salesman();
            //--
            int salesmanId = resultSet.getInt("salesman_id");
            salesman.setSalesmanId(salesmanId);
            //-- 封装业务员编号
            salesman.setEmployeeNo(resultSet.getString("employee_no"));
            salesman.setPassword(resultSet.getString("password"));
            salesman.setSalesmanName(resultSet.getString("salesman_name"));
            salesman.setDepartment(resultSet.getString("department"));
            salesman.setContactPhone(resultSet.getString("contact_phone"));
            salesman.setRoleType(resultSet.getInt("role_type"));
            salesman.setAccountStatus(resultSet.getInt("account_status"));
            salesman.setCreateTime(resultSet.getTimestamp("create_time").toLocalDateTime());

            Timestamp updateTime = resultSet.getTimestamp("update_time");
            if (updateTime != null) {
                salesman.setUpdateTime(updateTime.toLocalDateTime());
            }

            //-- 打印输出业务员的信息
            System.out.println(salesman);
        }
        //7. 关闭数据库连接
        statement.close();
        connection.close();
    }
}
