# 无人机管理平台

前后端分离的无人机综合管理系统，支持设备、飞手、飞行任务管理与数据看板。

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端 | Spring Boot 3.2、MyBatis Plus 3.5、MySQL 8 |
| 前端 | Vue 3、Vite 5、Element Plus、Axios |

## 功能模块

- **数据概览**：无人机/任务统计、状态分布
- **无人机管理**：设备 CRUD、电量与状态
- **飞手管理**：飞手档案、执照与等级
- **飞行任务**：任务调度、开始/完成、自动同步无人机状态

## 快速启动

### 1. 数据库

```bash
# 在 MySQL 中执行
sql/schema.sql
```

修改 `backend/src/main/resources/application.yml` 中的数据库账号密码。

### 2. 启动后端

```bash
cd backend
mvn spring-boot:run
```

后端地址：`http://localhost:8080`

### 3. 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端地址：`http://localhost:5173`（已代理 `/api` 到后端）

## 项目结构

```
drone-management-platform/
├── backend/          # Spring Boot API
├── frontend/         # Vue 管理端
├── sql/schema.sql    # 建表与示例数据
└── docs/             # 设计说明
```

## 主要 API

| 模块 | 路径 |
|------|------|
| 看板 | GET `/api/dashboard` |
| 无人机 | `/api/drones` |
| 飞手 | `/api/pilots` |
| 任务 | `/api/missions` |

详细说明见 [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md)。
