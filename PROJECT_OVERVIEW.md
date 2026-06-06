# Aletheia Server 项目说明

## 1. 项目定位

`aletheia-server` 是 Aletheia AI 社区的后端服务工程，采用 Maven 多模块组织，基于 Spring Boot 4、Spring Cloud、Spring Cloud Alibaba、MyBatis-Flex、Redis、Nacos、Seata、RocketMQ 等组件构建。

当前代码覆盖了服务网关、系统配置、用户领域、通知领域以及公共基础能力。项目整体处于微服务骨架和核心领域服务建设阶段：配置服务已经具备较完整的 CRUD、缓存和变更记录能力；用户服务已有用户、资料、安全信息的领域服务；通知服务已完成实体、Mapper、服务接口和事件模型，但发送消费逻辑尚未落地。

## 2. 模块结构

```text
aletheia-server
├── al-gateway                 # Spring Cloud Gateway 网关
├── al-config                  # 系统配置服务
├── al-user                    # 用户服务
├── al-notice                  # 通知服务
├── al-common                  # 公共能力聚合模块
│   ├── al-common-core         # 基础实体、异常、上下文、Token、密码、IP 工具
│   ├── al-common-web          # Web 自动配置、响应包装、异常处理、请求上下文拦截器
│   ├── al-common-db           # DB/Redis 相关公共配置与枚举
│   └── al-common-notice       # 通知公共配置和基础事件
├── aletheia.sql               # MySQL 表结构与部分配置初始化数据
└── docker-compose.yml         # Elasticsearch、SkyWalking、RocketMQ 本地依赖
```

## 3. 技术栈

| 类型 | 组件 |
| --- | --- |
| 运行时 | Java 21 |
| Web 框架 | Spring Boot 4.0.0 |
| 微服务 | Spring Cloud 2025.1.0、Spring Cloud Alibaba 2025.1.0.0 |
| 网关 | Spring Cloud Gateway WebFlux |
| 服务发现/配置 | Nacos |
| ORM | MyBatis-Flex 1.11.6 |
| 数据库 | MySQL 9.6.0 |
| 数据源 | Druid |
| 缓存 | Redis，Lettuce 连接池 |
| 分布式事务 | Seata |
| 消息 | RocketMQ，通知模块已引入 Stream RocketMQ |
| 链路追踪 | SkyWalking toolkit，docker-compose 提供 OAP/UI |
| 对象转换 | MapStruct Plus |
| 工具库 | Hutool、Lombok、Bouncy Castle |

## 4. 服务端口与配置

本地配置文件主要通过 Nacos 导入远程配置。

| 模块 | 应用名 | 本地端口 | Nacos 配置导入 |
| --- | --- | --- | --- |
| `al-gateway` | `aletheia-gateway` | `19800` | `al-gateway.yaml` |
| `al-config` | `aletheia-config` | `19801` | `al-config.yaml`、`aletheia.yaml` |
| `al-notice` | `aletheia-notice` | `19801` | `al-notice.yaml`、`aletheia.yaml` |
| `al-user` | `aletheia-user` | 未发现本地 `application.yml` | 需要补充或完全依赖外部配置 |

注意：`al-config` 与 `al-notice` 当前都配置为 `19801`，如果同时本地启动，需要调整其中一个端口。

Nacos 默认连接信息在各模块 `application.yml` 中：

```yaml
server-addr: localhost:8848
username: nacos
password: nacos123..
namespace: fb80a852-8e13-4bde-b6e4-d7c653938c7e
group: DEFAULT_GROUP
```

## 5. 公共能力

### al-common-core

`al-common-core` 提供跨模块基础模型与工具：

- `Result<T>`、`Results`：统一响应结构，成功码默认为 `0`。
- `ErrorCode`：统一错误码，包含参数错误、系统错误、权限错误、资源错误等。
- `BusinessException`：业务异常，携带业务错误码。
- `RequestInfo` 与 `RequestInfoHolder`：使用 ThreadLocal 保存请求上下文，包括 traceId、userId、requestId、token、ip、platform。
- `TokenGenerator` 与 `TokenType`：生成和校验 `atk-` access token、`rtk-` refresh token。
- `PasswordUtil`：基于 Argon2id 做密码哈希与校验。
- `IpUtil`：从 Servlet 或 WebFlux 请求中解析客户端 IP。

### al-common-web

`al-common-web` 提供 Web 层横切能力：

