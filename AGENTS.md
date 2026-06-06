# AGENTS.md

本文件给后续在本仓库工作的 AI/自动化 agent 使用。开始改代码前请先读这里，再按需查看 `PROJECT_OVERVIEW.md`、各模块 `pom.xml`、`application.yml` 和对应源码。

## 项目速览

`aletheia-server` 是 Aletheia AI 社区后端服务，采用 Maven 多模块组织，基于 Java 21、Spring Boot 4、Spring Cloud 2025、Spring Cloud Alibaba、MyBatis-Flex、Redis、Nacos、Seata、RocketMQ、SkyWalking 等组件。

根模块 `pom.xml` 聚合以下模块：

- `al-gateway`：Spring Cloud Gateway WebFlux 网关，统一入口与请求上下文头透传。
- `al-config`：系统配置服务，负责配置分组、配置项、变更日志、配置版本。
- `al-user`：用户服务，负责用户、资料、安全信息、关注关系；当前主要是服务层和 Feign 客户端。
- `al-notice`：通知服务，负责通知、用户通知、通知模板；已接入 RocketMQ Stream 配置。
- `al-common`：公共能力聚合模块。
  - `al-common-core`：统一响应、错误码、业务异常、请求上下文、Token、密码、IP 工具。
  - `al-common-web`：响应包装、异常处理、请求上下文拦截器、时间序列化、密码 Bean。
  - `al-common-db`：Redis 自动配置、通用枚举、Nacos Redis 开关注解。
  - `al-common-notice`：通知公共自动配置与基础事件。

重要根文件：

- `pom.xml`：父 POM、版本管理、模块列表。
- `aletheia.sql`：MySQL 表结构与部分初始化配置数据。
- `docker-compose.yml`：Elasticsearch、SkyWalking、RocketMQ 本地依赖。
- `PROJECT_OVERVIEW.md`：更长的项目说明，可作为业务背景参考。

## 技术与版本

- Java：21。
- Spring Boot：4.0.0。
- Spring Cloud：2025.1.0。
- Spring Cloud Alibaba：2025.1.0.0。
- ORM：MyBatis-Flex 1.11.6。
- 对象转换：MapStruct Plus 1.5.0。
- 数据源：Druid。
- 缓存：Spring Data Redis，公共 RedisTemplate 使用 JSON value serializer。
- 事务：Seata，部分服务方法使用 `@GlobalTransactional`。
- 消息：RocketMQ，通知模块使用 Spring Cloud Stream RocketMQ。
- 工具：Hutool、Lombok、Bouncy Castle。

## 本地配置与端口

当前服务配置主要通过 Nacos 导入：

- `al-gateway/src/main/resources/application.yml`
  - 应用名：`aletheia-gateway`
  - 端口：`19800`
  - Nacos 导入：`al-gateway.yaml`
- `al-config/src/main/resources/application.yml`
  - 应用名：`aletheia-config`
  - 端口：`19801`
  - Nacos 导入：`al-config.yaml`、`aletheia.yaml`
- `al-notice/src/main/resources/application.yml`
  - 应用名：`aletheia-notice`
  - 端口：`19801`
  - Nacos 导入：`al-notice.yaml`、`aletheia.yaml`
  - RocketMQ name server：`localhost:9876`
- `al-user` 当前没有本地 `application.yml`，启动依赖外部配置或后续补齐配置。

注意：`al-config` 和 `al-notice` 都配置为 `19801`，本地同时启动时需要调整其中一个端口。

Nacos 默认连接信息在现有配置中为：

- `server-addr: localhost:8848`
- `username: nacos`
- `password: nacos123..`
- `namespace: fb80a852-8e13-4bde-b6e4-d7c653938c7e`
- `group: DEFAULT_GROUP`

## 常用命令

在仓库根目录执行：

```bash
mvn clean compile
mvn test
mvn -pl al-config -am test
mvn -pl al-user -am test
mvn -pl al-notice -am test
mvn -pl al-gateway -am test
docker compose up -d
```

如果只改某个模块，优先使用 `mvn -pl <module> -am test` 或至少 `mvn -pl <module> -am compile` 验证。需要 Nacos、MySQL、Redis、Seata、RocketMQ 的集成测试/启动流程可能依赖本地外部服务与 Nacos 配置，失败时先确认依赖是否可用。

## 代码风格与约定

