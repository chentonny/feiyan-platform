# 飞燕知识平台

一个基于 Spring Boot + Vue 3 的前后端分离知识管理与分享平台，采用现代化UI设计，支持多种登录方式。

## 技术栈

### 后端
- **框架**: Spring Boot 3.2.0
- **数据库**: MySQL 8.0
- **ORM**: MyBatis 3.0.3 + Spring Data JPA
- **认证**: JWT (java-jwt 4.4.0)
- **安全**: Spring Security + CSRF 防护
- **缓存**: Redis (验证码存储)
- **短信服务**: 腾讯云短信 SDK

### 前端
- **框架**: Vue 3 + Vite 5
- **UI组件**: Element Plus
- **状态管理**: Pinia
- **路由**: Vue Router 4
- **HTTP客户端**: Axios
- **富文本编辑器**: TinyMCE
- **代码高亮**: Prism.js

## 功能特性

### 用户功能
- **多种登录方式**
  - 用户名密码登录
  - 手机短信验证码登录（腾讯云短信）
  - 微信扫码登录（需配置微信开放平台）
- **用户注册**
- **个人中心**

### 文章管理
- **文章发布**: 支持富文本编辑，可粘贴图片
- **代码高亮**: 支持多种编程语言语法高亮
- **代码复制**: 一键复制代码块
- **分类管理**: 文章分类的增删改查
- **标签管理**: 文章标签的增删改查
- **文章状态**: 支持发布/草稿状态切换，管理员将状态设置为关闭时，前端不可见
- **封面图片**: 支持上传文章封面

### 管理功能
- **用户管理**: 用户列表、权限管理
- **文章管理**: 文章审核、删除、状态管理
- **分类管理**: 分类的增删改查
- **标签管理**: 标签的增删改查

### UI/UX设计
- **现代化设计**: 深色主题 + 金色强调色
- **玻璃磨砂效果**: Glassmorphism 设计风格
- **响应式布局**: 完美适配桌面端和移动端
- **动态背景**: 渐变光球动画效果
- **设备检测**: 自动识别设备类型

## 项目结构

```
PKB/
├── backend/                    # 后端项目
│   ├── src/main/java/com/pkb/
│   │   ├── controller/         # 控制器层
│   │   ├── service/            # 服务层
│   │   ├── mapper/             # MyBatis Mapper
│   │   ├── entity/             # 实体类
│   │   ├── config/             # 配置类
│   │   └── common/             # 公共类
│   └── src/main/resources/
│       └── application.yml     # 配置文件
│
├── frontend/                   # 前端项目
│   ├── src/
│   │   ├── views/              # 页面组件
│   │   ├── api/                # API接口
│   │   ├── stores/             # Pinia状态管理
│   │   ├── router/             # 路由配置
│   │   ├── App.vue             # 根组件
│   │   └── style.css           # 全局样式
│   └── public/                 # 静态资源
│
└── uploads/                    # 上传文件目录
```

## 快速开始

### 环境要求
- JDK 17+
- Node.js 18+
- MySQL 8.0+
- Redis 6.0+
- Maven 3.6+

### 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE pkb DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 修改后端配置文件 `backend/src/main/resources/application.yml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/pkb?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai&useSSL=false
    username: root
    password: 你的数据库密码
  data:
    redis:
      host: localhost
      port: 6379
      password: 你的Redis密码（如有）
```

### 后端启动

```bash
cd backend
mvn spring-boot:run
```

后端服务将在 http://localhost:8080 启动

### 前端启动

```bash
cd frontend
npm install
npm run dev
```

前端服务将在 http://localhost:3000 启动

### 默认管理员账号
- 用户名: `admin`
- 密码: `admin123`

## 配置说明

### 短信服务配置

在 `application.yml` 中配置腾讯云短信：

```yaml
sms:
  appid: 你的短信APPID
  appkey: 你的短信AppKey
  template-id: 你的短信模板ID
  sign-name: 你的短信签名
```

### 微信登录配置

在 `application.yml` 中配置微信开放平台：

```yaml
wechat:
  open:
    appid: 你的微信开放平台AppID
    appsecret: 你的微信开放平台AppSecret
    redirect-uri: http://你的域名/api/auth/wechat/callback
