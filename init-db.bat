@echo off
echo 正在初始化数据库...
mysql -u root -p"Aa1234567890!" < c:\test4\PKB\backend\src\main\resources\schema.sql
echo 数据库初始化完成！
pause
