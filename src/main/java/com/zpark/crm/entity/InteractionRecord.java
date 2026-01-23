package com.zpark.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 客户交互记录实体类
 */
@Data
public class InteractionRecord implements Serializable {

    private Integer interactionId;
    private Integer customerId;
    private Integer interactionSalesmanId;
    private Integer interactionType;
    private String interactionContent;
    private LocalDateTime interactionTime;
    private LocalDateTime createTime;

}