```

### 文件上传配置

```yaml
file:
  upload-path: 你的文件上传路径/
```

## API接口文档

### 认证接口
| 接口 | 方法 | 说明 |
|------|------|------|
| /api/auth/login | POST | 用户名密码登录 |
| /api/auth/register | POST | 用户注册 |
| /api/auth/sms/send | POST | 发送短信验证码 |
| /api/auth/sms/login | POST | 短信验证码登录 |
| /api/auth/wechat/qrcode | GET | 获取微信登录二维码 |
| /api/auth/wechat/check | GET | 检查微信扫码状态 |

### 文章接口
| 接口 | 方法 | 说明 |
|------|------|------|
| /api/news | GET | 获取文章列表 |
| /api/news/{id} | GET | 获取文章详情 |
| /api/news | POST | 发布文章 |
| /api/news/{id} | PUT | 更新文章 |
| /api/news/{id} | DELETE | 删除文章 |

### 分类接口
| 接口 | 方法 | 说明 |
|------|------|------|
| /api/categories | GET | 获取分类列表 |
| /api/categories | POST | 创建分类 |
| /api/categories/{id} | PUT | 更新分类 |
| /api/categories/{id} | DELETE | 删除分类 |

### 标签接口
| 接口 | 方法 | 说明 |
|------|------|------|
| /api/tags | GET | 获取标签列表 |
| /api/tags | POST | 创建标签 |
| /api/tags/{id} | PUT | 更新标签 |
| /api/tags/{id} | DELETE | 删除标签 |

## 安全特性

- **SQL注入防护**: 使用 MyBatis 预编译语句
- **CSRF防护**: Spring Security CSRF Token
- **XSS防护**: 安全头配置
- **密码加密**: BCrypt 哈希算法
- **JWT认证**: 无状态会话管理

## 页面截图

### 登录页面
- 支持密码登录和短信验证码登录

- 现代化玻璃磨砂设计

- 动态渐变背景

  ![image-20260416083915007](http://xmczc.oss-cn-hangzhou.aliyuncs.com/img/image-20260416083915007.png)

  ![image-20260416084009326](http://xmczc.oss-cn-hangzhou.aliyuncs.com/img/image-20260416084009326.png)

  

### 首页
- 文章列表展示

  ![2026-04-16_08-15-09](http://xmczc.oss-cn-hangzhou.aliyuncs.com/img/2026-04-16_08-15-09.png)

- 分类筛选

- 响应式布局

### 管理面板
- 用户管理

  ![image-20260416084206537](http://xmczc.oss-cn-hangzhou.aliyuncs.com/img/image-20260416084206537.png)

- 文章管理

  ![image-20260416084227793](http://xmczc.oss-cn-hangzhou.aliyuncs.com/img/image-20260416084227793.png)

- 分类管理

  ![image-20260416084511564](http://xmczc.oss-cn-hangzhou.aliyuncs.com/img/image-20260416084511564.png)

- 标签管理

  ![image-20260416084422406](http://xmczc.oss-cn-hangzhou.aliyuncs.com/img/image-20260416084422406.png)

## 开发说明

### 前端开发
```bash
cd frontend
npm run dev     # 开发模式
npm run build   # 生产构建
```

### 后端开发
```bash
cd backend
mvn spring-boot:run    # 运行开发服务器
mvn package            # 打包
```

## 部署说明

### 后端部署
```bash
cd backend
mvn clean package -DskipTests
java -jar target/pkb-news-1.0.0.jar
```

### 前端部署
```bash
cd frontend
npm run build
# 将 dist 目录部署到 Nginx 或其他静态服务器
```

### Nginx 配置示例
```nginx
server {
    listen 80;
    server_name your-domain.com;
    
    location / {
        root /path/to/dist;
        try_files $uri $uri/ /index.html;
    }
    
    location /api {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

## 许可证

MIT License

## 联系方式

如有问题或建议，请通过以下方式联系：
- 微信公众号：扫描页脚二维码关注
