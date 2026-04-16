# GitHub 上传指南

## 已完成的准备工作

✅ 已创建 `.gitignore` 文件，屏蔽敏感配置
✅ 已创建 `application-template.yml` 配置模板
✅ 已将 `application.yml` 中的敏感信息替换为占位符
✅ 已初始化 Git 仓库并提交代码

## 上传到 GitHub 的步骤

### 方法一：通过 GitHub 网站创建仓库（推荐）

#### 1. 在 GitHub 网站上创建新仓库

1. 登录 [GitHub](https://github.com)
2. 点击右上角 `+` 号，选择 `New repository`
3. 填写仓库信息：
   - Repository name: `pkb-knowledge-platform`（或你喜欢的名称）
   - Description: `飞燕知识平台 - Spring Boot + Vue 3 知识管理系统`
   - 选择 `Public` 或 `Private`
   - **不要勾选** `Add a README file`（我们已经有 README 了）
   - **不要勾选** `Add .gitignore`（我们已经有了）
4. 点击 `Create repository`

#### 2. 推送代码到 GitHub

创建仓库后，GitHub 会显示推送命令。在项目目录下执行：

```bash
# 添加远程仓库（替换 YOUR_USERNAME 为你的 GitHub 用户名）
git remote add origin https://github.com/YOUR_USERNAME/pkb-knowledge-platform.git

# 推送代码到 GitHub
git branch -M main
git push -u origin main
```

### 方法二：使用 SSH（如果已配置 SSH 密钥）

```bash
git remote add origin git@github.com:YOUR_USERNAME/pkb-knowledge-platform.git
git branch -M main
git push -u origin main
```

## 配置本地开发环境

上传完成后，在本地开发时需要：

1. 复制配置模板：
```bash
cp backend/src/main/resources/application-template.yml backend/src/main/resources/application-local.yml
```

2. 修改 `application-local.yml`，填入真实的配置信息

3. 启动时使用本地配置：
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

或者在 `application.yml` 中直接修改（注意不要提交敏感信息）

## 敏感信息说明

以下配置已替换为占位符，请替换为你自己的值：

| 配置项 | 占位符 | 说明 |
|--------|--------|------|
| 数据库用户名 | YOUR_DATABASE_USERNAME | MySQL 用户名 |
| 数据库密码 | YOUR_DATABASE_PASSWORD | MySQL 密码 |
| Redis密码 | YOUR_REDIS_PASSWORD | Redis 密码（如无密码可留空） |
| JWT密钥 | YOUR_JWT_SECRET_KEY... | JWT 签名密钥，建议32位以上随机字符串 |
| 上传路径 | YOUR_UPLOAD_PATH/ | 文件上传目录 |
| 短信APPID | YOUR_SMS_APPID | 腾讯云短信 APPID |
| 短信AppKey | YOUR_SMS_APPKEY | 腾讯云短信 AppKey |
| 短信模板ID | YOUR_SMS_TEMPLATE_ID | 腾讯云短信模板 ID |
| 短信签名 | YOUR_SMS_SIGN_NAME | 腾讯云短信签名 |
| 微信AppID | YOUR_WECHAT_OPEN_APPID | 微信开放平台 AppID |
| 微信AppSecret | YOUR_WECHAT_OPEN_APPSECRET | 微信开放平台 AppSecret |

## 后续更新代码

以后修改代码后，使用以下命令更新到 GitHub：

```bash
# 查看修改的文件
git status

# 添加所有修改
git add .

# 提交修改
git commit -m "描述你的修改"

# 推送到 GitHub
git push
```
