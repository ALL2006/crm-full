package com.zpark.crm.dao;

import com.zpark.crm.entity.Salesman;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SalesmanMapper {
    /**
     * 根据业务员姓名模糊查询业务员列表
     * @param name 业务员姓名
     * @return 业务员列表
     */
    List<Salesman> selectLikeName(String name);

    List<Salesman> selectByEmployeeNo(String number);

    List<Salesman> selectByDepartment(String department);

    List<Salesman> selectAll();

    Salesman selectByEmployeeNoAndPassword(@Param("username") String username, @Param("password") String password);
}
