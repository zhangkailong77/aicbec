<template>
  <div class="login-form-wrapper">
    <el-card class="login-card">
      <template #header>
        <div class="login-card-header">
          <el-button :icon="ArrowLeft" @click="goBack" class="back-button" text>
            {{ currentTranslations.back }}
          </el-button>
          <span class="login-title-text">{{ currentTranslations.title }}</span>
          <div class="spacer"></div>
        </div>
      </template>
      <el-form ref="formLogin" :model="loginForm" @submit.prevent="submitLogin" class="login-form-body">
        <el-form-item>
          <div class="phone-input-container">
            <el-dropdown
trigger="click" @command="handleCountrySelect" class="country-dropdown"
              popper-class="country-dropdown-menu">
              <div class="country-code-selector">
                <span>{{ loginForm.countryCode }}</span>
                <el-icon class="el-icon--right">
                  <ArrowDown />
                </el-icon>
              </div>

              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item v-for="country in countryList" :key="country.value" :command="country">
                    <div class="country-dropdown-item">
                      <span class="country-name">{{ country.label }}</span>
                      <span class="country-code">{{ country.dialCode }}</span>
                    </div>
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>

            <el-input
v-model="loginForm.phone" :placeholder="currentTranslations.phonePlaceholder" size="large"
              :prefix-icon="Cellphone" @focus="handleInputFocus" @blur="handleInputBlur" class="phone-input" />
          </div>
        </el-form-item>
        <el-form-item>
          <el-input
v-model="loginForm.password" type="password" show-password
            :placeholder="currentTranslations.passwordPlaceholder" size="large" :prefix-icon="Lock"
            @focus="handleInputFocus" @blur="handleInputBlur" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitLogin" class="submit-btn" :loading="loginLoading">
            {{ currentTranslations.login }}
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script lang="ts" setup>
import { ref, watch, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useMessage } from '@/hooks/web/useMessage'
import { ElLoading } from 'element-plus'
import { ArrowLeft, ArrowDown, Cellphone, Lock } from '@element-plus/icons-vue'
import type { RouteLocationNormalizedLoaded } from 'vue-router'

import * as authUtil from '@/utils/auth'
import { usePermissionStore } from '@/store/modules/permission'
import * as LoginApi from '@/api/login'

// 定义props
const props = defineProps<{
  currentLocale?: string
}>()

defineOptions({ name: 'LoginForm' })

const message = useMessage()
const { currentRoute, push } = useRouter()
const permissionStore = usePermissionStore()
const redirect = ref<string>('')
const loginLoading = ref(false)

// 获取当前语言
const currentLocale = ref(props.currentLocale || localStorage.getItem('locale') || 'zh')

// 语言翻译映射
const translations = {
  zh: {
    title: '用户登录',
    phonePlaceholder: '请输入手机号',
    passwordPlaceholder: '请输入密码',
    login: '登录',
    back: '返回'
  },
  en: {
    title: 'Login',
    phonePlaceholder: 'phone number',
    passwordPlaceholder: 'password',
    login: 'Login',
    back: 'Back'
  },
  vi: {
    title: 'người dùng đăng nhập',
    phonePlaceholder: 'vui lòng điền số điện thoại',
    passwordPlaceholder: 'vui lòng điền mật khẩu',
    login: 'đăng nhập',
    back: 'quay lại'
  },
  th: {
    title: 'เข้าสู่ระบบผู้ใช้',
    phonePlaceholder: 'กรุณาใส่หมายเลขโทรศัพท์',
    passwordPlaceholder: 'กรุณาใส่รหัสผ่านเพื่อเข้าสู่ระบบ',
    login: 'เข้าสู่ระบบ',
    back: 'กลับ'
  },
  ms: {
    title: 'Log Masuk',
    phonePlaceholder: 'Sila masukkan nombor telefon',
    passwordPlaceholder: 'Sila masukkan kata laluan',
    login: 'Log Masuk',
    back: 'Kembali'
  }
}

// 计算属性：根据当前语言返回对应的翻译
const currentTranslations = computed(() => {
  return translations[currentLocale.value] || translations.zh
})

// 监听props中的语言变化
watch(() => props.currentLocale, (newLocale) => {
  if (newLocale) {
    currentLocale.value = newLocale
  }
}, { immediate: true })

const loginForm = ref({
  countryCode: '+86', // 默认选中中国区号
  phone: '',
  password: '',
})

const activeInput = ref('')

