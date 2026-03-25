<template>
  <div class="sso-login-container">
    <div class="sso-login-content">
      <img width="120px" height="120px" src="@/assets/imgs/login-logo3.png" alt="Logo" class="logo" /> 
      <div class="spinner"></div>
      <p class="message">正在处理登录，请稍候...</p>
      <p v-if="error" class="error-message">{{ error }}</p>
    </div>
  </div>
</template>

<script>
import { setToken } from '@/utils/auth' // 确保路径正确
import { useRouter, useRoute } from 'vue-router'
import { onMounted, ref } from 'vue'

export default {
  name: 'SSOLogin',
  setup() {
    const router = useRouter()
    const route = useRoute()
    const error = ref('') // 用于显示错误消息

    onMounted(async () => {
      const { accessToken, refreshToken, phone } = route.query

      if (accessToken && refreshToken && phone) {
        try {
          // 存储 Token
          setToken({ accessToken, refreshToken })

          // 存储其他用户信息，例如 phone
          localStorage.setItem('phone', phone)

          // 等待后端设置会话（如果需要）
          // 可以在这里添加与后端的交互逻辑

          // 重定向到目标页面
          const targetRedirect =  '/contestant/index'
          setTimeout(() => {
            router.replace(targetRedirect)
          }, 1000) // 3秒后重定向到登录页面
        } catch (err) {
          console.error('SSO 登录处理失败:', err)
          error.value = '登录过程中出现问题，请稍后再试。'
          setTimeout(() => {
            router.replace('/login')
          }, 3000) // 3秒后重定向到登录页面
        }
      } else {
        // Token 不完整，显示错误消息并重定向到登录页面
        error.value = '登录信息不完整，请重新登录。'
        setTimeout(() => {
          router.replace('/login')
        }, 3000) // 3秒后重定向到登录页面
      }
    })

    return {
      error
    }
  }
}
</script>

<style scoped>
.sso-login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background: linear-gradient(135deg, #ece9e6, #ffffff);
}

.sso-login-content {
  text-align: center;
  padding: 40px;
  border-radius: 10px;
  background-color: #f9f9f9;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.logo {
  width: 100px;
  margin-bottom: 20px;
}

.spinner {
  margin: 0 auto 20px auto;
  width: 40px;
  height: 40px;
  border: 5px solid #ccc;
  border-top-color: #3498db;
  border-radius: 50%;
  animation: spin 1s linear infinite;
}

.message {
  font-size: 18px;
  color: #333;
}

.error-message {
  margin-top: 15px;
  font-size: 16px;
  color: #e74c3c;
}

@keyframes spin {
  to { transform: rotate(360deg); }
}
</style>
