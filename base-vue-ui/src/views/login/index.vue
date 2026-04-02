<template>
  <div class="login-page">
    <!-- 左侧装饰区域 -->
    <div class="login-left">
      <div class="left-content">
        <!-- 装饰性引号 -->
        <div class="quote-mark quote-mark-left">"</div>

        <h1 class="brand-title">每日一文</h1>
        <p class="brand-subtitle">让阅读成为一种习惯</p>

        <div class="featured-quote">
          <p>「书卷多情似故人，<br>晨昏忧乐每相亲。」</p>
          <span class="quote-author">—— 于谦《观书》</span>
        </div>

        <!-- 装饰元素 -->
        <div class="deco-circles">
          <div class="circle circle-1"></div>
          <div class="circle circle-2"></div>
          <div class="circle circle-3"></div>
        </div>

        <!-- 底部装饰线 -->
        <div class="bottom-line">
          <div class="line-item" v-for="i in 5" :key="i">
            <span class="dot"></span>
            <span class="line"></span>
          </div>
        </div>
      </div>
    </div>

    <!-- 右侧登录表单区域 -->
    <div class="login-right">
      <div class="login-container">
        <!-- 切换标签 -->
        <div class="tab-header">
          <div
            class="tab-item"
            :class="{ active: activeTab === 'account' }"
            @click="activeTab = 'account'"
          >
            <el-icon><User /></el-icon>
            账号登录
          </div>
          <div
            class="tab-item"
            :class="{ active: activeTab === 'phone' }"
            @click="activeTab = 'phone'"
          >
            <el-icon><Iphone /></el-icon>
            手机登录
          </div>
          <div
            class="tab-item"
            :class="{ active: activeTab === 'register' }"
            @click="activeTab = 'register'"
          >
            <el-icon><Edit /></el-icon>
            注册账号
          </div>
        </div>

        <!-- 账号登录表单 -->
        <el-form
          v-if="activeTab === 'account'"
          ref="accountFormRef"
          :model="accountForm"
          :rules="accountRules"
          class="login-form"
          @submit.prevent="handleAccountLogin"
        >
          <el-form-item prop="username">
            <div class="input-wrapper">
              <el-input
                v-model="accountForm.username"
                placeholder="请输入用户名 / 手机号 / 邮箱"
                size="large"
                :prefix-icon="UserFilled"
                clearable
              />
            </div>
          </el-form-item>

          <el-form-item prop="password">
            <div class="input-wrapper">
              <el-input
                v-model="accountForm.password"
                type="password"
                placeholder="请输入密码"
                size="large"
                :prefix-icon="Lock"
                show-password
              />
            </div>
          </el-form-item>

          <div class="form-options">
            <el-checkbox v-model="rememberMe">记住我</el-checkbox>
            <el-checkbox v-model="autoLogin">自动登录</el-checkbox>
            <el-link type="primary" :underline="false" class="forgot-link">
              忘记密码？
            </el-link>
          </div>

          <el-button
            type="primary"
            native-type="submit"
            size="large"
            :loading="loading"
            class="login-btn"
          >
            登 录
          </el-button>

          <div class="register-prompt">
            还没有账号？
            <el-link type="primary" :underline="false" @click="activeTab = 'register'">
              立即注册
            </el-link>
          </div>
        </el-form>

        <!-- 手机登录表单 -->
        <el-form
          v-if="activeTab === 'phone'"
          ref="phoneFormRef"
          :model="phoneForm"
          :rules="phoneRules"
          class="login-form"
          @submit.prevent="handlePhoneLogin"
        >
          <el-form-item prop="phone">
            <div class="input-wrapper">
              <el-input
                v-model="phoneForm.phone"
                placeholder="请输入手机号"
                size="large"
                :prefix-icon="Iphone"
                clearable
              />
            </div>
          </el-form-item>

          <el-form-item prop="code">
            <div class="input-wrapper code-input">
              <el-input
                v-model="phoneForm.code"
                placeholder="请输入验证码"
                size="large"
                :prefix-icon="Message"
                clearable
              />
              <el-button
                class="send-code-btn"
                :disabled="countdown > 0"
                @click="sendCode"
              >
                {{ countdown > 0 ? `${countdown}s` : '发送验证码' }}
              </el-button>
            </div>
          </el-form-item>

          <div class="form-options">
            <el-checkbox v-model="autoLogin">自动登录</el-checkbox>
          </div>

          <el-button
            type="primary"
            native-type="submit"
            size="large"
            :loading="loading"
            class="login-btn"
          >
            验证登录
          </el-button>

          <div class="register-prompt">
            还没有账号？
            <el-link type="primary" :underline="false" @click="activeTab = 'register'">
              立即注册
            </el-link>
          </div>
        </el-form>

        <!-- 注册表单 -->
        <el-form
          v-if="activeTab === 'register'"
          ref="registerFormRef"
          :model="registerForm"
          :rules="registerRules"
          class="login-form"
          @submit.prevent="handleRegister"
        >
          <el-form-item prop="registerType">
            <div class="register-type-tabs">
              <div
                class="type-tab"
                :class="{ active: registerForm.registerType === 'account' }"
                @click="registerForm.registerType = 'account'"
              >
                <el-icon><User /></el-icon>
                账号注册
              </div>
              <div
                class="type-tab"
                :class="{ active: registerForm.registerType === 'phone' }"
                @click="registerForm.registerType = 'phone'"
              >
                <el-icon><Iphone /></el-icon>
                手机注册
              </div>
              <div
                class="type-tab"
                :class="{ active: registerForm.registerType === 'email' }"
                @click="registerForm.registerType = 'email'"
              >
                <el-icon><Message /></el-icon>
                邮箱注册
              </div>
            </div>
          </el-form-item>

          <!-- 账号注册 -->
          <template v-if="registerForm.registerType === 'account'">
            <el-form-item prop="username">
              <div class="input-wrapper">
                <el-input
                  v-model="registerForm.username"
                  placeholder="请输入用户名（4-20位字母或数字）"
                  size="large"
                  :prefix-icon="UserFilled"
                  clearable
                />
              </div>
            </el-form-item>

            <el-form-item prop="nickname">
              <div class="input-wrapper">
                <el-input
                  v-model="registerForm.nickname"
                  placeholder="请输入昵称（2-10个字符）"
                  size="large"
                  :prefix-icon="User"
                  clearable
                />
              </div>
            </el-form-item>

            <el-form-item prop="password">
              <div class="input-wrapper">
                <el-input
                  v-model="registerForm.password"
                  type="password"
                  placeholder="请输入密码（6位以上）"
                  size="large"
                  :prefix-icon="Lock"
                  show-password
                />
              </div>
            </el-form-item>

            <el-form-item prop="confirmPassword">
              <div class="input-wrapper">
                <el-input
                  v-model="registerForm.confirmPassword"
                  type="password"
                  placeholder="请再次输入密码"
                  size="large"
                  :prefix-icon="Lock"
                  show-password
                />
              </div>
            </el-form-item>
          </template>

          <!-- 手机注册 -->
          <template v-if="registerForm.registerType === 'phone'">
            <el-form-item prop="phone">
              <div class="input-wrapper">
                <el-input
                  v-model="registerForm.phone"
                  placeholder="请输入手机号"
                  size="large"
                  :prefix-icon="Iphone"
                  clearable
                />
              </div>
            </el-form-item>

            <el-form-item prop="nickname">
              <div class="input-wrapper">
                <el-input
                  v-model="registerForm.nickname"
                  placeholder="请输入昵称（2-10个字符）"
                  size="large"
                  :prefix-icon="User"
                  clearable
                />
              </div>
            </el-form-item>

            <el-form-item prop="code">
              <div class="input-wrapper code-input">
                <el-input
                  v-model="registerForm.code"
                  placeholder="请输入验证码"
                  size="large"
                  :prefix-icon="Message"
                  clearable
                />
                <el-button
                  class="send-code-btn"
                  :disabled="countdown > 0"
                  @click="sendCode"
                >
                  {{ countdown > 0 ? `${countdown}s` : '发送验证码' }}
                </el-button>
              </div>
            </el-form-item>
          </template>

          <!-- 邮箱注册 -->
          <template v-if="registerForm.registerType === 'email'">
            <el-form-item prop="email">
              <div class="input-wrapper">
                <el-input
                  v-model="registerForm.email"
                  placeholder="请输入邮箱地址"
                  size="large"
                  :prefix-icon="Message"
                  clearable
                />
              </div>
            </el-form-item>

            <el-form-item prop="nickname">
              <div class="input-wrapper">
                <el-input
                  v-model="registerForm.nickname"
                  placeholder="请输入昵称（2-10个字符）"
                  size="large"
                  :prefix-icon="User"
                  clearable
                />
              </div>
            </el-form-item>

            <el-form-item prop="code">
              <div class="input-wrapper code-input">
                <el-input
                  v-model="registerForm.code"
                  placeholder="请输入验证码"
                  size="large"
                  :prefix-icon="Message"
                  clearable
                />
                <el-button
                  class="send-code-btn"
                  :disabled="countdown > 0"
                  @click="sendCode"
                >
                  {{ countdown > 0 ? `${countdown}s` : '发送验证码' }}
                </el-button>
              </div>
            </el-form-item>
          </template>

          <el-form-item prop="agreeTerms">
            <div class="terms-check">
              <el-checkbox v-model="registerForm.agreeTerms">
                我已阅读并同意
              </el-checkbox>
              <el-link type="primary" :underline="false">《用户服务协议》</el-link>
              和
              <el-link type="primary" :underline="false">《隐私政策》</el-link>
            </div>
          </el-form-item>

          <el-button
            type="primary"
            native-type="submit"
            size="large"
            :loading="loading"
            class="login-btn"
          >
            注 册
          </el-button>

          <div class="register-prompt">
            已有账号？
            <el-link type="primary" :underline="false" @click="activeTab = 'account'">
              返回登录
            </el-link>
          </div>
        </el-form>

        <!-- 第三方登录 -->
        <div class="third-party-login">
          <div class="divider">
            <span class="divider-text">其他登录方式</span>
          </div>
          <div class="third-party-icons">
            <div class="icon-item" title="微信登录">
              <svg viewBox="0 0 24 24" fill="currentColor">
                <path d="M8.691 2.188C3.891 2.188 0 5.476 0 9.53c0 2.212 1.17 4.203 3.002 5.55a.59.59 0 0 1 .213.665l-.39 1.48c-.019.07-.048.141-.048.213 0 .163.13.295.29.295a.326.326 0 0 0 .167-.054l1.903-1.114a.864.864 0 0 1 .717-.098 10.16 10.16 0 0 0 2.837.403c.276 0 .543-.027.811-.05-.857-2.578.157-4.972 1.932-6.446 1.703-1.415 3.882-1.98 5.853-1.838-.576-3.583-4.196-6.348-8.596-6.348zM5.785 5.991c.642 0 1.162.529 1.162 1.18a1.17 1.17 0 0 1-1.162 1.178A1.17 1.17 0 0 1 4.623 7.17c0-.651.52-1.18 1.162-1.18zm5.813 0c.642 0 1.162.529 1.162 1.18a1.17 1.17 0 0 1-1.162 1.178 1.17 1.17 0 0 1-1.162-1.178c0-.651.52-1.18 1.162-1.18zm5.34 2.867c-1.797-.052-3.746.512-5.28 1.786-1.72 1.428-2.687 3.72-1.78 6.22.942 2.453 3.666 4.229 6.884 4.229.826 0 1.622-.12 2.361-.336a.722.722 0 0 1 .598.082l1.584.926a.272.272 0 0 0 .14.047c.134 0 .24-.111.24-.247 0-.06-.023-.12-.038-.177l-.327-1.233a.582.582 0 0 1-.023-.156.49.49 0 0 1 .201-.398C23.024 18.48 24 16.82 24 14.98c0-3.21-2.931-5.837-6.656-6.088V8.87c-.155-.007-.312-.012-.406-.012zm-2.53 3.274c.535 0 .969.44.969.982a.976.976 0 0 1-.969.983.976.976 0 0 1-.969-.983c0-.542.434-.982.97-.982zm4.844 0c.535 0 .969.44.969.982a.976.976 0 0 1-.969.983.976.976 0 0 1-.969-.983c0-.542.434-.982.969-.982z"/>
              </svg>
            </div>
            <div class="icon-item" title="QQ登录">
              <svg viewBox="0 0 24 24" fill="currentColor">
                <path d="M12.003 2c-2.265 0-6.52.007-8.438.826-.44.188-.585.762-.23 1.14 2.15 2.287 2.777 4.887 2.924 6.146.043.38.19.734.406 1.003.194.242.44.443.73.58C8.755 11.21 10.5 12.5 10.5 14.5c0 .96-.41 1.84-1.13 2.48-.15.133-.31.25-.48.36-.28.187-.61.324-.94.42-.16.048-.32.086-.49.12-.26.053-.53.09-.8.12-.13.014-.26.024-.39.034-.22.017-.45.03-.67.03C4.5 18 3 19.5 3 21.5s1.5 2.5 3.5 2.5c3.5 0 6.273-1.373 7.91-3.63.19-.26.36-.53.51-.81.28-.52.5-1.08.67-1.66.08-.29.14-.58.18-.88.04-.29.05-.58.05-.87 0-.26-.01-.52-.03-.78 1.24-.47 2.3-1.4 2.87-2.63a5.5 5.5 0 0 0 0-4.76c-.57-1.23-1.63-2.16-2.87-2.63a3.5 3.5 0 0 0-.5-.19zm.497 3.5c0 .828-.672 1.5-1.5 1.5s-1.5-.672-1.5-1.5.672-1.5 1.5-1.5 1.5.672 1.5 1.5z"/>
              </svg>
            </div>
            <div class="icon-item" title="GitHub登录">
              <svg viewBox="0 0 24 24" fill="currentColor">
                <path d="M12 .297c-6.63 0-12 5.373-12 12 0 5.303 3.438 9.8 8.205 11.385.6.113.82-.258.82-.577 0-.285-.01-1.04-.015-2.04-3.338.724-4.042-1.61-4.042-1.61C4.422 18.07 3.633 17.7 3.633 17.7c-1.087-.744.084-.729.084-.729 1.205.084 1.838 1.236 1.838 1.236 1.07 1.835 2.809 1.305 3.495.998.108-.776.417-1.305.76-1.605-2.665-.3-5.466-1.332-5.466-5.93 0-1.31.465-2.38 1.235-3.22-.135-.303-.54-1.523.105-3.176 0 0 1.005-.322 3.3 1.23.96-.267 1.98-.399 3-.405 1.02.006 2.04.138 3 .405 2.28-1.552 3.285-1.23 3.285-1.23.645 1.653.24 2.873.12 3.176.765.84 1.23 1.91 1.23 3.22 0 4.61-2.805 5.625-5.475 5.92.42.36.81 1.096.81 2.22 0 1.606-.015 2.896-.015 3.286 0 .315.21.69.825.57C20.565 22.092 24 17.592 24 12.297c0-6.627-5.373-12-12-12"/>
              </svg>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted, onUnmounted } from 'vue'
