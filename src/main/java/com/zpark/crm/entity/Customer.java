package com.zpark.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 客户实体类
 */
@Data
public class Customer implements Serializable {
    private Integer customerId;
    private String customerName;
    private String phone;
    private String wechat;
    private String email;
    private String industry;
    private Integer customerType;
    private Integer sourceChannel;
    private String region;
    private Integer createSalesmanId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer archiveStatus;
}
