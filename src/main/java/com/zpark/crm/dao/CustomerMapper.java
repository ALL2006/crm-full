package com.zpark.crm.dao;

import com.zpark.crm.entity.Customer;

import java.util.List;

public interface CustomerMapper {

    /**
     * 添加新的客户信息
     * @param customer
     */
    void insertCustomer(Customer customer);

    List<Customer> selectLikeName(String name);

    List<Customer> selectLikePhone(String phone);

    List<Customer> selectBySourceChannel(Integer sourceChannel);

    List<Customer> selectAll();

    List<Customer> selectLikeNameOrPhone(String keyword);

    List<Customer> selectByCustomerType(Integer customerType);
}