import { ElMessage, FormInstance, FormRules } from 'element-plus'
import { User, UserFilled, Lock, Iphone, Message, Edit } from '@element-plus/icons-vue'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()

const activeTab = ref<'account' | 'phone' | 'register'>('account')
const loading = ref(false)
const countdown = ref(0)
let countdownTimer: number | null = null

// 账号登录
const accountFormRef = ref<FormInstance>()
const accountForm = reactive({
  username: '',
  password: '',
})
const accountRules: FormRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
  ],
}

// 手机登录
const phoneFormRef = ref<FormInstance>()
const phoneForm = reactive({
  phone: '',
  code: '',
})
const phoneRules: FormRules = {
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' },
  ],
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
  ],
}

// 注册表单
const registerFormRef = ref<FormInstance>()
const registerForm = reactive({
  registerType: 'account' as 'account' | 'phone' | 'email',
  username: '',
  nickname: '',
  password: '',
  confirmPassword: '',
  phone: '',
  email: '',
  code: '',
  agreeTerms: false,
})

const validateConfirmPassword = (_rule: any, value: string, callback: any) => {
  if (value !== registerForm.password) {
    callback(new Error('两次输入的密码不一致'))
  } else {
    callback()
  }
}

const registerRules: FormRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { pattern: /^[a-zA-Z0-9]{4,20}$/, message: '用户名由4-20位字母或数字组成', trigger: 'blur' },
  ],
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' },
    { min: 2, max: 10, message: '昵称长度为2-10个字符', trigger: 'blur' },
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, message: '密码至少6位', trigger: 'blur' },
  ],
  confirmPassword: [
    { required: true, message: '请再次输入密码', trigger: 'blur' },
    { validator: validateConfirmPassword, trigger: 'blur' },
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号', trigger: 'blur' },
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' },
  ],
  code: [
    { required: true, message: '请输入验证码', trigger: 'blur' },
  ],
  agreeTerms: [
    { validator: (_rule: any, value: boolean, callback: any) => {
      if (!value) {
        callback(new Error('请同意用户协议'))
      } else {
        callback()
      }
    }, trigger: 'change' },
  ],
}

