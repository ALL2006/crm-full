package com.zpark.day03.demo01;

import java.util.List;

public interface CustomerMapper {

    List<Customer> selectAll();

    void remove(Integer customerId);
}
