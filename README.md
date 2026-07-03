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
| Spring Security | 6.x | 安全框架 |
| JWT | 4.3.0 | 身份认证 |
| SpringDoc OpenAPI | 2.1.0 | API文档 |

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
│   │       ├── config/         # 配置类
│   │       ├── utils/          # 工具类
│   │       └── CloudInkApplication.java
│   ├── src/main/resources/
│   │   ├── mapper/             # MyBatis XML 映射文件
│   │   ├── application.yml     # 主配置文件
│   │   └── application-dev.yml # 开发环境配置
│   └── pom.xml
├── frontend/                   # 前端应用
│   ├── src/
│   │   ├── views/              # 页面组件
│   │   │   ├── admin/          # 管理后台页面
│   │   │   │   ├── articles/   # 文章管理
│   │   │   │   ├── categories/ # 分类管理
│   │   │   │   ├── tags/       # 标签管理
│   │   │   │   ├── dashboard/  # 仪表盘
│   │   │   │   ├── Admin.vue   # 后台布局
│   │   │   │   └── AdminLogin.vue
│   │   │   ├── auth/           # 认证页面（已禁用）
│   │   │   ├── Home.vue        # 前台首页
│   │   │   └── ArticleDetail.vue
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

### 2. 配置环境变量（Windows）

```powershell
$env:JAVA_HOME = "C:\Users\33211\.jdks\azul-17.0.17"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
```

### 3. 启动后端服务

```bash
cd backend

mvn spring-boot:run -P dev
```

后端服务默认运行在 `http://localhost:8080`。

### 4. 启动前端服务

```bash
cd frontend

npm install

npm run dev
```

前端服务默认运行在 `http://localhost:5173`。

## 访问地址

| 页面 | 地址 | 功能 |
|------|------|------|
| 前台首页 | http://localhost:5173/ | 文章列表、搜索、分类筛选 |
| 文章详情 | http://localhost:5173/article/:id | 查看文章内容 |
| 后台登录 | http://localhost:5173/admin/login | 管理员登录 |
| 管理后台 | http://localhost:5173/admin | 文章管理、分类管理、标签管理 |
| API文档 | http://localhost:8080/swagger-ui.html | Swagger API文档 |

## 前后台分离说明

### 前台（访客端）

- 仅展示文章列表、搜索、分类筛选功能
- 无用户登录/注册入口
- 无后台管理入口
- 完全面向访客浏览

### 后台（管理端）

- 独立登录页面 `/admin/login`
- 需要管理员账号（role=0）才能登录
- 管理功能：文章CRUD、分类管理、标签管理、仪表盘统计
- 使用独立的 localStorage 键（adminToken、adminUsername）
- 与前台无直接切换按钮，需手动输入URL访问

### 默认账号

| 用户名 | 密码 | 角色 | 说明 |
|--------|------|------|------|
| admin | 123456 | 0 (管理员) | 可访问管理后台 |
| test | 123456 | 1 (普通用户) | 不可访问管理后台 |

## API 文档

启动后端服务后，访问 `http://localhost:8080/swagger-ui.html` 查看 API 文档。

## 功能特性

### 用户功能

- 用户注册与登录
- JWT 身份认证
- 密码加密存储（BCrypt）

### 文章管理

- 文章列表展示与分页
- 文章搜索与分类筛选
- 文章详情查看
- 文章浏览量统计
- 文章点赞功能

### 管理后台

- 仪表盘统计数据展示
- 文章 CRUD 操作（创建、编辑、删除）
- 分类管理（增删改查）
- 标签管理（增删改查）
- 文章标签关联

## 配置说明

### 后端配置

后端配置文件位于 `backend/src/main/resources/` 目录：

- `application.yml`: 主配置文件，定义通用配置
- `application-dev.yml`: 开发环境配置

主要配置项：

```yaml
server:
  port: 8080                    # 服务端口

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/cloudink?useSSL=false&serverTimezone=Asia/Shanghai&characterEncoding=utf8mb4
    username: root
    password: root

spring.security:
  jwt:
    key: cloudink-secret-key-2026
    expire: 24
```

### 前端配置

前端 API 基础地址配置在 `frontend/src/api/client.ts`：

```typescript
const baseURL = 'http://localhost:8080/api'
```

## 开发规范

### 后端规范

- 遵循 RESTful API 设计原则
- 使用 MyBatis-Plus 进行数据库操作
- 统一异常处理和响应格式
- 使用 JWT 进行身份认证
- 使用 Spring Security 6.x 进行安全控制

### 前端规范

- 使用 Vue 3 Composition API
- 使用 TypeScript 进行类型检查
- 使用 Pinia 管理全局状态
- 使用 Vue Router 进行路由管理
- 前后台分离，独立登录状态

## 许可证

MIT License