const rememberMe = ref(false)
const autoLogin = ref(false)

const sendCode = () => {
  const phone = registerForm.registerType === 'phone' ? registerForm.phone : phoneForm.phone
  if (!phone || !/^1[3-9]\d{9}$/.test(phone)) {
    ElMessage.warning('请输入正确的手机号')
    return
  }

  ElMessage.success('验证码已发送')
  countdown.value = 60

  countdownTimer = window.setInterval(() => {
    countdown.value--
    if (countdown.value <= 0 && countdownTimer) {
      clearInterval(countdownTimer)
      countdownTimer = null
    }
  }, 1000)
}

const handleAccountLogin = async () => {
  if (!accountFormRef.value) return

  await accountFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true

      try {
        await userStore.login({
          username: accountForm.username,
          password: accountForm.password,
        })

        if (rememberMe.value) {
          userStore.setRemember({
            username: accountForm.username,
            password: accountForm.password,
          })
        } else {
          userStore.clearCredentials()
        }

        userStore.setAutoLogin(autoLogin.value)

        ElMessage.success('登录成功')

        const redirect = (window.location.search.match(/redirect=([^&]*)/)?.[1]) || '/'
        window.location.href = redirect
      } catch {
        // 错误已在拦截器中处理
      } finally {
        loading.value = false
      }
    }
  })
}