// 国家列表
const countryList = [
  { value: 'CN', label: '中国 (China)', dialCode: '+86' },
  { value: 'BN', label: '文莱 (Brunei)', dialCode: '+673' },
  { value: 'KH', label: '柬埔寨 (Cambodia)', dialCode: '+855' },
  { value: 'ID', label: '印度尼西亚 (Indonesia)', dialCode: '+62' },
  { value: 'LA', label: '老挝 (Laos)', dialCode: '+856' },
  { value: 'MY', label: '马来西亚 (Malaysia)', dialCode: '+60' },
  { value: 'MM', label: '缅甸 (Myanmar)', dialCode: '+95' },
  { value: 'PH', label: '菲律宾 (Philippines)', dialCode: '+63' },
  { value: 'SG', label: '新加坡 (Singapore)', dialCode: '+65' },
  { value: 'TH', label: '泰国 (Thailand)', dialCode: '+66' },
  { value: 'VN', label: '越南 (Vietnam)', dialCode: '+84' },
]

// 选择国家代码
const handleCountrySelect = (country) => {
  loginForm.value.countryCode = country.dialCode
}

const handleInputFocus = (e) => {
  activeInput.value = e.target.name
}

const handleInputBlur = () => {
  activeInput.value = ''
}

const goBack = () => {
  // 返回逻辑，可以根据需要调整
  // window.history.back()
  const redirectUrl = 'https://aicbec.cn'
  window.location.href = redirectUrl
}

// 记住我
const getCookie = () => {
  const loginFormData = authUtil.getLoginForm()
  if (loginFormData) {
    loginForm.value = {
      ...loginForm.value,
      phone: loginFormData.username ? loginFormData.username : loginForm.value.phone,
      password: loginFormData.password ? loginFormData.password : loginForm.value.password,
    }
  }
}

const loading = ref() // ElLoading.service 返回的实例

// 登录
const submitLogin = async () => {
  if (!loginForm.value.phone || !loginForm.value.password) {
    message.error('请输入手机号和密码')
    return
  }

  loginLoading.value = true
  try {
    const res = await LoginApi.login({
      username: loginForm.value.phone,
      password: loginForm.value.password,
      captchaVerification: ''
    })
    if (!res) {
      return
    }
    loading.value = ElLoading.service({
      lock: true,
      text: '正在加载系统中...',
      background: 'rgba(0, 0, 0, 0.7)'
    })
    localStorage.setItem('userId', JSON.stringify(res.userId))
    authUtil.setToken(res)
    if (!redirect.value) {
      redirect.value = '/'
    }
    // 判断是否为SSO登录
    if (redirect.value.indexOf('sso') !== -1) {
      window.location.href = window.location.href.replace('/login?redirect=', '')
    } else {
      console.log(redirect.value)
      push({ path: redirect.value || permissionStore.addRouters[0].path })
    }
  } catch (error) {
    console.error('登录失败:', error)
    message.error('登录失败，请检查用户名和密码')
  } finally {
    loginLoading.value = false
    loading.value?.close()
  }
}

watch(
  () => currentRoute.value,
  (route: RouteLocationNormalizedLoaded) => {
    redirect.value = route?.query?.redirect as string
  },
  {
    immediate: true
  }
)

onMounted(() => {
  getCookie()
})
</script>

<style lang="scss" scoped>
.login-form-wrapper {
  width: 100%;
  max-width: 450px;
  margin: 0 auto;
}

.login-card {
  width: 100%;
  background-color: rgba(255, 255, 255, 0.3);
  border: 1px solid rgba(255, 255, 255, 0.4);
  backdrop-filter: blur(16px) saturate(180%);
  -webkit-backdrop-filter: blur(16px) saturate(180%);
  border-radius: 20px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.15);
  --el-card-padding: 2rem;
  transition: transform 0.3s, box-shadow 0.3s;

  &:hover {
    transform: translateY(-5px);
    box-shadow: 0 15px 50px rgba(0, 0, 0, 0.2);
  }
}

.login-card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  color: #1d1d1f;
  position: relative;
  padding: 0 0 1rem 0;
  border-bottom: 1px solid rgba(0, 0, 0, 0.05);
}

.login-title-text {
  font-size: 1.5rem;
  font-weight: 600;
  position: absolute;
  left: 50%;
  transform: translateX(-50%);
  text-align: center;
}

.back-button {
  font-size: 1rem;
  font-weight: 500;
  color: #000000;
  padding: 0.5rem 1rem;
  margin-left: -1rem;
  border-radius: 8px;
  transition: all 0.2s ease;

  &:hover {
    background-color: rgba(0, 0, 0, 0.08);
    color: #333333;
  }

  &:active {
    background-color: rgba(0, 0, 0, 0.15);
  }

  .el-icon {
    margin-right: 4px;
    font-size: 1.1rem;
  }
}

