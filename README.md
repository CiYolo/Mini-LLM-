


# Mini-LLM 高并发服务网关

## 项目简介
Mini-LLM 是基于 Spring Boot 搭建的高并发 AI 服务网关，集成用户认证、AI 对话、模型路由、Redis 缓存、分布式限流、SSE 流式输出、灰度发布、性能压测等核心能力，适配 AI 服务接入、API 网关、高并发请求分发与管理等业务场景。

## 技术栈
- 框架：Spring Boot 2.7.14
- 持久层：Spring Data JPA + Hibernate
- 数据库：MySQL 8.0
- 缓存：Redis（Lettuce 客户端）
- 认证方案：JWT
- 限流方案：Redis + Lua 令牌桶
- 流式输出：SSE（Server-Sent Events）
- 压测工具：JMeter 5.6.3
- 构建工具：Maven
- 运行环境：JDK 17

## 项目结构
```
mini-llm-gateway/
├── src/main/java/com/mini/minillmgateway/
│   ├── annotation/ 自定义限流注解
│   ├── aspect/ 限流 AOP 切面
│   ├── config/ Redis、JWT、Web 全局配置
│   ├── controller/ 用户、聊天、流式、数据统计接口控制器
│   ├── dto/ 数据传输对象
│   ├── entity/ 用户、请求日志等数据库实体类
│   ├── exception/ 自定义业务异常
│   ├── handler/ 全局统一异常处理
│   ├── interceptor/ JWT 身份认证拦截器
│   ├── repository/ 数据持久层访问接口
│   ├── service/ 业务逻辑层（含新旧模型路由服务）
│   └── util/ JWT 工具、文本分词工具通用类
└── src/main/resources/
    └── application.properties 项目核心配置文件
```

## 快速启动
### 环境要求
JDK 17 及以上、MySQL 8.0 及以上、Redis（缓存功能必需）、Maven 3.8 及以上

### 数据库配置
执行 SQL 创建专属数据库：
```sql
CREATE DATABASE mini-llm CHARACTER SET utf8mb4;
```

修改配置文件 `application.properties` 中的数据库连接地址、账号、密码：
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mini-llm
spring.datasource.username=root
spring.datasource.password=自定义数据库密码
```

### Redis 启动
- Windows 系统：运行 `redis-server.exe`
- Linux/Mac 系统：终端执行 `redis-server`

### 项目运行方式
- 命令行启动：`mvn spring-boot:run`
- IDEA 开发工具：直接运行启动类 `MiniGatewayLlmApplication`

## API 接口文档
### 用户注册
- 请求方式：POST
- 请求地址：/api/v1/user/register
- 请求头：Content-Type: application/json
- 请求参数：
```json
{"username": "testuser","password": "123456"}
```
- 响应数据：
```json
{"code": 200,"message": "success","data": {"message": "注册成功"}}
```

### 用户登录
- 请求方式：POST
- 请求地址：/api/v1/user/login
- 请求头：Content-Type: application/json
- 请求参数：
```json
{"username": "testuser","password": "123456"}
```
- 响应数据：
```json
{"code": 200,"message": "success","data": {"token": "JWT 加密令牌"}}
```

### 同步聊天接口
- 请求方式：POST
- 请求地址：/api/v1/chat
- 请求头：Authorization: Bearer 登录获取的 token、Content-Type: application/json
- 请求参数：
```json
{"prompt": "你好"}
```
- 响应数据：
```json
{"code": 200,"message": "success","data": {"reply": "【旧模型回复】你好 的模拟回复（旧版）","costTime": 34}}
```

### SSE 流式聊天接口
- 请求方式：GET
- 请求地址：/api/v1/chat/stream?prompt=你好
- 请求头：Authorization: Bearer 登录获取的 token
- 响应形式：分段逐块流式输出文本内容

### 缓存命中率统计
- 请求方式：GET
- 请求地址：/api/v1/stats/cache-hit-rate
- 响应数据：
```json
{"hitRate": 75.0,"totalRequests": 100,"hitCount": 75}
```

## 核心功能说明
1. **JWT 身份认证**：登录后生成 7 天有效期的 JWT 令牌，通过拦截器统一校验接口权限，放行登录、注册接口，其余业务接口需携带合法 Token 访问。
2. **Redis 缓存机制**：以用户提问内容为 Key 缓存 AI 回复结果，缓存有效期 3600 秒，配套提供缓存命中率实时统计接口，减少重复模型调用。
3. **分布式限流**：基于 Redis+Lua 令牌桶算法实现，按用户维度独立限流，QPS、令牌桶容量支持配置化修改，请求超限返回 429 状态码。
4. **模型路由与灰度发布**：采用策略模式实现新旧 AI 模型灵活切换，支持随机比例分流、用户等级白名单两种灰度发布策略。
5. **SSE 流式输出**：模拟大模型逐词生成效果，对文本进行分词分块推送，单块内容默认 30ms 延迟，还原实时对话体验。
6. **统一异常处理**：全局捕获系统异常与自定义业务异常，统一规范接口返回格式，保证前端数据接收一致性。

## 性能测试
使用 JMeter 5.6.3 对核心聊天接口 `/api/v1/chat` 开展压力测试。

### 测试环境
- 硬件：Intel i7-10750H、16GB 内存、Windows 10
- 并发配置：10 条并发线程，循环 80 次，累计 800 条请求

### 版本对比
- 优化前：无缓存、模拟模型延迟、开启 SQL 日志、默认线程池与数据库连接池
- 优化后：开启 Redis 缓存、调优 Tomcat 线程池与 Hikari 连接池、关闭 SQL 日志

### 测试结果

| 指标                | 优化前       | 优化后       | 提升幅度       |
| ------------------- | ------------ | ------------ | -------------- |
| 平均响应时间 (ms)   | 122          | 34           | **↓72%**       |
| 吞吐量 (QPS)        | 75.9         | 245          | **↑223%**      |
| 错误率              | 0%           | 0%           | 稳定无错误     |

### 核心优化措施
- 增加 Redis 结果缓存，避免重复计算与模型调用；
- 调整 Tomcat 线程池最大线程数为 200、最小空闲线程 20；
- 优化数据库连接池，最大连接数 50、最小空闲连接 10；
- 关闭 JPA 的 SQL 日志打印，减少系统资源消耗。

### 测试结论
通过缓存引入、线程池与连接池参数调优，服务并发承载能力翻倍，接口响应速度大幅提升，高并发场景下稳定性良好。

## 开源许可
本项目基于 MIT License 开源协议。

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.14-brightgreen)
![Redis](https://img.shields.io/badge/Redis-缓存-red)
![JWT](https://img.shields.io/badge/JWT-认证-orange)
![License](https://img.shields.io/badge/License-MIT-lightgrey)