const handlePhoneLogin = async () => {
  if (!phoneFormRef.value) return

  await phoneFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      ElMessage.info('手机登录功能即将上线')
      loading.value = false
    }
  })
}

const handleRegister = async () => {
  if (!registerFormRef.value) return

  await registerFormRef.value.validate(async (valid) => {
    if (valid) {
      loading.value = true
      ElMessage.info('注册功能即将上线')
      loading.value = false
    }
  })
}

onMounted(() => {
  // 回填记住的账号密码
  const credentials = userStore.getRememberCredentials()
  if (credentials) {
    accountForm.username = credentials.username
    accountForm.password = credentials.password
    rememberMe.value = true
  }

  autoLogin.value = userStore.isAutoLogin
})

onUnmounted(() => {
  if (countdownTimer) {
    clearInterval(countdownTimer)
  }
})
</script>

<style lang="scss" scoped>
.login-page {
  display: flex;
  min-height: 100vh;
  background: var(--color-bg);
}

/* 左侧装饰区域 */
.login-left {
  flex: 1;
  background: linear-gradient(135deg, var(--color-primary) 0%, var(--color-primary-dark) 100%);
  position: relative;
  overflow: hidden;
  display: flex;
  align-items: center;
  justify-content: center;

  @media (max-width: 768px) {
    display: none;
  }
}

