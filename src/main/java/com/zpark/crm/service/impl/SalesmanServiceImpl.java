package com.zpark.crm.service.impl;

import com.zpark.crm.config.MyBatisConfig;
import com.zpark.crm.dao.SalesmanMapper;
import com.zpark.crm.entity.Salesman;
import com.zpark.crm.service.SalesmanService;
import org.apache.ibatis.session.SqlSession;

import java.util.Collections;
import java.util.List;

public class SalesmanServiceImpl implements SalesmanService {


    @Override
    public List<Salesman> getAllSalesman(String name, String number, String department) {
        /**
         *  实现获取所有业务员列表的功能
         *  要求：销售人员列表查询：管理员可按姓名、工号、部门检索销售人员信息
         *  注意：查询条件可以为空，为空时表示查询所有业务员
         *  注意：每一个条件都属于独立的行为（三个条件不会同时存在）
         *  ---
         */

        SqlSession sqlSession = MyBatisConfig.getSqlSession();
        SalesmanMapper salesmanMapper = sqlSession.getMapper(SalesmanMapper.class);

        List<Salesman> result = null;

        if(name!=null && !name.isEmpty()){  //1. 处理姓名查询条件
            //根据姓名查询业务员列表
            result = salesmanMapper.selectLikeName(name);
        }else if(number!=null && !number.isEmpty()){  //2. 处理工号查询条件
            //根据工号查询业务员列表
            result =salesmanMapper.selectByEmployeeNo(number);
        }else if(department!=null && !department.isEmpty()){ //3. 处理部门查询条件
            //根据部门查询业务员列表
            result = salesmanMapper.selectByDepartment(department);
        }else{
            result = salesmanMapper.selectAll();
        }

        sqlSession.close();
        return result;
    }
}
