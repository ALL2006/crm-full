package com.zpark.day04.demo01;

import com.alibaba.fastjson2.JSON;
import com.zpark.day02.demo02.entity.Salesman;

public class MainClass {
    public static void main(String[] args) {
        Salesman salesman = new Salesman();
        salesman.setSalesmanId(1001);
        salesman.setEmployeeNo("001");
        salesman.setPassword("123456");
        salesman.setSalesmanName("张三");
        salesman.setDepartment("销售部");
        salesman.setContactPhone("13800000000");
        salesman.setRoleType(1);
        salesman.setAccountStatus(1);
        System.out.println("===============基本输出：toString");
        System.out.println(salesman);
        //
        String jsonString = JSON.toJSONString(salesman);
        System.out.println("===============JSON字符串输出");
        System.out.println(jsonString);
    }
}
