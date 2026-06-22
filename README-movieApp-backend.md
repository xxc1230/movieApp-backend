# MovieApp 后端服务

> Java 17 + Spring Boot + MyBatis-Plus 构建的 RESTful API 服务

![Java](https://img.shields.io/badge/Java-17-007396?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F?logo=springboot)
![MyBatis-Plus](https://img.shields.io/badge/MyBatis--Plus-3.5-E44D26?logo=mybatis)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1?logo=mysql)
![JWT](https://img.shields.io/badge/JWT-0.11-000000?logo=jsonwebtokens)
![Knife4j](https://img.shields.io/badge/Knife4j-4.5-209CEE?logo=swagger)

## 📋 项目简介

电影应用的完整后端服务，提供电影资源管理、用户认证与权限控制（RBAC）等企业级功能。基于 Spring Boot 标准分层架构，集成 JWT 身份认证、MyBatis-Plus 持久层框架、Knife4j 接口文档。

## 🚀 技术栈

| 层级 | 技术 |
|------|------|
| 语言 | Java 17 |
| 框架 | Spring Boot 4.1 |
| ORM | MyBatis-Plus 3.5（含分页插件） |
| 安全 | JWT (jjwt 0.11) + Spring Security（密码加密） |
| 数据库 | MySQL 8 |
| 文档 | Knife4j 4.5 (Swagger) |
| 工具 | Lombok、HuTool、ThreadLocal |

## ✨ 功能特性

### 电影模块
- 电影 CRUD — 增删改查，支持多条件分页查询
- 电影分类管理 — 分类的增删改查
- 文件上传 — 电影海报 / 封面图上传

### 系统权限模块 (RBAC)
- **用户管理** — 用户注册、登录、信息维护
- **角色管理** — 角色创建、分配权限
- **菜单管理** — 菜单 / 权限资源定义
- **用户-角色分配** — 为用户分配角色
- **角色-菜单分配** — 为角色配置权限

### 安全与鉴权
- JWT Token 签发与校验 — `HandlerInterceptor` 拦截器实现
- ThreadLocal 用户上下文 — 请求链路内用户信息透传
- 密码加密存储 — Spring Security BCryptPasswordEncoder

## 📁 项目结构

```
src/main/java/com/example/movie/
├── common/                        # 公共模块
│   ├── config/                    # 配置类（CORS、Knife4j、MyBatis-Plus 分页...）
│   ├── constant/                  # 常量定义
│   ├── exception/                 # 全局异常处理
│   ├── interceptor/               # JWT 鉴权拦截器
│   ├── result/                    # 统一响应封装
│   └── util/                      # 工具类
└── module/
    ├── movie/                     # 电影模块
    │   ├── controller/            # 控制器层
    │   ├── entity/                # 实体类
    │   ├── mapper/                # Mapper 接口
    │   └── service/               # 业务逻辑层
    └── system/                    # 系统权限模块
        ├── controller/
        ├── entity/
        ├── mapper/
        └── service/
```

## 🛠 本地启动

### 前置要求
- JDK 17+
- Maven 3.6+
- MySQL 8.0+

### 步骤

```bash
# 1. 克隆项目
git clone https://github.com/xxc1230/movieApp-backend.git

# 2. 创建数据库（执行 resources 中的 SQL 脚本）
mysql -u root -p < sql/init.sql

# 3. 修改数据库配置
# 编辑 src/main/resources/application.yaml
# 修改 spring.datasource 中的数据库连接信息

# 4. 启动服务
mvn spring-boot:run

# 5. 访问接口文档
# http://localhost:8080/doc.html (Knife4j)
```

### 环境变量建议

> 将敏感配置移至环境变量或 `application-prod.yaml`：

```yaml
# application.yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:mysql://localhost:3306/movie}
    username: ${DB_USERNAME:root}
    password: ${DB_PASSWORD:your_password}

jwt:
  secret: ${JWT_SECRET:your_jwt_secret_here}
```

## 📸 接口文档

启动项目后访问 Knife4j 文档地址：
- `http://localhost:8080/doc.html`

![Knife4j Screenshot](<!-- 建议添加接口文档截图 -->)

## 📌 项目亮点

1. **RBAC 权限模型** — 完整的用户-角色-菜单三级权限体系，理解并实现了企业级权限控制
2. **JWT 无状态鉴权** — 基于 Token 的认证方案，HandlerInterceptor + ThreadLocal 实现请求链路内用户上下文透传
3. **标准分层架构** — Controller → Service → Mapper 三层解耦，符合企业 Spring Boot 开发规范
4. **Knife4j 自动文档** — 集成 Swagger 文档，接口定义清晰可测试

## 🔗 相关项目

- [movieApp](https://github.com/xxc1230/movieApp) — uni-app 跨平台电影播放前端

## 👤 关于我

- 求职意向：前端开发 / uni-app 移动端开发 实习生（武汉）
- GitHub: [xxc1230](https://github.com/xxc1230)
