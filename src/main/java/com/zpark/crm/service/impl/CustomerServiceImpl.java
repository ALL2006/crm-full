package com.zpark.crm.service.impl;

import com.zpark.crm.config.MyBatisConfig;
import com.zpark.crm.dao.CustomerMapper;
import com.zpark.crm.entity.Customer;
import com.zpark.crm.service.CustomerService;
import org.apache.ibatis.session.SqlSession;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

public class CustomerServiceImpl implements CustomerService {

    /**
     * 添加新的客户信息
     */
    @Override
    public void saveCustomer(Customer customer) {
        //1. 获取对应的数据表的操作映射接口
        SqlSession sqlSession = MyBatisConfig.getSqlSession();
        CustomerMapper mapper = sqlSession.getMapper(CustomerMapper.class);
        // 需要数据层的添加支持
        customer.setCreateTime(LocalDateTime.now());
        mapper.insertCustomer(customer);
        sqlSession.close();
    }

    @Override
    public List<Customer> getCustomerList(String name, String phone, Integer sourceChannel) {
        // 获取对应的数据表的操作映射接口
        SqlSession sqlSession = MyBatisConfig.getSqlSession();
        CustomerMapper mapper = sqlSession.getMapper(CustomerMapper.class);
        //-----------------------------------------------------------------
        //1. 声明需要返回的数据变量
        List<Customer> customerList = Collections.emptyList();
        if(name!=null&&!name.isEmpty()){//说明是根据name进行查询
            customerList = mapper.selectLikeName(name);
        }else if(phone!=null&&!phone.isEmpty()){//说明是根据phone进行查询
            customerList=mapper.selectLikePhone(phone);
        }else if(sourceChannel!=null){//说明是根据sourceChannel进行查询
            customerList=mapper.selectBySourceChannel(sourceChannel);
        }else{//说明是查询所有客户信息
            customerList = mapper.selectAll();
        }
        //-----------------------------------------------------------------
        // 关闭SqlSession
        sqlSession.close();

        return customerList;
    }

    @Override
    public List<Customer> getCustomerList(String keyword, Integer customerType, Integer sourceChannel) {
        // 获取对应的数据表的操作映射接口
        SqlSession sqlSession = MyBatisConfig.getSqlSession();
        CustomerMapper mapper = sqlSession.getMapper(CustomerMapper.class);
        //-----------------------------------------------------------------
        //1. 声明需要返回的数据变量
        List<Customer> customerList = Collections.emptyList();
        if(keyword!=null&&!keyword.isEmpty()){//说明是根据name进行查询
            customerList = mapper.selectLikeNameOrPhone(keyword);
        }else if(customerType!=null){//说明是根据phone进行查询
            customerList=mapper.selectByCustomerType(customerType);
        }else if(sourceChannel!=null){//说明是根据sourceChannel进行查询
            customerList=mapper.selectBySourceChannel(sourceChannel);
        }else{//说明是查询所有客户信息
            customerList = mapper.selectAll();
        }
        //-----------------------------------------------------------------
        // 关闭SqlSession
        sqlSession.close();

        return customerList;
    }
}
