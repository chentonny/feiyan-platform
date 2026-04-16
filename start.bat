@echo off
echo ========================================
echo 时事军事新闻平台 - 启动脚本
echo ========================================
echo.

echo [1/3] 检查MySQL数据库...
echo 请确保MySQL已启动，并执行以下SQL创建数据库:
echo source c:/test4/PKB/backend/src/main/resources/schema.sql
echo.

echo [2/3] 启动后端服务...
cd c:\test4\PKB\backend
start cmd /k "mvn spring-boot:run"
echo 后端服务启动中... (端口: 8080)
echo.

echo [3/3] 启动前端服务...
cd c:\test4\PKB\frontend
start cmd /k "npm install && npm run dev"
echo 前端服务启动中... (端口: 3000)
echo.

echo ========================================
echo 启动完成！
echo 后端地址: http://localhost:8080
echo 前端地址: http://localhost:3000
echo 默认管理员: admin / admin123
echo ========================================
pause
