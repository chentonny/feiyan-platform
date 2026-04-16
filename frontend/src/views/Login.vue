<template>
  <div class="login-container">
    <div class="login-background">
      <div class="gradient-orb orb-1"></div>
      <div class="gradient-orb orb-2"></div>
      <div class="gradient-orb orb-3"></div>
    </div>
    
    <div class="login-box">
      <div class="login-header">
        <div class="logo-icon">
          <img src="/LOGO.png" alt="飞燕知识平台" class="login-logo-img" />
        </div>
        <h1 class="login-title">飞燕知识平台</h1>
        <p class="login-subtitle">专业的知识管理与分享平台</p>
      </div>
      
      <div class="login-tabs">
        <button 
          :class="['tab-btn', { active: activeTab === 'password' }]" 
          @click="activeTab = 'password'"
        >
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <rect x="3" y="11" width="18" height="11" rx="2" ry="2"/>
            <path d="M7 11V7a5 5 0 0 1 10 0v4"/>
          </svg>
          密码登录
        </button>
        <button 
          :class="['tab-btn', { active: activeTab === 'sms' }]" 
          @click="activeTab = 'sms'"
        >
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <path d="M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07 19.5 19.5 0 0 1-6-6 19.79 19.79 0 0 1-3.07-8.67A2 2 0 0 1 4.11 2h3a2 2 0 0 1 2 1.72 12.84 12.84 0 0 0 .7 2.81 2 2 0 0 1-.45 2.11L8.09 9.91a16 16 0 0 0 6 6l1.27-1.27a2 2 0 0 1 2.11-.45 12.84 12.84 0 0 0 2.81.7A2 2 0 0 1 22 16.92z"/>
          </svg>
          短信登录
        </button>
      </div>
      
      <div class="login-form-container">
        <transition name="fade" mode="out-in">
          <div v-if="activeTab === 'password'" key="password" class="form-panel">
            <el-form :model="passwordForm" :rules="passwordRules" ref="passwordFormRef">
              <el-form-item prop="username">
                <el-input 
                  v-model="passwordForm.username" 
                  placeholder="请输入用户名" 
                  prefix-icon="User"
                  size="large"
                />
              </el-form-item>
              <el-form-item prop="password">
                <el-input 
                  v-model="passwordForm.password" 
                  type="password" 
                  placeholder="请输入密码" 
                  prefix-icon="Lock" 
                  show-password
                  size="large"
                  @keyup.enter="handlePasswordLogin"
                />
              </el-form-item>
              <el-form-item>
                <el-button 
                  type="primary" 
                  @click="handlePasswordLogin" 
                  :loading="loading" 
                  class="login-btn"
                  size="large"
                >
                  登录
                </el-button>
              </el-form-item>
            </el-form>
          </div>
          
          <div v-else key="sms" class="form-panel">
            <el-form :model="smsForm" :rules="smsRules" ref="smsFormRef">
              <el-form-item prop="phone">
                <el-input 
                  v-model="smsForm.phone" 
                  placeholder="请输入手机号" 
                  prefix-icon="Phone"
                  size="large"
                >
                  <template #prepend>+86</template>
                </el-input>
              </el-form-item>
              <el-form-item prop="code">
                <div class="code-input-wrapper">
                  <el-input 
                    v-model="smsForm.code" 
                    placeholder="请输入验证码" 
                    prefix-icon="Key"
                    size="large"
                    maxlength="6"
                    @keyup.enter="handleSmsLogin"
                  />
                  <el-button 
                    :disabled="countdown > 0" 
                    @click="handleSendCode"
                    :loading="sendingCode"
                    class="code-btn"
                    size="large"
                  >
                    {{ countdown > 0 ? `${countdown}s` : '获取验证码' }}
                  </el-button>
                </div>
              </el-form-item>
              <el-form-item>
                <el-button 
                  type="primary" 
                  @click="handleSmsLogin" 
                  :loading="loading" 
                  class="login-btn"
                  size="large"
                >
                  登录
                </el-button>
              </el-form-item>
            </el-form>
          </div>
        </transition>
      </div>
      
      <div class="divider">
        <span>其他登录方式</span>
      </div>
      
      <div class="social-login">
        <button class="social-btn wechat" @click="handleWechatLogin" title="微信登录">
          <svg viewBox="0 0 24 24" fill="currentColor">
            <path d="M8.691 2.188C3.891 2.188 0 5.476 0 9.53c0 2.212 1.17 4.203 3.002 5.55a.59.59 0 0 1 .213.665l-.39 1.48c-.019.07-.048.141-.048.213 0 .163.13.295.29.295a.326.326 0 0 0 .167-.054l1.903-1.114a.864.864 0 0 1 .717-.098 10.16 10.16 0 0 0 2.837.403c.276 0 .543-.027.811-.05-.857-2.578.157-4.972 1.932-6.446 1.703-1.415 3.882-1.98 5.853-1.838-.576-3.583-4.196-6.348-8.596-6.348zM5.785 5.991c.642 0 1.162.529 1.162 1.18a1.17 1.17 0 0 1-1.162 1.178A1.17 1.17 0 0 1 4.623 7.17c0-.651.52-1.18 1.162-1.18zm5.813 0c.642 0 1.162.529 1.162 1.18a1.17 1.17 0 0 1-1.162 1.178 1.17 1.17 0 0 1-1.162-1.178c0-.651.52-1.18 1.162-1.18zm5.34 2.867c-1.797-.052-3.746.512-5.28 1.786-1.72 1.428-2.687 3.72-1.78 6.22.942 2.453 3.666 4.229 6.884 4.229.826 0 1.622-.12 2.361-.336a.722.722 0 0 1 .598.082l1.584.926a.272.272 0 0 0 .14.047c.134 0 .24-.111.24-.247 0-.06-.023-.12-.038-.177l-.327-1.233a.582.582 0 0 1-.023-.156.49.49 0 0 1 .201-.398C23.024 18.48 24 16.82 24 14.98c0-3.21-2.931-5.837-6.656-6.088V8.89c-.135-.01-.27-.027-.407-.03zm-2.53 3.274c.535 0 .969.44.969.982a.976.976 0 0 1-.969.983.976.976 0 0 1-.969-.983c0-.542.434-.982.97-.982zm4.844 0c.535 0 .969.44.969.982a.976.976 0 0 1-.969.983.976.976 0 0 1-.969-.983c0-.542.434-.982.969-.982z"/>
          </svg>
        </button>
      </div>
      
      <div class="login-footer">
        <p>还没有账号？<router-link to="/login" @click="showRegister = true">立即注册</router-link></p>
      </div>
    </div>
    
    <el-dialog 
      v-model="wechatDialogVisible" 
      title="微信扫码登录" 
      width="360px"
      :close-on-click-modal="false"
      class="wechat-dialog"
    >
      <div class="qrcode-container">
        <div v-if="qrcodeLoading" class="qrcode-loading">
          <el-icon class="is-loading"><Loading /></el-icon>
          <p>正在生成二维码...</p>
        </div>
        <div v-else-if="qrcodeUrl" class="qrcode-wrapper">
          <img :src="qrcodeUrl" alt="微信登录二维码" class="qrcode-image" />
          <p class="qrcode-tip">请使用微信扫描二维码登录</p>
        </div>
        <div v-else class="qrcode-error">
          <el-icon><WarningFilled /></el-icon>
          <p>二维码生成失败</p>
          <el-button type="primary" size="small" @click="getWechatQrCode">重新获取</el-button>
        </div>
      </div>
    </el-dialog>
    
    <el-dialog 
      v-model="showRegister" 
      title="注册账号" 
      width="420px"
      class="register-dialog"
    >
      <el-form :model="registerForm" :rules="registerRules" ref="registerFormRef" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="registerForm.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="registerForm.password" type="password" placeholder="请输入密码" show-password />
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input v-model="registerForm.confirmPassword" type="password" placeholder="请确认密码" show-password />
        </el-form-item>
        <el-form-item label="昵称" prop="nickname">
          <el-input v-model="registerForm.nickname" placeholder="请输入昵称" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="showRegister = false">取消</el-button>
        <el-button type="primary" @click="handleRegister" :loading="registerLoading">注册</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { Loading, WarningFilled } from '@element-plus/icons-vue'