.left-content {
  position: relative;
  z-index: 1;
  text-align: center;
  padding: var(--spacing-2xl);
}

.quote-mark {
  font-size: 120px;
  color: rgba(255, 255, 255, 0.1);
  font-family: 'Georgia', serif;
  line-height: 1;
  position: absolute;
  top: -20px;
  left: 20px;
}

.quote-mark-left {
  top: 20px;
  left: 40px;
}

.brand-title {
  font-size: 48px;
  font-weight: 700;
  color: white;
  margin-bottom: var(--spacing-sm);
  letter-spacing: 4px;
  animation: fadeInUp 0.8s ease;
}

.brand-subtitle {
  font-size: var(--font-size-xl);
  color: rgba(255, 255, 255, 0.85);
  margin-bottom: var(--spacing-3xl);
  animation: fadeInUp 0.8s ease 0.2s both;
}

.featured-quote {
  background: rgba(255, 255, 255, 0.1);
  border-radius: var(--radius-lg);
  padding: var(--spacing-xl);
  max-width: 400px;
  margin: 0 auto;
  animation: fadeInUp 0.8s ease 0.4s both;

  p {
    font-size: var(--font-size-xl);
    color: white;
    line-height: 1.8;
    font-style: italic;
    margin-bottom: var(--spacing-md);
  }

  .quote-author {
    color: rgba(255, 255, 255, 0.7);
    font-size: var(--font-size-sm);
  }
}

