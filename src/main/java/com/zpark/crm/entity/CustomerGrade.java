package com.zpark.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class CustomerGrade implements Serializable {
    private Integer gradeId;
    private Integer customerId;
    private Integer customerGrade;
    private Double transactionAmount;
    private Integer cooperationTimes;
    private String followPriority;
    private String rightsAnnotation;
    private String gradeStandard;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