import { login, register } from '../api/user'
import { useUserStore } from '../stores/user'
import api from '../api/index'

const router = useRouter()
const userStore = useUserStore()

const activeTab = ref('password')
const loading = ref(false)
const sendingCode = ref(false)
const countdown = ref(0)
const showRegister = ref(false)
const registerLoading = ref(false)

const passwordFormRef = ref(null)
const smsFormRef = ref(null)
const registerFormRef = ref(null)

const wechatDialogVisible = ref(false)
const qrcodeUrl = ref('')
const qrcodeLoading = ref(false)
let wechatCheckTimer = null

const passwordForm = reactive({
  username: '',
  password: ''
})

const smsForm = reactive({
  phone: '',
  code: ''
})

const registerForm = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  nickname: ''
})

const passwordRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
}

const smsRules = {
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' }
  ],
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
    { pattern: /^\d{6}$/, message: '请输入6位数字验证码', trigger: 'blur' }
  ]
}

const validateConfirmPassword = (rule, value, callback) => {
  if (value !== registerForm.password) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

const registerRules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    { validator: validateConfirmPassword, trigger: 'blur' }
  ],
  nickname: [{ required: true, message: '请输入昵称', trigger: 'blur' }]
}

const handlePasswordLogin = async () => {
  const valid = await passwordFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  loading.value = true
  try {
    const res = await login(passwordForm)
    userStore.setUser(res.data.user, res.data.token)
    ElMessage.success('登录成功')
    router.push('/')
  } finally {
    loading.value = false
  }
}

