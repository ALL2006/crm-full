package com.zpark.day01.demo02.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 业务员实体类
 * - 对应数据库的列字段，用于存储业务员的相关信息。
 * - 【回顾】面相对象对数据进行封装并通过getter/setter方法进行访问。
 */
@Data
public class Salesman {
    private Integer salesmanId;
    private String employeeNo;
    private String password;
    private String salesmanName;
    private String department;
    private String contactPhone;
    private Integer roleType;
    private Integer accountStatus;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

}
