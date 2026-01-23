package com.zpark.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 客户反馈处理流程实体类
 */
@Data
public class FeedbackProcess implements Serializable {
   private Integer feedbackId;
   private Integer interactionId;
   private Integer customerId;
   private Integer feedbackContent;
   private Integer processorId;
   private String processResult;
   private Integer customerSatisfaction;
   private LocalDateTime processTime;
   private LocalDateTime createTime;
}
