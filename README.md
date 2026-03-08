# 🌱 Spring Boot 学习项目：用户管理系统 (Spring Demo)

你好！这是我的**第一个 Spring Boot 学习项目**。本项目是一个基于 Spring Boot 构建的简单且规范的 RESTful API 示例，实现了对用户数据的增删改查（CRUD）功能，并且集成了数据校验和统一异常处理等后端开发常用特性。

---

## 🛠️ 技术栈 (Tech Stack)

作为入门全家桶，本项目主要使用了以下技术：

- **核心框架**：Spring Boot 3.x
- **Web 框架**：Spring Web (提供 RESTful 接口)
- **数据访问**：Spring Data JPA / Hibernate (ORM 框架，用于操作数据库)
- **数据库**：MySQL 8 (使用 HikariCP 连接池)
- **数据校验**：Spring Boot Starter Validation (基于 Hibernate Validator 实现对传入 DTO 的严格校验)

---

## ✨ 核心特性与学习点

1. **RESTful API 设计**：使用了 `@RestController`, `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping` 等注解规范化定义接口。
2. **DTO 模式**：引入了 `UserDTO`，实现了前后端数据传输对象与底层数据库实体（Entity）的隔离。
3. **参数校验**：在 DTO 中使用 `@NotNull`, `@NotBlank`, `@Length`, `@Email` 等注解，结合 `@Validated` 在 Controller 层拦截并校验非法参数。
4. **统一响应格式**：自定义了 `ResponseMessage<T>` 泛型类，统一封装后端返回给前端的数据结构（包含 `code`, `message`, `data`）。

---

## 🚀 接口文档 (API Endpoints)

所有的接口路径前缀均为 `/user`:

| 请求方法 | 接口路径 | 说明 | 请求参数/Body |
| :---: | :--- | :--- | :--- |
| **POST** | `/user` | 🌟 新增用户 | JSON: 包含 `username`, `password`, `email`, `phone` |
| **GET** | `/user/{id}` | 🔍 根据ID查询用户 | 路径参数: `id` |
| **PUT** | `/user` | ✏️ 修改/更新用户信息 | JSON: 包含 `id` 和修改后的信息 |
| **DELETE**| `/user/{id}` | 🗑️ 删除用户 | 路径参数: `id` |

**新增/修改用户的请求体 (UserDTO) 示例：**
```json
{
    "username": "kaze_user",
    "password": "password123",
    "email": "user@example.com",
    "phone": "13800138000"
}
```

---

## ⚙️ 运行与配置说明

### 1. 数据库准备
在运行项目前，请确保你已安装 MySQL 并在本地创建了名为 `spring` 的数据库。
项目的数据库连接配置在 `src/main/resources/application.properties` 中：

```properties
# 数据库连接信息
spring.datasource.url=jdbc:mysql://localhost:3306/spring?serverTimezone=UTC-8
spring.datasource.username=root
spring.datasource.password=123456
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate 配置
spring.jpa.hibernate.ddl-auto=update # 自动更新数据库表结构
spring.jpa.show-sql=true             # 在控制台打印 SQL 语句
```
*(注意：请根据你本地的 MySQL 环境修改对应的密码 `123456`)*

### 2. 启动项目
确保你已配置好 Java 运行环境（JDK 17及以上）。在项目根目录打开终端，运行以下命令启动服务：

**对于 Windows 环境:**
```bash
.\mvnw.cmd spring-boot:run
```
或者直接再IDEA中运行UserController
项目成功启动后，将默认运行在 `http://localhost:9000`。

---

## 📝 待办与优化方向 (TODO)
- [ ] 完善全局异常处理（`GlobalExceptionHandlerAdvice`），拦截并友好返回 Validation 校验失败时的异常信息。
- [ ] 引入 Swagger 或 SpringDoc 自动生成在线接口文档。
- [ ] 增加单元测试，对业务逻辑进行完善覆盖。
- [ ] 学习并结合 MyBatis-Plus 替换/对比 JPA 的使用体验。

---
*✨ 记录代码点滴 ✨*