- 包名前缀统一为 `com.zeeyeh.aletheia`。
- 业务模块通常按 `controller`、`service`、`service.impl`、`mapper`、`model.dto`、`model.entity`、`model.vo`、`model.enums` 组织。
- 使用 Lombok 简化实体、DTO、VO，常见注解包括 `@Data`、`@Builder`、`@NoArgsConstructor`、`@AllArgsConstructor`。
- Entity 使用 MyBatis-Flex 注解和 Mapper；服务实现多继承 `ServiceImpl<Mapper, Entity>`。
- DTO/Entity/VO 转换优先使用 MapStruct Plus 的 `Converter`，不要手写大段重复拷贝。
- 部分更新使用 Hutool `BeanUtil.copyProperties`，应忽略 `id`、创建字段、删除标记等不可覆盖字段。
- 业务异常使用 `BusinessException` 和 `ErrorCode`，不要直接向 Controller 泄露底层异常。
- 普通 Controller 返回值会被 `al-common-web` 的 `WrapResponseAdvice` 包装为 `Result`；需要跳过包装时使用 `@IgnoreWrapResponse`。
- 请求上下文从 `RequestInfoHolder` 获取，包括 `userId`、`requestId`、`token`、`ip`、`platform` 等。
- 时间字段大多使用 `LocalDateTime.now()` 手动设置；新增写入逻辑时保持同模块既有风格。
- 枚举持久化优先使用带 `@EnumValue`、`@JsonValue`、`@JsonCreator` 的枚举写法。

## 公共能力

`al-common-core`：

- `Result<T>`、`Results`：统一响应结构。
- `ErrorCode`：统一错误码。
- `BusinessException`：业务异常。
- `RequestInfo`、`RequestInfoHolder`：ThreadLocal 请求上下文。
- `TokenGenerator`、`TokenType`：`atk-` access token 与 `rtk-` refresh token。
- `PasswordUtil`：Argon2id 密码哈希与校验。
- `IpUtil`：兼容 Servlet/WebFlux 请求的客户端 IP 解析。

`al-common-web`：

- `WrapResponseAdvice`：自动包装 Controller 响应。
- `GlobalExceptionHandlerAdvice`：统一处理业务异常、参数异常、未知异常，并写入 trace 信息。
- `RequestInfoInterceptor`：读取网关注入的 `X-User-Id`、`X-Platform`、`X-Token`、`X-Request-Id`。
- `LocalDateTimeConvertConfiguration`：LocalDateTime 序列化为毫秒时间戳。
- `PasswordConfiguration`：注册 `PasswordUtil` Bean。

`al-common-db`：

- `@EnableNacosRedisConfig`：导入 Redis 自动配置。
- `RedisFromNacosAutoConfiguration`：读取 `spring.data.redis.*` 创建 `RedisTemplate<String, Object>`。
- `FlagEnums`：`NO=0`、`YES=1`。
- `ValueTypes`：字符串、数字、布尔、JSON、富文本配置值类型。

## 模块说明

### al-gateway

入口类：`GatewayApplication`。

核心过滤器：`RequestInfoFilter`。它会为下游服务写入：

- `X-Request-Id`
- `X-Platform`
- `X-Token`
- `X-User-Id`
- 客户端 IP 相关信息

下游 Servlet 服务通过 `RequestInfoInterceptor` 读取这些头并建立 `RequestInfoHolder`。修改认证、请求上下文或网关路由时，要同步考虑下游读取逻辑。

### al-config

入口类：`ConfigApplication`。启用 Nacos discovery、Nacos Redis 配置、MyBatis Mapper 扫描，并排除 Druid 默认自动配置。

主要接口：

- `/config`：配置项创建、更新、状态变更、删除、按 ID/key 查询、批量按 key 查询、分页。
- `/config/group`：配置分组创建、更新、状态变更、删除、按 ID/key 查询、批量按 key 查询、分页。
- `/config/records`：配置变更记录详情与分页查询。

核心模型：

- `Config`、`ConfigGroup`、`ConfigLog`、`ConfigVersion`。
- Redis key helper：`ConfigCacheKeys`、`ConfigGroupCacheKeys`。

业务特征：

- 创建/更新配置会发布 `ConfigChangedEvent`。
- `ConfigLogListener` 使用 `@TransactionalEventListener` 记录配置变更日志。
- `ConfigVersionServiceImpl` 分配配置版本，使用 Seata 全局事务。
- 查询优先读 Redis，未命中读 DB 后回填。
- 不存在数据会使用 `"__NULL__"` 空值缓存以减轻缓存穿透。

### al-user

入口类：`UserApplication`。启用 Nacos discovery、OpenFeign、Nacos Redis 配置、MyBatis Mapper 扫描，并排除 Druid 默认自动配置。