/* 装饰圆圈 */
.deco-circles {
  position: absolute;
  width: 100%;
  height: 100%;
  top: 0;
  left: 0;
  pointer-events: none;
}

.circle {
  position: absolute;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.05);
}

.circle-1 {
  width: 300px;
  height: 300px;
  top: -100px;
  right: -50px;
  animation: float 6s ease-in-out infinite;
}

.circle-2 {
  width: 200px;
  height: 200px;
  bottom: 100px;
  left: -50px;
  animation: float 8s ease-in-out infinite reverse;
}

.circle-3 {
  width: 150px;
  height: 150px;
  bottom: -50px;
  right: 20%;
  animation: float 7s ease-in-out infinite 1s;
}

/* 底部装饰线 */
.bottom-line {
  position: absolute;
  bottom: 40px;
  left: 50%;
  transform: translateX(-50%);
  display: flex;
  gap: 20px;
  animation: fadeInUp 0.8s ease 0.6s both;
}

.line-item {
  display: flex;
  align-items: center;
  gap: 8px;

  .dot {
    width: 6px;
    height: 6px;
    background: rgba(255, 255, 255, 0.5);
    border-radius: 50%;
  }

  .line {
    width: 30px;
    height: 2px;
    background: rgba(255, 255, 255, 0.3);
    border-radius: 1px;
  }
}

/* 右侧登录表单区域 */
.login-right {
  width: 480px;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: var(--spacing-xl);
  background: var(--color-bg-card);

  @media (max-width: 768px) {
    width: 100%;
  }
}

.login-container {
  width: 100%;
  max-width: 360px;
}

/* 切换标签 */
.tab-header {
  display: flex;
  gap: var(--spacing-sm);
  margin-bottom: var(--spacing-xl);
  background: var(--color-bg-secondary);
  padding: var(--spacing-xs);
  border-radius: var(--radius-lg);
}

.tab-item {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--spacing-xs);
  padding: var(--spacing-sm) var(--spacing-md);
  font-size: var(--font-size-sm);
  color: var(--color-text-secondary);
  border-radius: var(--radius-md);
  cursor: pointer;
  transition: all var(--transition-normal);

  &:hover {
    color: var(--color-primary);
  }

  &.active {
    background: var(--color-bg-card);
    color: var(--color-primary);
    box-shadow: var(--shadow-sm);
  }
}

