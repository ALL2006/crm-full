package com.zpark.crm.utils;

import com.zpark.crm.config.MyBatisConfig;
import com.zpark.crm.dao.SalesmanMapper;
import com.zpark.crm.entity.Customer;
import com.zpark.crm.entity.Salesman;
import com.zpark.crm.service.CustomerService;
import com.zpark.crm.service.impl.CustomerServiceImpl;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class TestClass {
    public static void main(String[] args) {
        CustomerService service = new CustomerServiceImpl();
        //List<Customer> customerList = service.getCustomerList(null, null, null);
        //System.out.println(customerList);
    }
}
