
# 无人机管理平台

基于 Spring Boot 2.2.x + Vue 3 开发的无人机管理平台，支持SQLite和MySQL数据库切换。

## 技术栈

### 后端
- Java EE 8
- Spring Boot 2.2.13.RELEASE
- Spring Framework 5.2.x
- Apache Shiro 1.7.1
- Apache MyBatis 3.5.9
- Hibernate Validation 6.0.x
- Alibaba Druid 1.2.8

### 前端
- Vue 3
- Bootstrap 4
- Axios

## 项目结构

```
backend/                          # 后端代码
  ├── src/main/java/com/example/drone/
  │   ├── controller/             # REST API 控制器
  │   ├── service/                # 业务逻辑层（接口）
  │   ├── service/impl/           # 业务逻辑层（实现）
  │   ├── mapper/                 # 数据访问层（接口）
  │   ├── entity/                 # 实体类
  │   ├── config/                 # 配置类
  │   ├── interceptor/            # 拦截器
  │   └── DroneManagementApplication.java
  ├── src/main/resources/
  │   ├── mapper/                 # MyBatis XML配置
  │   ├── application.yml         # 应用配置
  │   ├── application-mysql.yml   # MySQL配置
  │   └── schema.sql              # 数据库初始化脚本
  └── pom.xml

frontend/                         # 前端代码
  ├── src/
  │   ├── components/             # Vue组件
  │   ├── App.vue                 # 根组件
  │   └── main.js                 # 入口文件
  ├── index.html
  ├── vite.config.js
  └── package.json
```

## 功能特性

1. **无人机信息管理**
   - 无人机信息录入（AI自动生成部分属性）
   - 无人机信息查询
   - 无人机信息修改
   - 无人机信息删除
   - 无人机搜索

2. **用户管理**
   - 用户注册
   - 用户登录

3. **AI属性生成**
   - 自动生成制造商、分类、重量、载重、描述等属性

## 数据库切换

### 使用SQLite（默认）
```bash
mvn spring-boot:run
```

### 使用MySQL
```bash
mvn spring-boot:run -Dspring.profiles.active=mysql
```

## 启动方式

### 后端
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### 前端
```bash
cd frontend
npm install
npm run dev
```

## API接口

### 无人机管理
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /api/drones | 获取所有无人机 |
| GET | /api/drones/{id} | 获取单个无人机 |
| GET | /api/drones/search?keyword=xxx | 搜索无人机 |
| GET | /api/drones/status/{status} | 按状态筛选 |
| POST | /api/drones | 添加无人机 |
| PUT | /api/drones/{id} | 更新无人机 |
| DELETE | /api/drones/{id} | 删除无人机 |

### 用户管理
| 方法 | 路径 | 描述 |
|------|------|------|
| POST | /api/users/login | 用户登录 |
| POST | /api/users/register | 用户注册 |

## 访问地址

- 前端：http://localhost:3000
- 后端：http://localhost:8080
