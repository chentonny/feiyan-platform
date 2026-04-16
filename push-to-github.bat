@echo off
set REPO_NAME=feiyan-platform
set GITHUB_USER=chentonny

git config user.name "chentonny"
git config user.email "837860403@qq.com"

set /p TOKEN="Please paste your GitHub Personal Access Token: "

git remote add origin https://%GITHUB_USER%:%TOKEN%@github.com/%GITHUB_USER%/%REPO_NAME%.git 2>nul
if %errorlevel% neq 0 (
    git remote set-url origin https://%GITHUB_USER%:%TOKEN%@github.com/%GITHUB_USER%/%REPO_NAME%.git
)

git branch -M main
git push -u origin main

echo Done! Visit: https://github.com/%GITHUB_USER%/%REPO_NAME%
pause
