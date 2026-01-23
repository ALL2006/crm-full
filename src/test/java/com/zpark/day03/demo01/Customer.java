package com.zpark.day03.demo01;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 客户表的对应实体类型
 */
@Data
public class Customer {
    private Integer customer_id;
    private String customer_name;
    private String phone;
    private String wechat;
    private String email;
    private String industry;
    private Integer customer_type;
    private Integer source_channel;
    private String region;
    private Integer create_salesman_id;
    private LocalDateTime create_time;
    private LocalDateTime update_time;
    private Integer archive_status;
}
