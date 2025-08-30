# 生产环境部署指南

## Railway 部署步骤

### 1. 注册 Railway 账号
- 访问 https://railway.app/
- 使用 GitHub 账号登录

### 2. 创建新项目
- 点击 "New Project"
- 选择 "Deploy from GitHub repo"

### 3. 连接 GitHub 仓库
- 将代码推送到 GitHub
- 在 Railway 中选择你的仓库

### 4. 配置环境变量
在 Railway 项目设置中添加以下环境变量：
```
PORT=8082
SPRING_PROFILES_ACTIVE=prod
```

### 5. 部署
- Railway 会自动检测 Java 项目
- 使用 Procfile 中的命令启动应用
- 部署完成后会提供访问 URL

## 本地测试部署

### 1. 构建项目
```bash
mvn clean package -DskipTests
```

### 2. 运行应用
```bash
java -jar target/vhr-one-0.0.1-SNAPSHOT.jar
```

### 3. 访问应用
- 本地：http://localhost:8082/index.html
- 生产：https://your-app-name.railway.app/index.html

## 注意事项

1. **数据库配置**：生产环境需要配置真实的数据库
2. **Redis 配置**：生产环境需要配置 Redis 服务
3. **安全配置**：生产环境建议配置具体的 CORS 域名
4. **日志监控**：生产环境建议配置日志收集

## 故障排除

1. **端口问题**：确保使用 `PORT` 环境变量
2. **内存问题**：调整 JVM 参数
3. **数据库连接**：检查数据库配置
4. **日志查看**：在 Railway 控制台查看日志