核心模型：

- `User`：账号基础信息。
- `UserProfile`：昵称、头像、性别、生日、签名等资料。
- `UserSecurity`：密码、邮箱/手机/实名验证、登录失败与锁定信息。
- `UserFollow`：关注关系。

核心服务：

- `UserServiceImpl#createUser` 使用 `@GlobalTransactional`，创建用户后初始化资料和安全信息。
- `UserProfileServiceImpl` 管理用户资料和资料缓存。
- `UserSecurityServiceImpl` 管理密码、安全信息和锁定状态。

缓存 key 集中在 `UserCacheKeys`。修改用户、资料、安全信息后要同步清理相关缓存。

外部调用：

- `ConfigApi` 使用 `@FeignClient("aletheia-config")` 调配置服务。
- 当前 Feign mapping 是 `detailById`、`detailByKey`、`listByKeys`，而配置 Controller 前缀是 `/config`；联调时要确认是否通过网关/Feign base path 补齐。

### al-notice

入口类：`NoticeApplication`。启用 Nacos discovery，扫描 notice 和 common 包。

核心模型：

- `Notice`：通知记录。
- `UserNotice`：用户站内通知。
- `NoticeTemplate`：通知模板。
- `NoticeMessageEvent`：通知消息事件。

核心服务：

- `NoticeServiceImpl`：通知创建、状态更新、详情、批量查询、删除、分页。
- `UserNoticeServiceImpl`：用户通知创建、阅读状态、未读数、分页等。
- `NoticeTemplateServiceImpl`：模板创建、更新、删除、详情和分页。

缓存 key 集中在 `NoticeCacheKeys`。通知模块配置了 RocketMQ Stream input/output 到 `aletheia-notice-topic`，但具体消费/发送编排仍需按后续业务补齐或确认。

## 数据库

`aletheia.sql` 包含主要表结构：

- 配置：`al_config`、`al_config_group`、`al_config_log`、`al_config_version`。
- 用户：`al_user`、`al_user_profile`、`al_user_security`、`al_user_follow`。
- 通知：`al_notice`、`al_notice_template`、`al_user_notice`。
- Seata：`undo_log`。

新增字段或表时，要同步更新 Entity、DTO/VO、Mapper/查询逻辑、SQL 初始化脚本，并考虑 Redis 缓存 key 与失效策略。

## 测试现状

当前测试较少，`al-config` 有空的 `ConfigGroupServiceTest`，各业务模块还有 `DatabaseCodeGen` 测试类用于 MyBatis-Flex 代码生成。改业务逻辑时建议补充 focused unit/integration test；如果依赖 Nacos/MySQL/Redis/Seata/RocketMQ 无法在本地跑通，至少执行对应模块 compile 并在最终说明中写清楚未验证原因。

## 已知注意点

- 当前工作树可能包含大量未提交改动。修改前先看 `git status --short`，不要回滚或覆盖他人/用户已有改动。
- `al-config` 与 `al-notice` 本地端口冲突，都是 `19801`。
- `al-user` 缺少本地 `application.yml`。
- `ConfigLogController` 的 handler 方法当前是 `private`，如接口访问异常需优先检查这里。
- `ConfigApi` 的 Feign path 可能缺少 `/config` 前缀。
- 缓存空值标记字符串为 `"__NULL__"`，处理缓存返回值时要显式识别。
- `RedisFromNacosAutoConfiguration` 手动创建并启动 `LettuceConnectionFactory`，调整 Redis 配置时要小心生命周期和 Bean 类型。
- 多模块引入 Spring Boot 4 / Spring Cloud 2025 等较新版本，新增依赖前优先使用父 POM 已管理版本。

## Agent 工作建议

- 优先用 `rg` / `rg --files` 搜索代码。
- 先读当前模块的 Controller、Service interface、ServiceImpl、Entity、Mapper、DTO/VO，再改动。
- 修改跨模块公共类型时，使用 `mvn -pl <affected-module> -am compile` 覆盖依赖链。
- 新增接口时保持现有路径风格：Controller 类级 `@RequestMapping` 不以 `/` 开头，方法级 mapping 使用短路径。
- 新增缓存逻辑时集中维护 `*CacheKeys`，并在写操作后删除相关缓存。
- 新增数据库枚举时保持 `@EnumValue`、`@JsonValue`、`@JsonCreator` 组合。
- 完成后在最终回复中说明改了哪些文件、运行了哪些验证、哪些验证因本地依赖缺失未运行。
