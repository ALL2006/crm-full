# CRM-SYSTEM 项目部署指南

## 一、在克隆代码后首次启动

### 1. 数据库初始化

```bash
# 登录 MySQL
mysql -u root -p

# 执行初始化脚本
source /path/to/init-database.sql
```

或直接在命令行执行：
```bash
mysql -u root -p < init-database.sql
```

### 2. 修改数据库密码

编辑 `src/main/resources/mybatis-config.xml`，修改第 22 行的密码：

```xml
<property name="password" value="你的MySQL密码"/>
```

### 3. IntelliJ IDEA 配置

1. 打开项目
2. 配置 Maven（IDEA 会自动识别）
3. 等待依赖下载完成

### 4. 配置 Tomcat

1. Run -> Edit Configurations
2. 添加 Tomcat Server -> Local
3. 配置 Deployment：选择 `crm:war exploded`
4. 设置 Context path 为 `/`
5. 端口默认 8080

### 5. 启动项目

1. 点击 Run 按钮
2. 访问：`http://localhost:8080`

---

## 二、默认账户信息

| 员工编号 | 密码 | 角色 |
|---------|------|-----|
| admin | 123456 | 管理员 |
| sale001 | 123456 | 销售人员 |
| sale002 | 123456 | 销售人员 |
| sale003 | 123456 | 销售人员 |

---

## 三、数据库结构说明

| 表名 | 说明 |
|------|-----|
| sys_salesman | 销售人员表 |
| crm_customer | 客户表 |
| crm_customer_tag | 客户标签表 |
| crm_customer_grade | 客户等级表 |
| crm_interaction_record | 交互记录表 |
| crm_follow_record | 跟进记录表 |
| crm_feedback_process | 反馈处理表 |
| crm_operation_log | 操作日志表 |

---

## 四、常见问题

### 问题1：数据库连接失败
检查 `mybatis-config.xml` 中的用户名和密码是否正确。

### 问题2：表不存在
确保已执行 `init-database.sql` 初始化脚本。

### 问题3：端口冲突
修改 Tomcat 端口为其他值（如 8081）。

---

## 五、Git 初始化（如需提交代码）

```bash
git init
git add .
git commit -m "Initial commit with database script"
git remote add origin <你的仓库地址>
git push -u origin main
```
