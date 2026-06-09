# Cloud Platform - 企业级微服务分布式架构

基于 Java 8 + Spring Cloud Alibaba 的微服务开发骨架

## 项目架构

```
cloud-platform/
├── cloud-common/                    # 公共模块
│   ├── cloud-common-core/           # 核心工具类、统一返回、全局异常
│   ├── cloud-common-redis/          # Redis 缓存、分布式锁
│   ├── cloud-common-mybatis/        # MyBatis-Plus 数据层
│   ├── cloud-common-security/       # 认证授权、JWT Token
│   └── cloud-common-log/            # 操作日志 AOP
├── cloud-api/                       # Feign 远程调用 API
│   ├── cloud-api-system/            # 系统管理 API
│   └── cloud-api-auth/              # 认证中心 API
├── cloud-gateway/                   # Spring Cloud Gateway 网关
├── cloud-auth/                      # 认证中心
├── cloud-modules/                   # 业务模块
│   ├── cloud-module-system/         # 系统管理（用户、角色、菜单）
│   └── cloud-module-job/            # 定时任务（XXL-Job）
└── doc/
    ├── sql/init.sql                 # 数据库初始化脚本
    ├── docker/docker-compose.yml    # 基础设施 Docker 编排
    └── config/                      # 统一配置模板
```

## 技术栈

| 组件 | 版本 | 说明 |
|------|------|------|
| Java | 8 | JDK |
| Spring Boot | 2.7.18 | 应用框架 |
| Spring Cloud | 2021.0.8 | 微服务框架 |
| Spring Cloud Alibaba | 2021.0.5.0 | 阿里微服务组件 |
| Nacos | 2.2.3 | 注册中心 & 配置中心 |
| Sentinel | 1.8.6 | 流量治理 |
| Gateway | - | API 网关 |
| Feign | - | 声明式 RPC 调用 |
| MyBatis-Plus | 3.5.5 | ORM |
| Druid | 1.2.21 | 数据库连接池 |
| Redis | - | 缓存 |
| Redisson | 3.25.2 | 分布式锁 |
| XXL-Job | 2.4.0 | 分布式定时任务 |
| Knife4j | 4.3.0 | API 文档 |
| Hutool | 5.8.25 | 工具库 |
| JJWT | 0.11.5 | JWT Token |

## 快速启动

### 1. 启动基础设施

```bash
cd doc/docker
docker-compose up -d
```

### 2. 初始化数据库

导入 `doc/sql/init.sql` 到 MySQL 的 `cloud_platform` 数据库

### 3. 启动服务

按顺序启动以下服务：

```bash
# 启动网关 (端口 8080)
cd cloud-gateway
mvn spring-boot:run

# 启动认证中心 (端口 9200)
cd cloud-auth
mvn spring-boot:run

# 启动系统管理 (端口 9201)
cd cloud-modules/cloud-module-system
mvn spring-boot:run
```

### 4. 访问

| 服务 | 地址 |
|------|------|
| API 网关 | http://localhost:8080 |
| 认证中心 | http://localhost:9200 |
| Nacos 控制台 | http://localhost:8848/nacos |
| Sentinel 控制台 | http://localhost:8858 |
| XXL-Job 控制台 | http://localhost:8088/xxl-job-admin |

### 5. 测试登录

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

## 服务端口分配

| 服务 | 端口 | 说明 |
|------|------|------|
| cloud-gateway | 8080 | 网关 |
| cloud-auth | 9200 | 认证中心 |
| cloud-system | 9201 | 系统管理 |
| cloud-job | 9202 | 定时任务 |