/* 登录表单 */
.login-form {
  :deep(.el-form-item) {
    margin-bottom: var(--spacing-lg);
  }
}

.input-wrapper {
  width: 100%;
  position: relative;
}

.code-input {
  display: flex;
  gap: var(--spacing-sm);

  :deep(.el-input) {
    flex: 1;
  }
}

.send-code-btn {
  width: 110px;
  height: 40px;
  border: 1px solid var(--color-primary);
  color: var(--color-primary);
  border-radius: var(--radius-md);
  font-size: var(--font-size-sm);
  white-space: nowrap;
  transition: all var(--transition-fast);

  &:hover:not(:disabled) {
    background: var(--color-primary-bg);
  }

  &:disabled {
    border-color: var(--color-border);
    color: var(--color-text-muted);
  }
}

/* 表单选项 */
.form-options {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
  margin-bottom: var(--spacing-lg);
  font-size: var(--font-size-sm);

  :deep(.el-checkbox) {
    --el-checkbox-text-color: var(--color-text-secondary);
  }
}

.forgot-link {
  margin-left: auto;
  font-size: var(--font-size-sm);
}

/* 登录按钮 */
.login-btn {
  width: 100%;
  height: 48px;
  font-size: var(--font-size-lg);
  letter-spacing: 4px;
  border-radius: var(--radius-lg);
  background: linear-gradient(135deg, var(--color-primary) 0%, var(--color-primary-dark) 100%);
  border: none;
  box-shadow: 0 4px 16px rgba(74, 124, 89, 0.3);
  transition: all var(--transition-normal);

  &:hover {
    transform: translateY(-2px);
    box-shadow: 0 6px 20px rgba(74, 124, 89, 0.4);
  }

  &:active {
    transform: translateY(0);
  }
}

/* 注册提示 */
.register-prompt {
  text-align: center;
  margin-top: var(--spacing-lg);
  color: var(--color-text-secondary);
  font-size: var(--font-size-sm);
}

/* 注册类型选择 */
.register-type-tabs {
  display: flex;
  gap: var(--spacing-sm);
  background: var(--color-bg-secondary);
  padding: var(--spacing-xs);
  border-radius: var(--radius-md);
  margin-bottom: var(--spacing-md);
}

.type-tab {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: var(--spacing-xs);
  padding: var(--spacing-sm);
  font-size: var(--font-size-xs);
  color: var(--color-text-secondary);
  border-radius: var(--radius-sm);
  cursor: pointer;
  transition: all var(--transition-fast);

  &:hover {
    color: var(--color-primary);
  }

  &.active {
    background: var(--color-bg-card);
    color: var(--color-primary);
    box-shadow: var(--shadow-sm);
  }
}

/* 协议 */
.terms-check {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  gap: var(--spacing-xs);
  font-size: var(--font-size-sm);
  color: var(--color-text-secondary);
}

/* 第三方登录 */
.third-party-login {
  margin-top: var(--spacing-2xl);
}

.divider {
  display: flex;
  align-items: center;
  gap: var(--spacing-md);
  margin-bottom: var(--spacing-lg);

  &::before,
  &::after {
    content: '';
    flex: 1;
    height: 1px;
    background: var(--color-border);
  }

  .divider-text {
    color: var(--color-text-muted);
    font-size: var(--font-size-xs);
  }
}

.third-party-icons {
  display: flex;
  justify-content: center;
  gap: var(--spacing-lg);
}

.icon-item {
  width: 44px;
  height: 44px;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;
  background: var(--color-bg-secondary);
  color: var(--color-text-secondary);
  cursor: pointer;
  transition: all var(--transition-fast);

  svg {
    width: 20px;
    height: 20px;
  }

  &:hover {
    background: var(--color-primary-bg);
    color: var(--color-primary);
    transform: scale(1.1);
  }
}

/* 动画 */
@keyframes fadeInUp {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes float {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-20px);
  }
}
</style>