const handleSendCode = async () => {
  if (!smsForm.phone || !/^1[3-9]\d{9}$/.test(smsForm.phone)) {
    ElMessage.warning('请输入正确的手机号')
    return
  }
  
  sendingCode.value = true
  try {
    await api.post('/auth/sms/send', { phone: smsForm.phone })
    ElMessage.success('验证码已发送')
    countdown.value = 60
    const timer = setInterval(() => {
      countdown.value--
      if (countdown.value <= 0) {
        clearInterval(timer)
      }
    }, 1000)
  } finally {
    sendingCode.value = false
  }
}

const handleSmsLogin = async () => {
  const valid = await smsFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  loading.value = true
  try {
    const res = await api.post('/auth/sms/login', { 
      phone: smsForm.phone, 
      code: smsForm.code 
    })
    userStore.setUser(res.data.user, res.data.token)
    ElMessage.success('登录成功')
    router.push('/')
  } finally {
    loading.value = false
  }
}

const handleWechatLogin = async () => {
  wechatDialogVisible.value = true
  await getWechatQrCode()
}

const getWechatQrCode = async () => {
  qrcodeLoading.value = true
  qrcodeUrl.value = ''
  
  try {
    const res = await api.get('/auth/wechat/qrcode')
    qrcodeUrl.value = res.data.qrcodeUrl
    
    startWechatCheck(res.data.ticket)
  } catch (error) {
    ElMessage.error('获取微信二维码失败')
  } finally {
    qrcodeLoading.value = false
  }
}

const startWechatCheck = (ticket) => {
  if (wechatCheckTimer) {
    clearInterval(wechatCheckTimer)
  }
  
  wechatCheckTimer = setInterval(async () => {
    try {
      const res = await api.get('/auth/wechat/check', { params: { ticket } })
      
      if (res.data.status === 'success') {
        clearInterval(wechatCheckTimer)
        wechatDialogVisible.value = false
        userStore.setUser(res.data.user, res.data.token)
        ElMessage.success('登录成功')
        router.push('/')
      } else if (res.data.status === 'expired') {
        clearInterval(wechatCheckTimer)
        ElMessage.warning('二维码已过期，请重新获取')
        qrcodeUrl.value = ''
      }
    } catch (error) {
      console.error('检查微信登录状态失败', error)
    }
  }, 2000)
}

const handleRegister = async () => {
  const valid = await registerFormRef.value.validate().catch(() => false)
  if (!valid) return
  
  registerLoading.value = true
  try {
    await register({
      username: registerForm.username,
      password: registerForm.password,
      nickname: registerForm.nickname
    })
    ElMessage.success('注册成功，请登录')
    showRegister.value = false
    passwordForm.username = registerForm.username
    activeTab.value = 'password'
  } finally {
    registerLoading.value = false
  }
}

onUnmounted(() => {
  if (wechatCheckTimer) {
    clearInterval(wechatCheckTimer)
  }
})
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  position: relative;
  overflow: hidden;
  background: linear-gradient(135deg, #0F172A 0%, #1E293B 50%, #1a1a2e 100%);
  padding: 24px;
}

.login-background {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  overflow: hidden;
  pointer-events: none;
}

.gradient-orb {
  position: absolute;
  border-radius: 50%;
  filter: blur(80px);
  opacity: 0.4;
}

