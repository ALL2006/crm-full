package com.zpark.crm.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class CustomerTag implements Serializable {
    private Integer tagId;
    private Integer customerId;
    private String tagName;
    private LocalDateTime createTime;
}
