package com.zpark.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 业务员实体类
 */
@Data
public class Salesman implements Serializable {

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