.orb-1 {
  width: 400px;
  height: 400px;
  background: linear-gradient(135deg, #F59E0B, #D97706);
  top: -100px;
  right: -100px;
  animation: float 8s ease-in-out infinite;
}

.orb-2 {
  width: 300px;
  height: 300px;
  background: linear-gradient(135deg, #8B5CF6, #7C3AED);
  bottom: -50px;
  left: -50px;
  animation: float 10s ease-in-out infinite reverse;
}

.orb-3 {
  width: 200px;
  height: 200px;
  background: linear-gradient(135deg, #06B6D4, #0891B2);
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  animation: pulse 6s ease-in-out infinite;
}

@keyframes float {
  0%, 100% { transform: translateY(0) rotate(0deg); }
  50% { transform: translateY(-30px) rotate(5deg); }
}

@keyframes pulse {
  0%, 100% { transform: translate(-50%, -50%) scale(1); opacity: 0.3; }
  50% { transform: translate(-50%, -50%) scale(1.2); opacity: 0.5; }
}

.login-box {
  background: rgba(30, 41, 59, 0.8);
  backdrop-filter: blur(20px);
  -webkit-backdrop-filter: blur(20px);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 24px;
  padding: 40px;
  width: 100%;
  max-width: 440px;
  box-shadow: 0 25px 50px -12px rgba(0, 0, 0, 0.5);
  position: relative;
  z-index: 1;
}

.login-header {
  text-align: center;
  margin-bottom: 32px;
}

.logo-icon {
  width: 56px;
  height: 56px;
  margin: 0 auto 16px;
  color: #F59E0B;
}

.logo-icon svg {
  width: 100%;
  height: 100%;
}

.login-logo-img {
  width: 100%;
  height: 100%;
  object-fit: contain;
  border-radius: 8px;
}

.login-title {
  font-family: 'Fira Code', monospace;
  font-size: 24px;
  font-weight: 600;
  color: #F8FAFC;
  margin: 0 0 8px;
}

.login-subtitle {
  font-size: 14px;
  color: #94A3B8;
  margin: 0;
}

.login-tabs {
  display: flex;
  gap: 8px;
  margin-bottom: 24px;
}

.tab-btn {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 12px 16px;
  background: rgba(255, 255, 255, 0.05);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 12px;
  color: #94A3B8;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
}

.tab-btn svg {
  width: 18px;
  height: 18px;
}

.tab-btn:hover {
  background: rgba(255, 255, 255, 0.1);
  color: #F8FAFC;
}

.tab-btn.active {
  background: rgba(245, 158, 11, 0.15);
  border-color: rgba(245, 158, 11, 0.3);
  color: #F59E0B;
}

.login-form-container {
  min-height: 180px;
}

.form-panel {
  width: 100%;
}

.login-btn {
  width: 100%;
  height: 48px;
  font-size: 16px;
  font-weight: 600;
  border-radius: 12px;
}

.code-input-wrapper {
  display: flex;
  gap: 12px;
}

.code-input-wrapper .el-input {
  flex: 1;
}

.code-btn {
  flex-shrink: 0;
  width: 120px;
  height: 40px;
  background: rgba(245, 158, 11, 0.15) !important;
  border: 1px solid rgba(245, 158, 11, 0.3) !important;
  color: #F59E0B !important;
  border-radius: 8px;
  font-weight: 500;
}

.code-btn:hover:not(:disabled) {
  background: rgba(245, 158, 11, 0.25) !important;
}

.code-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.divider {
  display: flex;
  align-items: center;
  margin: 24px 0;
}

.divider::before,
.divider::after {
  content: '';
  flex: 1;
  height: 1px;
  background: rgba(255, 255, 255, 0.1);
}

.divider span {
  padding: 0 16px;
  font-size: 12px;
  color: #64748B;
}

.social-login {
  display: flex;
  justify-content: center;
  gap: 16px;
}

.social-btn {
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: rgba(255, 255, 255, 0.05);
  border: 1px solid rgba(255, 255, 255, 0.1);
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.2s ease;
}

.social-btn svg {
  width: 24px;
  height: 24px;
}

.social-btn.wechat {
  color: #07C160;
}

.social-btn:hover {
  background: rgba(255, 255, 255, 0.1);
  transform: translateY(-2px);
}

.login-footer {
  margin-top: 24px;
  text-align: center;
}

.login-footer p {
  font-size: 14px;
  color: #64748B;
  margin: 0;
}

.login-footer a {
  color: #F59E0B;
  text-decoration: none;
  font-weight: 500;
}

.login-footer a:hover {
  text-decoration: underline;
}

.qrcode-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 20px;
  min-height: 260px;
}

.qrcode-loading,
.qrcode-error {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 12px;
  color: #94A3B8;
}

.qrcode-loading .el-icon {
  font-size: 32px;
  color: #F59E0B;
}

.qrcode-error .el-icon {
  font-size: 32px;
  color: #EF4444;
}

.qrcode-wrapper {
  text-align: center;
}

.qrcode-image {
  width: 200px;
  height: 200px;
  border-radius: 8px;
}

.qrcode-tip {
  margin-top: 16px;
  font-size: 14px;
  color: #94A3B8;
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.2s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}

@media (max-width: 480px) {
  .login-box {
    padding: 24px;
    border-radius: 16px;
  }
  
  .login-title {
    font-size: 20px;
  }
  
  .tab-btn {
    padding: 10px 12px;
    font-size: 13px;
  }
  
  .code-btn {
    width: 100px;
    font-size: 12px;
  }
}
</style>
