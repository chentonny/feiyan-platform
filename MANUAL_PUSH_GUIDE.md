# GitHub 手动推送指南

## 问题：网络连接超时

当前网络无法直接连接 GitHub HTTPS 服务。可能原因：
- 需要开启 VPN
- 防火墙/杀毒软件拦截

## 解决方案

### 方案一：开启 VPN 后重试

1. 开启你的 VPN 软件
2. 连接成功后，打开命令行执行：

```bash
cd c:\test4\PKB
git push -u origin main
```

### 方案二：使用 GitHub Desktop

1. 下载安装 [GitHub Desktop](https://desktop.github.com/)
2. 登录你的 GitHub 账号 (chentonny)
3. 点击 File → Add Local Repository
4. 选择 `c:\test4\PKB` 目录
5. 点击 "Publish repository"
6. Repository name 填写：`feiyan-platform`
7. 点击 "Publish repository"

### 方案三：使用 VS Code

1. 打开 VS Code
2. 打开文件夹 `c:\test4\PKB`
3. 点击左侧源代码管理图标
4. 点击 "..." → "远程" → "添加远程存储库"
5. 输入：`https://github.com/chentonny/feiyan-platform.git`
6. 点击 "发布分支"

### 方案四：配置代理（如果你有代理）

```bash
# 设置代理（替换 127.0.0.1:7890 为你的代理地址）
git config --global http.proxy http://127.0.0.1:7890
git config --global https.proxy http://127.0.0.1:7890

# 推送
cd c:\test4\PKB
git push -u origin main
```

## 当前 Git 状态

- ✅ Git 仓库已初始化
- ✅ 代码已提交 (121 个文件)
- ✅ 远程仓库已配置
- ⏳ 等待推送

## 推送成功后

访问你的仓库：https://github.com/chentonny/feiyan-platform
