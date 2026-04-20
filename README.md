# 学生签到系统

基于 Spring Boot 的学生签到管理系统。

## 功能

- **学生管理**: 录入、修改、删除、查询学生信息
- **教师管理**: 教师登录、管理员操作
- **签到功能**: 学生扫码/输入学号签到
- **签到记录**: 教师查看、修改签到记录

## 技术栈

- Spring Boot 3.2.3
- Spring Data JPA / MyBatis-Plus
- MySQL
- Lombok
- Maven

## 快速开始

### 1. 创建数据库

```sql
CREATE DATABASE signin_db DEFAULT CHARACTER SET utf8mb4;
```

### 2. 修改配置

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/signin_db?useUnicode=true&characterEncoding=utf-8
    username: root
    password: your_password
```

### 3. 启动项目

```bash
mvn spring-boot:run
```

服务运行在 http://localhost:8080

## API 接口

### 学生接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/students | 添加学生 |
| PUT | /api/students/{id} | 修改学生 |
| DELETE | /api/students/{id} | 删除学生 |
| GET | /api/students/{id} | 获取学生 |
| GET | /api/students | 获取所有学生 |
| GET | /api/students/search?keyword=xxx | 搜索学生 |
| GET | /api/students/class/{className} | 按班级获取 |

### 教师接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/teachers/login | 教师登录 |
| POST | /api/teachers | 添加教师 |
| PUT | /api/teachers/{id} | 修改教师 |
| GET | /api/teachers/{id} | 获取教师 |

### 签到记录接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/sign-records/sign-in | 学生签到 |
| PUT | /api/sign-records/{id} | 修改签到记录 |
| GET | /api/sign-records/date/{date} | 按日期查询 |
| GET | /api/sign-records/class/{className} | 按班级查询 |
| GET | /api/sign-records/student/{studentId} | 学生签到记录 |
| GET | /api/sign-records/search?keyword=xxx | 搜索签到记录 |

## 数据模型

### Student (学生)

```json
{
  "id": 1,
  "studentNo": "2024001",
  "name": "张三",
  "className": "计算机1班",
  "phone": "13800138000"
}
```

### Teacher (教师)

```json
{
  "id": 1,
  "username": "teacher1",
  "password": "123456",
  "name": "李老师",
  "phone": "13900139000"
}
```

### SignRecord (签到记录)

```json
{
  "id": 1,
  "studentId": 1,
  "studentNo": "2024001",
  "studentName": "张三",
  "className": "计算机1班",
  "signTime": "2024-01-15T08:30:00",
  "status": "SIGNED_IN",
  "remark": "正常",
  "operatorId": 1,
  "operatorName": "李老师"
}
```
