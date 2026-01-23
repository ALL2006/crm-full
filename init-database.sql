-- =============================================
-- CRM-SYSTEM 数据库初始化脚本
-- 创建时间: 2026-01-23
-- 说明: 包含所有表结构定义和初始测试数据
-- =============================================

-- 1. 创建数据库
DROP DATABASE IF EXISTS `crm`;
CREATE DATABASE `crm` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `crm`;

-- =============================================
-- 2. 销售人员表 (sys_salesman)
-- =============================================
DROP TABLE IF EXISTS `sys_salesman`;
CREATE TABLE `sys_salesman` (
    `salesman_id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '销售人员ID',
    `employee_no` VARCHAR(50) NOT NULL UNIQUE COMMENT '员工编号',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `salesman_name` VARCHAR(50) NOT NULL COMMENT '销售人员姓名',
    `department` VARCHAR(50) COMMENT '部门',
    `contact_phone` VARCHAR(20) COMMENT '联系电话',
    `role_type` INT DEFAULT 2 COMMENT '角色类型: 1-管理员, 2-普通销售人员',
    `account_status` INT DEFAULT 1 COMMENT '账户状态: 0-禁用, 1-启用',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='销售人员表';

-- =============================================
-- 3. 客户表 (crm_customer)
-- =============================================
DROP TABLE IF EXISTS `crm_customer`;
CREATE TABLE `crm_customer` (
    `customer_id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '客户ID',
    `customer_name` VARCHAR(100) NOT NULL COMMENT '客户名称',
    `phone` VARCHAR(20) COMMENT '电话',
    `wechat` VARCHAR(50) COMMENT '微信',
    `email` VARCHAR(100) COMMENT '邮箱',
    `industry` VARCHAR(50) COMMENT '行业',
    `customer_type` INT DEFAULT 1 COMMENT '客户类型: 1-潜在客户, 2-意向客户, 3-成交客户',
    `source_channel` INT DEFAULT 1 COMMENT '来源渠道: 1-线上推广, 2-电话营销, 3-客户转介绍, 4-其他',
    `region` VARCHAR(50) COMMENT '地区',
    `create_salesman_id` INT COMMENT '创建人ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    `archive_status` INT DEFAULT 0 COMMENT '归档状态: 0-正常, 1-已归档',
    FOREIGN KEY (`create_salesman_id`) REFERENCES `sys_salesman`(`salesman_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户表';

-- =============================================
-- 4. 客户标签表 (crm_customer_tag)
-- =============================================
DROP TABLE IF EXISTS `crm_customer_tag`;
CREATE TABLE `crm_customer_tag` (
    `tag_id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '标签ID',
    `customer_id` INT NOT NULL COMMENT '客户ID',
    `tag_name` VARCHAR(50) NOT NULL COMMENT '标签名称',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (`customer_id`) REFERENCES `crm_customer`(`customer_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户标签表';

-- =============================================
-- 5. 客户等级表 (crm_customer_grade)
-- =============================================
DROP TABLE IF EXISTS `crm_customer_grade`;
CREATE TABLE `crm_customer_grade` (
    `grade_id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '等级ID',
    `customer_id` INT NOT NULL COMMENT '客户ID',
    `customer_grade` INT DEFAULT 1 COMMENT '客户等级: 1-普通, 2-重要, 3-VIP',
    `transaction_amount` DECIMAL(10,2) DEFAULT 0.00 COMMENT '交易金额',
    `cooperation_times` INT DEFAULT 0 COMMENT '合作次数',
    `follow_priority` VARCHAR(20) COMMENT '跟进优先级',
    `rights_annotation` VARCHAR(200) COMMENT '权益说明',
    `grade_standard` VARCHAR(200) COMMENT '等级标准',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`customer_id`) REFERENCES `crm_customer`(`customer_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户等级表';

-- =============================================
-- 6. 客户交互记录表 (crm_interaction_record)
-- =============================================
DROP TABLE IF EXISTS `crm_interaction_record`;
CREATE TABLE `crm_interaction_record` (
    `interaction_id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '交互记录ID',
    `customer_id` INT NOT NULL COMMENT '客户ID',
    `interaction_salesman_id` INT COMMENT '交互销售人员ID',
    `interaction_type` INT COMMENT '交互类型: 1-电话, 2-邮件, 3-微信, 4-面谈, 5-其他',
    `interaction_content` TEXT COMMENT '交互内容',
    `interaction_time` DATETIME COMMENT '交互时间',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (`customer_id`) REFERENCES `crm_customer`(`customer_id`) ON DELETE CASCADE,
    FOREIGN KEY (`interaction_salesman_id`) REFERENCES `sys_salesman`(`salesman_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户交互记录表';

-- =============================================
-- 7. 跟进记录表 (crm_follow_record)
-- =============================================
DROP TABLE IF EXISTS `crm_follow_record`;
CREATE TABLE `crm_follow_record` (
    `follow_id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '跟进记录ID',
    `customer_demand_id` INT COMMENT '客户需求ID',
    `follow_salesman_id` INT COMMENT '跟进人ID',
    `follow_time` DATETIME COMMENT '跟进时间',
    `follow_method` INT COMMENT '跟进方式: 1-电话, 2-微信, 3-邮件, 4-上门, 5-其他',
    `follow_content` TEXT COMMENT '跟进内容',
    `customer_demand` VARCHAR(200) COMMENT '客户需求',
    `follow_plan` TEXT COMMENT '跟进计划',
    `follow_status` INT DEFAULT 1 COMMENT '跟进状态: 1-待跟进, 2-跟进中, 3-已完成, 4-已流失',
    `loss_reason` VARCHAR(200) COMMENT '流失原因',
    `reminder_time` DATETIME COMMENT '提醒时间',
    `attachment_url` VARCHAR(200) COMMENT '附件地址',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (`follow_salesman_id`) REFERENCES `sys_salesman`(`salesman_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='跟进记录表';

-- =============================================
-- 8. 反馈处理表 (crm_feedback_process)
-- =============================================
DROP TABLE IF EXISTS `crm_feedback_process`;
CREATE TABLE `crm_feedback_process` (
    `feedback_id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '反馈ID',
    `interaction_id` INT COMMENT '交互记录ID',
    `customer_id` INT NOT NULL COMMENT '客户ID',
    `feedback_content` INT COMMENT '反馈内容ID',
    `processor_id` INT COMMENT '处理人ID',
    `process_result` TEXT COMMENT '处理结果',
    `customer_satisfaction` INT COMMENT '客户满意度: 1-不满意, 2-一般, 3-满意, 4-非常满意',
    `process_time` DATETIME COMMENT '处理时间',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    FOREIGN KEY (`interaction_id`) REFERENCES `crm_interaction_record`(`interaction_id`),
    FOREIGN KEY (`customer_id`) REFERENCES `crm_customer`(`customer_id`),
    FOREIGN KEY (`processor_id`) REFERENCES `sys_salesman`(`salesman_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='反馈处理表';

-- =============================================
-- 9. 操作日志表 (crm_operation_log)
-- =============================================
DROP TABLE IF EXISTS `crm_operation_log`;
CREATE TABLE `crm_operation_log` (
    `log_id` INT AUTO_INCREMENT PRIMARY KEY COMMENT '日志ID',
    `operator_id` INT COMMENT '操作人ID',
    `operator_name` VARCHAR(50) COMMENT '操作人姓名',
    `operation_module` VARCHAR(50) COMMENT '操作模块',
    `operation_type` VARCHAR(20) COMMENT '操作类型: 新增/修改/删除/查询',
    `operation_content` TEXT COMMENT '操作内容',
    `operation_ip` VARCHAR(50) COMMENT '操作IP',
    `operation_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
    `operation_status` INT DEFAULT 1 COMMENT '操作状态: 0-失败, 1-成功',
    FOREIGN KEY (`operator_id`) REFERENCES `sys_salesman`(`salesman_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

-- =============================================
-- 10. 初始化测试数据
-- =============================================

-- 插入默认销售人员 (密码: 123456)
INSERT INTO `sys_salesman` (`employee_no`, `password`, `salesman_name`, `department`, `contact_phone`, `role_type`, `account_status`) VALUES
('admin', '123456', '系统管理员', '管理部', '13800138000', 1, 1),
('sale001', '123456', '张三', '销售一部', '13800138001', 2, 1),
('sale002', '123456', '李四', '销售二部', '13800138002', 2, 1),
('sale003', '123456', '王五', '销售三部', '13800138003', 2, 1);

-- 插入测试客户数据
INSERT INTO `crm_customer` (`customer_name`, `phone`, `wechat`, `email`, `industry`, `customer_type`, `source_channel`, `region`, `create_salesman_id`) VALUES
('阿里巴巴集团', '0571-88888888', 'alibaba_wx', 'contact@alibaba.com', '互联网', 3, 1, '杭州', 1),
('腾讯科技', '0755-88888888', 'tencent_wx', 'contact@tencent.com', '互联网', 2, 2, '深圳', 2),
('华为技术', '0755-66666666', 'huawei_wx', 'contact@huawei.com', '通信', 3, 3, '深圳', 1),
('字节跳动', '010-88888888', 'bytedance_wx', 'contact@bytedance.com', '互联网', 2, 1, '北京', 3),
('京东集团', '010-66666666', 'jd_wx', 'contact@jd.com', '电商', 3, 2, '北京', 2);

-- 插入客户标签
INSERT INTO `crm_customer_tag` (`customer_id`, `tag_name`) VALUES
(1, 'VIP客户'),
(1, '重点跟进'),
(2, '潜在客户'),
(3, '战略合作伙伴'),
(4, '高意向'),
(5, '已成交');

-- 插入客户等级
INSERT INTO `crm_customer_grade` (`customer_id`, `customer_grade`, `transaction_amount`, `cooperation_times`, `follow_priority`, `rights_annotation`, `grade_standard`) VALUES
(1, 3, 500000.00, 10, '高', '专属客服、优先响应', '交易金额>30万'),
(2, 2, 100000.00, 3, '中', '快速响应', '交易金额10-30万'),
(3, 3, 800000.00, 15, '高', '专属团队、定制服务', '交易金额>50万'),
(4, 2, 50000.00, 1, '中', '标准服务', '交易金额5-10万'),
(5, 3, 600000.00, 8, '高', '专属客服', '交易金额>30万');

-- 插入交互记录
INSERT INTO `crm_interaction_record` (`customer_id`, `interaction_salesman_id`, `interaction_type`, `interaction_content`, `interaction_time`) VALUES
(1, 2, 1, '电话沟通了合作意向，客户对新产品感兴趣', '2026-01-20 10:00:00'),
(1, 2, 4, '上门拜访，演示了产品Demo，客户反馈良好', '2026-01-21 14:00:00'),
(2, 3, 2, '发送了产品资料邮件，等待客户反馈', '2026-01-22 09:00:00'),
(3, 1, 1, '电话回访，了解客户使用情况', '2026-01-23 11:00:00'),
(4, 3, 3, '微信沟通了初步需求', '2026-01-23 15:00:00');

-- 插入跟进记录
INSERT INTO `crm_follow_record` (`customer_demand_id`, `follow_salesman_id`, `follow_time`, `follow_method`, `follow_content`, `customer_demand`, `follow_plan`, `follow_status`) VALUES
(1, 2, '2026-01-20 10:00:00', 1, '初步沟通了解需求', '需要云服务解决方案', '下周安排技术对接', 2),
(1, 2, '2026-01-21 14:00:00', 4, '现场演示产品功能', '需要定制化开发', '准备方案报价', 2),
(2, 3, '2026-01-22 09:00:00', 2, '发送合作方案', '咨询产品价格', '三天内电话跟进', 1),
(3, 1, '2026-01-23 11:00:00', 1, '老客户回访', '售后服务需求', '安排技术支持', 3);

-- 插入反馈处理
INSERT INTO `crm_feedback_process` (`interaction_id`, `customer_id`, `processor_id`, `process_result`, `customer_satisfaction`, `process_time`) VALUES
(1, 1, 2, '已安排技术团队对接，下周进行详细沟通', 3, '2026-01-20 16:00:00'),
(2, 1, 2, 'Demo演示成功，客户表示满意', 4, '2026-01-21 17:00:00'),
(4, 3, 1, '问题已解决，客户满意度较高', 3, '2026-01-23 12:00:00');

-- =============================================
-- 初始化完成
-- =============================================
SELECT 'Database initialization completed successfully!' AS message;
SELECT COUNT(*) AS salesman_count FROM sys_salesman;
SELECT COUNT(*) AS customer_count FROM crm_customer;
SELECT COUNT(*) AS interaction_count FROM crm_interaction_record;
SELECT COUNT(*) AS follow_count FROM crm_follow_record;
