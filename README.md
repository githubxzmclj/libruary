# 邻阅图书馆图书信息管理系统

一个基于Spring Boot和Vue的前后端一体化图书管理系统。

## 技术栈

- **后端**：Spring Boot 2.7.15, Java 8, MyBatis-Plus, SQL Server
- **前端**：Vue 2.7.7, Vite
- **构建工具**：Maven, npm

## 项目结构

```
├── src/                     # 源代码目录
│   ├── main/                # 主要代码
│   │   ├── java/com/libruary/  # Java源代码
│   │   │   ├── controller/   # 控制器
│   │   │   ├── service/      # 服务层
│   │   │   ├── mapper/       # MyBatis映射器
│   │   │   ├── entity/       # 实体类
│   │   │   └── MainApplication.java # 应用入口
│   │   └── resources/        # 资源文件
│   │       ├── static/       # 静态资源（Vue构建后的文件）
│   │       ├── templates/    # 模板文件
│   │       ├── mapper/       # MyBatis XML映射文件
│   │       └── application.yml # 应用配置
│   └── test/                # 测试代码
├── src/                     # Vue前端源代码
│   ├── components/          # Vue组件
│   ├── assets/              # 静态资源
│   ├── utils/               # 工具函数
│   ├── App.vue              # 根组件
│   └── main.js              # 前端入口
├── build-frontend.ps1       # 前端构建脚本
├── init-database.sql        # 数据库初始化脚本
├── pom.xml                  # Maven配置
└── package.json             # npm配置
```

## 快速开始

### 环境要求

- JDK 8
- Maven 3.6+ 
- Node.js 14+ 
- SQL Server 2017+ 

### 数据库配置

1. 创建数据库 `LibruaryDB`
2. 执行 `init-database.sql` 脚本初始化表结构和示例数据
3. 修改 `src/main/resources/application.yml` 中的数据库连接配置

### 构建和运行

#### 方法一：分步构建

1. 构建前端并集成到Spring Boot

```powershell
# 运行前端构建脚本
.uild-frontend.ps1
```

2. 运行Spring Boot应用

```powershell
# 使用Maven启动应用
mvn spring-boot:run
```

#### 方法二：使用npm脚本

```powershell
# 构建前端并启动Spring Boot应用
npm run build-and-start
```

## 功能说明

### 登录功能

系统提供两个示例账号：
- 管理员账号：`admin` / `admin123`
- 普通用户账号：`user` / `user123`

### 开发模式

在开发过程中，可以分别启动前端和后端服务：

1. 启动Spring Boot后端

```powershell
mvn spring-boot:run
```

2. 启动Vue前端开发服务器

```powershell
npm run dev
```

## 注意事项

1. 本项目使用明文密码存储，仅用于演示目的。在实际生产环境中，请使用BCrypt等加密算法处理密码。
2. 项目使用简单的token机制，在实际生产环境中，建议使用JWT等更安全的认证方式。
3. 数据库连接配置需要根据实际环境进行修改。
