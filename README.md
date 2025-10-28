# Spring Boot Website 项目模板

## 项目简介

这是一个基于 Spring Boot 3.x 构建的现代化 Web 应用项目模板，集成了 MyBatis-Flex、Sa-Token、Flyway 等主流框架，提供了完整的项目结构和基础功能，可用于快速开发企业级 Web 应用。

## 技术栈

- **核心框架**: Spring Boot 3.5.6
- **ORM 框架**: MyBatis-Flex 1.11.3
- **数据库**: MySQL
- **连接池**: HikariCP
- **权限认证**: Sa-Token 1.44.0
- **数据库迁移**: Flyway
- **日志**: SLF4J + Logback
- **Java 版本**: Java 25

## 项目结构

```
src/
├─main
│  ├─java
│  │  └─com
│  │      └─app
│  │          └─business
│  │              └─website
│  │                  ├─codegen          # MyBatis-Flex 代码生成器
│  │                  ├─common           # 公共类和工具
│  │                  ├─config           # 配置类
│  │                  │  └─logging       # 日志配置
│  │                  ├─controller       # 控制器
│  │                  ├─entity           # 实体类
│  │                  │  └─table         # 表定义
│  │                  ├─exception        # 异常处理
│  │                  ├─mapper           # Mapper 接口
│  │                  └─service          # 服务层
│  │                      └─impl         # 服务实现
│  └─resources
│      ├─db
│      │  └─migration                    # Flyway 数据库迁移脚本
│      ├─application.properties          # 主配置文件
│      ├─application-dev.properties      # 开发环境配置
│      ├─application-prod.properties     # 生产环境配置
│      └─logback-spring.xml              # 日志配置
└─test
    └─java
        └─com
            └─app
                └─business
                    └─website           # 测试类
```

## 快速开始

### 环境要求

- JDK 25 或更高版本
- Maven 3.8+ 或 Gradle 7.5+
- MySQL 8.0+

### 开发环境设置

1. **克隆项目**

```bash
git clone [项目仓库地址]
cd website
```

2. **修改数据库配置**

编辑 `src/main/resources/application-dev.properties` 文件，修改数据库连接信息：

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/website?useUnicode=true&characterEncoding=utf8&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=你的密码
```

3. **启动应用**

使用 Maven 启动应用：

```bash
mvn spring-boot:run
```

或使用 IDE 运行 `WebsiteApplication` 类。

4. **访问应用**

应用启动后，可通过以下地址访问：
- 应用首页: http://localhost:8083/
- Actuator 端点: http://localhost:8083/actuator

## 核心功能

### 1. 全局异常处理

项目实现了完整的全局异常处理机制，通过 `GlobalExceptionHandler` 类捕获各类异常并返回统一格式的响应：

- 未登录异常 (401)
- 业务异常 (500)
- 参数异常 (400)
- 请求方法不支持 (405)
- 资源不存在 (404)

### 2. 权限管理

集成 Sa-Token 实现权限管理功能：

- 登录/登出
- 权限验证
- 角色管理

### 3. 数据库操作

使用 MyBatis-Flex 进行数据库操作：

- 代码生成器
- 实体映射
- SQL 构建器

### 4. 数据库版本控制

使用 Flyway 管理数据库版本：

- 自动执行迁移脚本
- 版本控制和回滚

## 配置说明

### 主要配置文件

- **application.properties**: 主配置文件，包含通用配置
- **application-dev.properties**: 开发环境配置
- **application-prod.properties**: 生产环境配置

### 关键配置项

1. **数据库配置**

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/website?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
spring.datasource.username=root
spring.datasource.password=密码
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.type=com.zaxxer.hikari.HikariDataSource
```

2. **HikariCP 配置**

```properties
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.idle-timeout=300000
spring.datasource.hikari.connection-timeout=20000
```

3. **MyBatis-Flex 配置**

```properties
mybatis-flex.mapper-locations=classpath*:/mapper/**/*.xml
mybatis-flex.type-aliases-package=com.app.business.website.entity
mybatis-flex.configuration.map-underscore-to-camel-case=true
```

4. **Flyway 配置**

```properties
spring.flyway.enabled=true
spring.flyway.locations=classpath:db/migration
spring.flyway.baseline-on-migrate=true
spring.flyway.validate-on-migrate=true
```

5. **Sa-Token 配置**

```properties
sa-token.token-name=satoken
sa-token.timeout=2592000
sa-token.active-timeout=600
sa-token.is-concurrent=true
sa-token.is-share=false
sa-token.token-style=uuid
```

## 开发指南

### 代码生成

项目提供了 MyBatis-Flex 代码生成器，可以快速生成实体类、Mapper、Service 等代码。运行 `CodegenApplication` 类即可生成代码。

### 新增 API

1. 创建实体类（可通过代码生成器）
2. 创建 Mapper 接口（可通过代码生成器）
3. 创建 Service 接口和实现（可通过代码生成器）
4. 创建 Controller 类

### 异常处理

如需要添加自定义异常处理，可在 `GlobalExceptionHandler` 类中添加新的异常处理方法。

### 日志配置

项目使用 SLF4J + Logback 进行日志管理，可在 `logback-spring.xml` 文件中调整日志配置。

## 部署指南

### 构建项目

```bash
mvn clean package -DskipTests
```

### 运行项目

```bash
java -jar target/website-0.0.1-SNAPSHOT.jar
```

或指定环境配置：

```bash
java -jar -Dspring.profiles.active=prod target/website-0.0.1-SNAPSHOT.jar
```

## 注意事项

1. 生产环境部署前，务必修改数据库连接信息和密码
2. 定期备份数据库
3. 建议配置适当的服务器资源（CPU、内存）
4. 生产环境中禁用开发工具和调试功能

## 许可证

[此处可添加项目许可证信息]