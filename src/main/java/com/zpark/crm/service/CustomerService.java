package com.zpark.crm.service;

import com.zpark.crm.dao.CustomerMapper;
import com.zpark.crm.entity.Customer;

import java.util.List;

public interface CustomerService {
    /**
     * 添加新的客户信息
     */
    void saveCustomer(Customer customer);

    /**
     * 获取所有客户信息
     * @return
     */
    List<Customer> getCustomerList(String name,String phone,Integer sourceChannel);

    List<Customer> getCustomerList(String keyword, Integer customerType, Integer sourceChannel);
}