.spacer {
  width: 80px;
}

.login-form-body {
  margin-top: 1.5rem;
}

.submit-btn {
  width: 100%;
  height: 56px;
  font-size: 1.15rem;
  font-weight: 500;
  letter-spacing: 2px;
  background-color: #000;
  border-color: #000;
  border-radius: 12px;
  transition: all 0.3s ease;

  &:hover {
    background-color: #333;
    border-color: #333;
    transform: translateY(-3px);
    box-shadow: 0 8px 15px rgba(0, 0, 0, 0.2);
  }

  &:active {
    transform: translateY(-1px);
  }
}

/* 电话输入框相关样式 */
.phone-input-container {
  display: flex;
  align-items: center;
  background-color: rgba(255, 255, 255, 0.5);
  border-radius: 12px;
  border: 1px solid rgba(0, 0, 0, 0.08);
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05);
  transition: all 0.3s ease;
  overflow: hidden;
  width: 100%;

  &:hover {
    background-color: rgba(255, 255, 255, 0.6);
  }

  &:focus-within {
    background-color: rgba(255, 255, 255, 0.7);
    border-color: rgba(0, 0, 0, 0.15);
    box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
    transform: translateY(-2px);
  }
}

.country-dropdown {
  height: 100%;
}

.country-code-selector {
  display: flex;
  align-items: center;
  padding: 0 12px;
  height: 56px;
  min-width: 70px;
  max-width: 70px;
  font-size: 1.05rem;
  color: #1d1d1f;
  cursor: pointer;
  border-right: 1px solid rgba(0, 0, 0, 0.08);
  transition: background-color 0.2s;

  &:hover {
    background-color: rgba(0, 0, 0, 0.03);
  }

  .el-icon--right {
    margin-left: 4px;
    font-size: 12px;
    opacity: 0.6;
  }
}

.phone-input {
  flex: 1;
  width: calc(100% - 70px);

  :deep(.el-input__wrapper) {
    box-shadow: none !important;
    border: none;
    background-color: transparent;
    width: 100%;

    &.is-focus {
      box-shadow: none !important;
      transform: none;
    }
  }
}

/* 确保表单项宽度一致 */
:deep(.el-form-item) {
  width: 100%;
}

:deep(.el-input) {
  width: 100%;
}

/* 国家下拉菜单样式 */
.country-dropdown-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  padding: 4px 0;
}

.country-name {
  font-size: 14px;
  color: #1d1d1f;
}

.country-code {
  font-size: 14px;
  color: #666;
  font-weight: 500;
  margin-left: 12px;
}

/* Element Plus 深度样式覆盖 */
:deep(.el-card__header) {
  border-bottom: 1px solid rgba(0, 0, 0, 0.1);
}

:deep(.el-input__wrapper) {
  background-color: rgba(255, 255, 255, 0.5);
  box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05) !important;
  border-radius: 12px;
  transition: all 0.3s ease;
  padding: 0.25rem 1rem;
  height: 56px;
  border: 1px solid rgba(0, 0, 0, 0.08);
}

:deep(.el-input__wrapper.is-focus) {
  background-color: rgba(255, 255, 255, 0.7);
  border-color: rgba(0, 0, 0, 0.15);
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08) !important;
  transform: translateY(-2px);
}

:deep(.el-input__inner) {
  color: #1d1d1f;
  font-size: 1.05rem;
}

:deep(.el-input__icon) {
  font-size: 1.3rem;
  color: #444;
}

:deep(.el-form-item) {
  margin-bottom: 1.8rem;
}
</style>

<style>
/* 全局样式，确保下拉菜单样式正确 */
.country-dropdown-menu {
  min-width: 200px !important;
  border-radius: 12px !important;
  overflow: hidden !important;
  padding: 8px !important;
  background: rgba(255, 255, 255, 0.95) !important;
  backdrop-filter: blur(10px) !important;
  -webkit-backdrop-filter: blur(10px) !important;
  border: 1px solid rgba(255, 255, 255, 0.3) !important;
  box-shadow: 0 8px 32px 0 rgba(0, 0, 0, 0.1) !important;
}

.country-dropdown-menu .el-dropdown-menu__item {
  border-radius: 8px !important;
  padding: 10px 16px !important;
  transition: all 0.2s ease !important;
}

.country-dropdown-menu .el-dropdown-menu__item:hover {
  background-color: rgba(0, 0, 0, 0.03) !important;
}
</style>
