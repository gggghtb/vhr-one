# 微人事管理系统 (vhr-one)

一个基于 Spring Boot + Vue.js 的前后端分离人力资源管理系统。

## 项目特性

- 🚀 基于 Spring Boot 2.7+ 和 Vue.js 3
- 🔐 Spring Security 安全认证
- 🗄️ MySQL 数据库 + Redis 缓存
- 📱 响应式设计，支持移动端
- 🔄 WebSocket 实时通信
- 📊 完整的 HR 管理功能

## 技术栈

### 后端
- Spring Boot 2.7+
- Spring Security
- MyBatis
- MySQL 8.0+
- Redis 6.0+
- Maven

### 前端
- Vue.js 3
- Element Plus
- Axios
- Vue Router
- Vuex

## 快速开始

### 1. 环境要求
- JDK 8+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+
- Node.js 14+

### 2. 数据库配置
```sql
CREATE DATABASE vhr CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. 配置文件
复制 `env.example` 为 `.env` 并配置：
```bash
# 数据库配置
DB_USERNAME=root
DB_PASSWORD=your_actual_password

# Redis 配置
REDIS_PASSWORD=your_redis_password

# 服务器端口
PORT=8082
```

### 4. 启动后端
```bash
mvn spring-boot:run
```

### 5. 启动前端
```bash
cd vuehr
npm install
npm run serve
```

## 项目结构

```
vhr-one/
├── src/main/java/com/example/vhrone/
│   ├── config/          # 配置类
│   ├── controller/      # 控制器
│   ├── mapper/          # MyBatis 映射器
│   ├── model/           # 实体类
│   ├── service/         # 服务层
│   └── utils/           # 工具类
├── src/main/resources/
│   ├── mapper/          # MyBatis XML 文件
│   └── application.properties
└── vuehr/               # 前端 Vue 项目
```

## 功能模块

- 👥 员工管理
- 💰 薪资管理
- 📚 培训管理
- 📊 统计报表
- 🔧 系统管理
- 👤 个人中心

## 部署说明

### 生产环境部署
1. 修改 `application.properties` 中的数据库和 Redis 配置
2. 使用 `mvn clean package` 打包
3. 运行 `java -jar target/vhr-one-0.0.1-SNAPSHOT.jar`

### Docker 部署
```bash
docker build -t vhr-one .
docker run -p 8082:8082 vhr-one
```

## 贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

## 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情

## 联系方式

如有问题或建议，请提交 Issue 或 Pull Request。

---

**注意**: 请确保在生产环境中使用强密码，并定期更新安全配置。
