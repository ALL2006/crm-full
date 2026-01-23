package com.zpark.crm.service;

import com.zpark.crm.entity.Salesman;

import java.util.List;

/**
 * 业务员管理服务接口
 *  - 设计需要实现的功能
 */
public interface SalesmanService {

    /**
     * 查询所有业务员列表
     * 要求：销售人员列表查询：管理员可按姓名、工号、部门检索销售人员信息
     */
     List<Salesman> getAllSalesman(String name,String number,String department);
}
