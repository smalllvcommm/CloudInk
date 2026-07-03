# CloudInk 云墨博客系统

基于 Spring Boot + Vue 3 构建的现代化文章管理系统。

## 技术栈

### 后端技术栈

| 技术 | 版本 | 描述 |
|------|------|------|
| Java | 17 | 编程语言 |
| Spring Boot | 3.1.2 | 后端框架 |
| MyBatis-Plus | 3.5.3.1 | ORM框架 |
| MySQL | 8.0+ | 关系型数据库 |
| Redis | 6.0+ | 缓存数据库 |
| Spring Security | 6.x | 安全框架 |
| JWT | 4.3.0 | 身份认证 |
| SpringDoc OpenAPI | 2.1.0 | API文档 |
| Lombok | 1.18.42 | 简化代码 |

### 前端技术栈

| 技术 | 版本 | 描述 |
|------|------|------|
| Vue | 3.4.19 | 前端框架 |
| TypeScript | 5.3.3 | 类型检查 |
| Vite | 5.0.12 | 构建工具 |
| Vue Router | 4.2.5 | 路由管理 |
| Pinia | 2.1.7 | 状态管理 |
| Axios | 1.6.5 | HTTP客户端 |
| Font Awesome | 6.5.1 | 图标库 |

## 环境要求

### 基础环境

- **JDK**: 17 或更高版本
- **Maven**: 3.8+
- **Node.js**: 18+
- **MySQL**: 8.0+
- **Redis**: 6.0+

### 开发工具

- **IDE**: IntelliJ IDEA / Eclipse / VS Code
- **构建工具**: Maven (后端) / npm (前端)

## 项目结构

```
CloudInk/
├── backend/                    # 后端服务
│   ├── src/main/java/
│   │   └── com/cloudink/backend/
│   │       ├── controller/     # REST API 控制器
│   │       ├── service/        # 业务逻辑层
│   │       ├── mapper/         # 数据访问层
│   │       ├── entity/         # 实体类
│   │       ├── dto/            # 数据传输对象
│   │       ├── config/         # 配置类
│   │       ├── util/           # 工具类
│   │       └── CloudInkApplication.java
│   ├── src/main/resources/
│   │   ├── mapper/             # MyBatis XML 映射文件
│   │   ├── application.yml     # 主配置文件
│   │   └── application-dev.yml # 开发环境配置
│   └── pom.xml
├── frontend/                   # 前端应用
│   ├── src/
│   │   ├── views/              # 页面组件
│   │   ├── api/                # API 服务
│   │   ├── stores/             # Pinia 状态管理
│   │   ├── router/             # 路由配置
│   │   ├── styles/             # 全局样式
│   │   ├── App.vue
│   │   └── main.ts
│   ├── index.html
│   ├── vite.config.ts
│   ├── tsconfig.json
│   └── package.json
├── schema.sql                  # 数据库初始化脚本
└── README.md
```

## 快速开始

### 1. 数据库准备

创建数据库并执行初始化脚本：

```sql
CREATE DATABASE IF NOT EXISTS cloudink DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE cloudink;
```

执行 `schema.sql` 文件创建表结构和初始数据。

### 2. 配置 Redis

确保 Redis 服务已启动，默认端口为 6379。

### 3. 启动后端服务

```bash
cd backend

# 开发环境
mvn spring-boot:run -P dev

# 生产环境
mvn spring-boot:run -P prod
```

后端服务默认运行在 `http://localhost:8081`。

### 4. 启动前端服务

```bash
cd frontend

# 安装依赖
npm install

# 开发模式
npm run dev

# 生产构建
npm run build
```

前端服务默认运行在 `http://localhost:5173`。

## API 文档

启动后端服务后，访问 `http://localhost:8081/swagger-ui.html` 查看 API 文档。

## 功能特性

### 用户功能

- 用户注册与登录
- JWT 身份认证
- 密码加密存储

### 文章管理

- 文章列表展示
- 文章搜索与筛选
- 文章详情查看
- 文章点赞功能

### 管理后台

- 仪表盘统计
- 文章 CRUD 操作
- 分类管理
- 标签管理

## 配置说明

### 后端配置

后端配置文件位于 `backend/src/main/resources/` 目录：

- `application.yml`: 主配置文件，定义通用配置
- `application-dev.yml`: 开发环境配置
- `application-prod.yml`: 生产环境配置

主要配置项：

```yaml
server:
  port: 8081                    # 服务端口

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/cloudink
    username: root
    password: password
  data:
    redis:
      host: localhost
      port: 6379

jwt:
  secret: your-secret-key
  expire: 86400000              # Token 有效期（毫秒）
```

### 前端配置

前端 API 基础地址配置在 `frontend/src/api/client.ts`：

```typescript
const baseURL = 'http://localhost:8081/api'
```

## 开发规范

### 后端规范

- 遵循 RESTful API 设计原则
- 使用 MyBatis-Plus 进行数据库操作
- 统一异常处理和响应格式
- 使用 JWT 进行身份认证

### 前端规范

- 使用 Vue 3 Composition API
- 使用 TypeScript 进行类型检查
- 使用 Pinia 管理全局状态
- 使用 Vue Router 进行路由管理

## 许可证

MIT License