- `WrapResponseAdvice`：自动将普通 Controller 返回值包装为 `Result`。
- `IgnoreWrapResponse`：类或方法上标注后可跳过响应包装。
- `GlobalExceptionHandlerAdvice`：统一处理业务异常、参数校验异常和未知异常，并写入 `X-Trace-Id`。
- `RequestInfoInterceptor`：从网关注入的 `X-User-Id`、`X-Platform`、`X-Token`、`X-Request-Id` 组装请求上下文。
- `LocalDateTimeConvertConfiguration`：将 `LocalDateTime` 序列化为毫秒时间戳。
- `PasswordConfiguration`：将 `PasswordUtil` 注册为 Spring Bean，参数来自 `aletheia.security.*`。

### al-common-db

`al-common-db` 提供：

- `EnableNacosRedisConfig`：通过注解导入 Redis 自动配置。
- `RedisFromNacosAutoConfiguration`：从 `spring.data.redis.*` 读取 Redis 连接信息，创建 `RedisTemplate<String, Object>`，key 使用字符串序列化，value 使用 JSON 序列化。
- `FlagEnums`：通用是否枚举，`NO=0`、`YES=1`。
- `ValueTypes`：配置值类型，包含字符串、数字、布尔、JSON、富文本。

### al-common-notice

`al-common-notice` 目前包含通知开关自动配置和基础事件：

- `NoticeAutoConfiguration`：当 `aletheia.notice.enabled=true` 时生效。
- `NoticeConfigurationProperties`：通知开关配置。
- `Event`：基础事件体，包含 `eventId` 与 `publishAt`。

## 6. 网关模块 al-gateway

`al-gateway` 是统一入口，使用 Spring Cloud Gateway WebFlux，并注册到 Nacos。

核心过滤器 `RequestInfoFilter` 会在每次请求进入后：

- 生成 `X-Request-Id`。
- 解析客户端真实 IP。
- 从 `User-Agent` 解析平台名称并写入 `X-Platform`。
- 校验 Authorization 是否符合项目 token 格式，合法时写入 `X-Token`。
- 从 cookie `userId` 解析用户 ID，写入 `X-User-Id`。

这些头会被下游 Servlet 服务的 `RequestInfoInterceptor` 读取，形成统一请求上下文。

## 7. 配置服务 al-config

`al-config` 是当前完成度最高的业务模块，负责系统配置分组、配置项、配置变更记录和配置版本。

### 核心数据模型

- `ConfigGroup` 映射 `al_config_group`：配置分组，如站点基础设置、SEO、注册设置、AI 设置等。
- `Config` 映射 `al_config`：具体配置项，包含 key、value、valueType、默认值、可见性、状态、是否内置等。
- `ConfigLog` 映射 `al_config_log`：记录配置变更前后值、修改人、原因、IP、版本。
- `ConfigVersion` 映射 `al_config_version`：按配置项维护最新版本号。

### REST 接口

配置项接口前缀：`/config`

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| POST | `/config/create` | 创建配置项 |
| POST | `/config/update` | 更新配置项 |
| POST | `/config/update/status` | 更新配置状态 |
| POST | `/config/delete/{configId}` | 删除配置项 |
| GET | `/config/detailById?id=` | 按 ID 获取配置详情 |
| GET | `/config/detailByKey?key=` | 按 key 获取配置详情 |
| GET | `/config/listByKeys?keys=` | 批量按 key 获取配置 |
| GET | `/config/page` | 分页查询配置项 |

配置分组接口前缀：`/config/group`

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| POST | `/config/group/create` | 创建配置分组 |
| POST | `/config/group/update` | 更新配置分组 |
| POST | `/config/group/update/status` | 更新分组状态 |
| POST | `/config/group/delete/{groupId}` | 删除配置分组 |
| GET | `/config/group/detailById?id=` | 按 ID 获取分组 |
| GET | `/config/group/detailByKey?key=` | 按 key 获取分组 |
| GET | `/config/group/listByKeys?keys=` | 批量按 key 获取分组 |
| GET | `/config/group/page` | 分页查询分组 |

配置变更记录接口前缀：`/config/records`

| 方法 | 路径 | 说明 |
| --- | --- | --- |
| GET | `/config/records/detailById?id=` | 查询变更记录详情 |
| GET | `/config/records/search` | 分页查询变更记录 |

### 业务流程

创建配置项时：

1. DTO 通过 MapStruct Plus 转为 `Config`。
2. 设置创建/更新时间、创建人、启用状态。
3. 写入数据库。
4. 发布 `ConfigChangedEvent`。
5. `ConfigLogListener` 在事务事件中创建变更日志。
6. `ConfigVersionService` 为该配置分配版本号。

更新配置项时：

1. 按 ID 查询原配置。
2. 用非空字段覆盖，忽略 ID、创建时间、创建人、删除标记。
3. 更新数据库。
4. 发布配置变更事件，记录旧值、新值、修改原因、操作用户和 IP。

查询配置和分组时：

