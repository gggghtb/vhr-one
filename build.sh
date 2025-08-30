#!/bin/bash
# 构建脚本
echo "开始构建项目..."

# 清理并打包
mvn clean package -DskipTests

echo "构建完成！"
