<template>
  <div class="app-container">
    <header class="header" v-if="!isLoginPage">
      <div class="logo">
        <img src="/LOGO.png" alt="飞燕知识平台" class="logo-img" />
        <span>飞燕知识平台</span>
      </div>
      <nav class="nav">
        <router-link to="/">首页</router-link>
        <router-link to="/news?category=知识库">知识库</router-link>
        <template v-if="userStore.isLoggedIn">
          <router-link to="/publish">发布文章</router-link>
          <router-link to="/admin" v-if="userStore.isAdmin">管理面板</router-link>
          <el-dropdown>
            <span style="color: white; cursor: pointer;">
              {{ userStore.user?.nickname || userStore.user?.username }}
              <el-icon><ArrowDown /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="logout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </template>
        <template v-else>
          <router-link to="/login">登录</router-link>
        </template>
      </nav>
    </header>
    <main class="main-content" v-if="!isLoginPage">
      <router-view />
    </main>
    <router-view v-else />
    
    <footer class="footer" v-if="!isLoginPage">
      <div class="footer-content">
        <div class="footer-section footer-brand">
          <img src="/LOGO.png" alt="飞燕知识平台" class="footer-logo" />
          <p class="footer-slogan">专业的知识管理与分享平台</p>
        </div>
        
        <div class="footer-section footer-links">
          <h4>快速导航</h4>
          <router-link to="/">首页</router-link>
          <router-link to="/news?category=知识库">知识库</router-link>
          <router-link to="/publish" v-if="userStore.isLoggedIn">发布文章</router-link>
        </div>
        
        <div class="footer-section footer-contact">
          <h4>联系我们</h4>
          <div class="wechat-qr">
            <img src="/wxpic.jpg" alt="微信公众号" />
            <span>扫码关注公众号</span>
          </div>
        </div>
      </div>
      
      <div class="footer-bottom">
        <div class="footer-icp">
          <a href="https://beian.miit.gov.cn/" target="_blank" rel="noopener noreferrer">
            <img src="/工信部备案图标.png" alt="工信部备案" />
            <span>京ICP备XXXXXXXX号</span>
          </a>
          <a href="http://www.beian.gov.cn/" target="_blank" rel="noopener noreferrer">
            <img src="/公安备案图标.png" alt="公安备案" />
            <span>京公网安备XXXXXXXXXXX号</span>
          </a>
        </div>
        <p class="copyright">© 2024 飞燕知识平台 版权所有</p>
      </div>
    </footer>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from './stores/user'
import { ArrowDown } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const isLoginPage = computed(() => route.path === '/login')

const logout = () => {
  userStore.logout()
  router.push('/login')
}
</script>

<style scoped>
.logo-img {
  height: 32px;
  width: auto;
  border-radius: 4px;
}

.footer {
  background: var(--surface);
  backdrop-filter: blur(20px);
  -webkit-backdrop-filter: blur(20px);
  border-top: 1px solid var(--border);
  margin-top: auto;
  padding: var(--spacing-xl) var(--spacing-lg) var(--spacing-lg);
}

.footer-content {
  max-width: 1200px;
  margin: 0 auto;
  display: grid;
  grid-template-columns: 1fr 1fr 1fr;
  gap: var(--spacing-xl);
  padding-bottom: var(--spacing-lg);
  border-bottom: 1px solid var(--border);
}

.footer-section h4 {
  color: var(--text);
  font-size: 1rem;
  font-weight: 600;
  margin-bottom: var(--spacing-md);
}

.footer-brand {
  display: flex;
  flex-direction: column;
  align-items: flex-start;
}

.footer-logo {
  height: 48px;
  width: auto;
  border-radius: 8px;
  margin-bottom: var(--spacing-sm);
}

.footer-slogan {
  color: var(--text-muted);
  font-size: 0.875rem;
  margin: 0;
}

.footer-links {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-sm);
}

.footer-links a {
  color: var(--text-muted);
  text-decoration: none;
  font-size: 0.875rem;
  transition: var(--transition);
}

.footer-links a:hover {
  color: var(--primary);
}

.footer-contact {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.wechat-qr {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: var(--spacing-xs);
}

.wechat-qr img {
  width: 100px;
  height: 100px;
  border-radius: var(--radius-sm);
  border: 1px solid var(--border);
}

.wechat-qr span {
  color: var(--text-muted);
  font-size: 0.75rem;
}

.footer-bottom {
  max-width: 1200px;
  margin: 0 auto;
  padding-top: var(--spacing-lg);
  text-align: center;
}

.footer-icp {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: var(--spacing-xl);
  margin-bottom: var(--spacing-sm);
  flex-wrap: wrap;
}

.footer-icp a {
  display: flex;
  align-items: center;
  gap: var(--spacing-xs);
  color: var(--text-muted);
  text-decoration: none;
  font-size: 0.75rem;
  transition: var(--transition);
}

.footer-icp a:hover {
  color: var(--text);
}

.footer-icp a img {
  height: 16px;
  width: auto;
}

.copyright {
  color: var(--text-muted);
  font-size: 0.75rem;
  margin: 0;
}

@media (max-width: 768px) {
  .footer-content {
    grid-template-columns: 1fr;
    text-align: center;
  }
  
  .footer-brand {
    align-items: center;
  }
  
  .footer-links {
    align-items: center;
  }
  
  .footer-icp {
    flex-direction: column;
    gap: var(--spacing-sm);
  }
}
</style>