- 优先查询 Redis。
- 未命中时查询数据库并回填缓存。
- 不存在的数据会写入 `"__NULL__"` 空值缓存，减少缓存穿透。
- 默认缓存 TTL 来自 `aletheia.redis.ttl`，默认 30 分钟；空值 TTL 来自 `aletheia.redis.null_ttl`。

## 8. 用户服务 al-user

`al-user` 负责用户基础信息、用户资料、用户安全信息和关注关系。当前没有发现 Web Controller，主要以服务层和 Feign 客户端形态存在。

### 启动能力

`UserApplication` 启用了：

- Nacos 服务发现。
- OpenFeign。
- `EnableNacosRedisConfig`。
- MyBatis Mapper 扫描。
- 排除 Druid 默认自动配置。

### 核心数据模型

- `User` 映射 `al_user`：用户名、邮箱、手机号、状态、注册来源、登录信息。
- `UserProfile` 映射 `al_user_profile`：昵称、头像、性别、生日、签名、所在地、公司、职位、兴趣等。
- `UserSecurity` 映射 `al_user_security`：密码哈希、邮箱/手机/实名验证状态、登录失败次数、锁定时间等。
- `UserFollow` 映射 `al_user_follow`：用户关注关系。

### 用户创建流程

`UserServiceImpl#createUser` 使用 Seata 全局事务：

1. 校验用户名、邮箱、手机号是否已存在。
2. 保存 `User`。
3. 调用 `UserProfileService#initProfile` 初始化资料。
4. 调用 `UserSecurityService#initSecurity` 初始化密码安全信息。
5. 清理相关存在性缓存。

密码初始化通过公共 `PasswordUtil` 使用 Argon2id 加密。

### 用户缓存

`UserCacheKeys` 定义 Redis key：

- `user:info:id:{userId}`
- `user:info:key:{username/email/mobile}`
- `user:profile:{userId}`
- `user:security:{userId}`
- `user:interactive{userId}`
- `user:locked:{userId}`
- `user:exists:email:{value}`、`user:exists:mobile:{value}`

默认 TTL 来自 `user.cache.ttl`，默认 30 分钟。

### 外部调用

`ConfigApi` 通过 OpenFeign 调用 `aletheia-config`，用于获取配置项：

- `detailById`
- `detailByKey`
- `listByKeys`

当前 Feign 路径写的是 `detailById`、`detailByKey`、`listByKeys`，而配置服务 Controller 前缀是 `/config`，实际联调时需要确认网关或 Feign base path 是否补齐。

### 当前完成状态

已实现：

- 创建用户。
- 按 ID、用户名、邮箱、手机号查询用户。
- 批量查询用户。
- 用户存在性校验。
- 更新最后登录信息。
- 更新用户状态。
- 初始化/查询/批量查询/更新用户资料。
- 初始化/查询用户安全信息。

待完善：

- `UserSecurityServiceImpl` 中改密、绑定/解绑邮箱手机、验证状态、登录失败计数、锁定判断等方法多数为空，`isLocked` 返回 `null`。
- `UserFollowService` 只有接口，未发现实现类。
- 未发现用户模块 Controller。

## 9. 通知服务 al-notice

`al-notice` 当前是通知领域的基础模型模块，已引入 RocketMQ Stream 依赖，但尚未发现消息生产、消费或发送器实现。

### 核心数据模型

- `Notice` 映射 `al_notice`：通知发送记录，包含业务类型、渠道、接收者、模板、标题、内容、参数、提供商、状态和响应信息。
- `NoticeTemplate` 映射 `al_notice_template`：通知模板，包含模板编码、名称、渠道、业务类型、标题、内容、语言、状态等。
- `UserNotice` 映射 `al_user_notice`：站内用户消息，包含用户、标题、内容、阅读状态、跳转链接等。
- `NoticeMessageEvent`：通知消息事件，继承公共 `Event`，包含业务类型、通道、接收者、参数、traceId、userId。

### 当前完成状态

已实现：

- Spring Boot 启动类与 Nacos 服务发现。
- Notice、NoticeTemplate、UserNotice 三类实体。
- MyBatis-Flex Mapper。
- 基础 Service 接口。
- 通知消息事件模型。

待完善：

- 未发现 Service 实现类。
- 未发现 Controller。
- 未发现 RocketMQ producer/consumer 或 Spring Cloud Stream binding。
- 未发现邮件、短信、站内信发送策略实现。

## 10. 数据库设计

`aletheia.sql` 包含以下表：

