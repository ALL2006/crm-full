package com.zpark.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 操作日志实体类
 */
@Data
public class OperationLog implements Serializable {
    private Integer logId;
    private Integer operatorId;
    private String operatorName;
    private String operationModule;
    private String operationType;
    private String operationContent;
    private String operationIp;
    private LocalDateTime operationTime;
    private Integer operationStatus;
}
