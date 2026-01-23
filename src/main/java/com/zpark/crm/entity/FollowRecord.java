package com.zpark.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 客户跟进记录实体类
 */
@Data
public class FollowRecord implements Serializable {
    private Integer followId;
    private Integer customerDemandId;
    private Integer follow_salesmanId;
    private LocalDateTime followTime;
    private Integer followMethod;
    private String followContent;
    private String customerDemand;
    private String followPlan;
    private Integer followStatus;
    private String lossReason;
    private LocalDateTime reminderTime;
    private Integer attachmentUrl;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