| 表名 | 说明 |
| --- | --- |
| `al_config` | 配置项表 |
| `al_config_group` | 配置分组表 |
| `al_config_log` | 配置变更记录表 |
| `al_config_version` | 配置版本表 |
| `al_notice` | 通知发送记录表 |
| `al_notice_template` | 通知模板表 |
| `al_user` | 用户表 |
| `al_user_follow` | 用户关注表 |
| `al_user_notice` | 用户消息表 |
| `al_user_profile` | 用户资料表 |
| `al_user_security` | 用户安全信息表 |
| `undo_log` | Seata AT 模式事务回滚日志表 |

初始化数据主要集中在配置模块，内置了站点基础设置、SEO、前台展示、用户注册、认证控制、内容互动、AI、上传存储、通知、协议法律、邮件和短信等配置分组与配置项。

## 11. 本地依赖

`docker-compose.yml` 提供：

- Elasticsearch 8.19.14：用于 SkyWalking 存储。
- SkyWalking OAP 与 UI：UI 映射到 `13800`。
- RocketMQ NameServer、Broker、Proxy：NameServer 映射到 `9876`，Broker 映射到 `10909/10911/10912`，Proxy 映射到 `8080/8081`。

MySQL、Redis、Nacos、Seata Server 没有在该 `docker-compose.yml` 中定义，需要单独准备或通过已有本地环境提供。

## 12. 启动顺序建议

1. 启动 MySQL，并执行 `aletheia.sql`。
2. 启动 Redis。
3. 启动 Nacos，并准备各模块导入的 YAML 配置。
4. 如需分布式事务，启动 Seata Server，并确保 `undo_log` 可用。
5. 如需通知消息或链路追踪，执行 `docker compose up -d` 启动 RocketMQ 与 SkyWalking 相关容器。
6. 启动 `al-config`。
7. 启动 `al-user`、`al-notice` 等业务服务。
8. 启动 `al-gateway` 作为统一入口。

常用 Maven 命令示例：

```bash
mvn clean package
mvn -pl al-config spring-boot:run
mvn -pl al-gateway spring-boot:run
mvn -pl al-user spring-boot:run
mvn -pl al-notice spring-boot:run
```

如果子模块依赖本地 common 模块但尚未安装，可使用：

```bash
mvn clean install
```

## 13. 请求链路概览

```mermaid
flowchart LR
    Client[客户端] --> Gateway[al-gateway]
    Gateway -->|注入 X-Request-Id / X-User-Id / X-Platform / X-Token| Service[业务服务]
    Service --> Interceptor[RequestInfoInterceptor]
    Interceptor --> Holder[RequestInfoHolder]
    Service --> Redis[(Redis)]
    Service --> MySQL[(MySQL)]
    Service --> Nacos[(Nacos)]
    Service --> Seata[(Seata)]
    Notice[al-notice] --> RocketMQ[(RocketMQ)]
```

## 14. 代码生成与测试

各业务模块下存在 `DatabaseCodeGen` 测试辅助类，用于基于 MyBatis-Flex 从数据库表生成实体、Mapper、Service 等代码。

当前测试情况：

- `al-config` 下有 `ConfigGroupServiceTest`，但测试方法为空。
- `al-user`、`al-notice` 当前主要是代码生成辅助类。
- 未发现覆盖核心业务流程的单元测试或集成测试。

## 15. 已知注意点

- 工作区中已有大量未提交改动，本文档基于当前文件内容描述。
- `al-config` 与 `al-notice` 端口冲突，均为 `19801`。
- `al-user` 未发现本地 `application.yml`。
- 配置服务 Controller 路径带 `/config` 前缀，但用户模块 `ConfigApi` Feign 方法路径未带该前缀，需要联调确认。
- `ConfigLogController` 的两个接口方法是 `private`，Spring MVC 通常期望 handler 方法可访问，建议后续改为 `public`。
- `ConfigLogServiceImpl#createConfigLog` 先 `save` 再设置 `version`，当前不会把分配到的版本写回已保存记录，建议后续确认是否需要二次更新或调整顺序。
- `UserSecurityServiceImpl#isLocked` 当前返回 `null`，安全相关方法大多尚未实现。
- `UserFollowService` 没有实现类。
- 通知模块还没有真正的消息消费和发送实现。
- `IpUtil` 的 IP 校验逻辑同时要求 IPv4 与 IPv6 校验都为真，实际可能导致合法 IP 被判为无效，后续建议确认。
- 代码生成辅助类中包含本地数据库账号密码，若进入公开仓库建议改为环境变量或本地配置。

## 16. 一句话总结

这是一个面向 AI 社区平台的微服务后端工程：网关负责统一注入请求上下文，公共模块沉淀响应、异常、上下文、Redis 和安全工具，配置服务已具备可用的配置中心业务能力，用户与通知模块正在从领域模型和基础服务逐步向完整业务闭环演进。
