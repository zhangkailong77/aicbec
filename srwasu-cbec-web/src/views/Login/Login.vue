<!--
 * @Author: lijiangdong
 * @Date: 2024-03-03 11:36:17
 * @LastEditTime: 2024-03-13 10:17:25
 * @LastEditors: lijiangdong
 * @FilePath: \srwasu-cbec-web\src\views\Login\Login.vue
 * @Description: new js file
-->

<template>
  <div class="page">
    <div class="language-switcher-container">
      <LanguageSwitcher @language-change="handleLanguageChange" />
    </div>
    <div class="content">
      <!-- 标题 -->
      <div class="title-container">
          <h1 class="nowrap-title">{{ translations[currentLocale].title1 }}</h1>
          <h1>{{ translations[currentLocale].title2 }}</h1>
      </div>

      <!-- 登录表单区域 -->
      <div class="login-container">
        <LoginForm class="login-form" :current-locale="currentLocale" />
      </div>
    </div>
  </div>
  <Footer v-if="footer" />
</template>

<script lang="ts" setup>
import { ref, computed, onMounted } from 'vue'
import { useI18n } from 'vue-i18n'
import { useRoute } from 'vue-router'
import { useAppStore } from '@/store/modules/app'
import { LanguageSwitcher } from './components'
const appStore = useAppStore()

import { useDesign } from '@/hooks/web/useDesign'

import { LoginForm } from './components'

import { Footer } from '@/layout/components/Footer'

defineOptions({ name: 'Login' })

const footer = computed(() => appStore.getFooter)

const { t } = useI18n()
const { getPrefixCls } = useDesign()
const prefixCls = getPrefixCls('login')

const route = useRoute()

// 获取URL参数中的locale，如果没有则使用localStorage中的值，最后默认为'zh'
const getInitialLocale = () => {
  const urlLocale = route.query.locale
  if (urlLocale && typeof urlLocale === 'string') {
    return urlLocale
  }
  return localStorage.getItem('locale') || 'zh'
}

// 当前语言状态
const currentLocale = ref(getInitialLocale())

// 处理语言变化
const handleLanguageChange = (newLocale: string) => {
  currentLocale.value = newLocale
}



const translations = {
  zh: {
    title1: '2025面向东盟"AI+跨境电商"',
    title2: '创新应用大赛',

  },
  en: {
    title1: "2025 ASEAN-Oriented \"AI+Cross-border E-commerce\"",
    title2: "Innovation Application Competition",

  },
  vi: {
    title1: "hướng tới ASEAN năm 2025 “AI+thương mại điển tử quốc tế”",
    title2: "cuộc thi sáng tạo ứng dụng",

  },
  th: {
    title1:  "2025 มุ่งสู่อาเซียน \"AI + อีคอมเมิร์ซข้ามพรมแดน\"",
    title2: "การประกวดนวัตกรรมแอปพลิเคชัน",
  },
  ms: {
    title1: "Pertandingan Aplikasi Inovatif “AI + E-Dagang Rentas Sempadan” ASEAN 2025",
    title2: "yang Menyasarkan Pasaran ASEAN",
  }
}

// 组件挂载时，如果URL中有locale参数，更新localStorage
onMounted(() => {
  const urlLocale = route.query.locale
  if (urlLocale && typeof urlLocale === 'string') {
    localStorage.setItem('locale', urlLocale)
  }
})
</script>

<style lang="scss" scoped>
.page {
  position: relative;
  height: 100vh;
  min-height: 730px;
  background: url("@/assets/imgs/ai-login-bg.png") no-repeat center center;
  background-size: 100% 100%;
  box-sizing: border-box;
  display: flex;
  align-items: center;
  justify-content: center;

  .language-switcher-container {
    position: fixed;
    top: 15px;
    right: 100px;
    z-index: 100;
    display: flex;
    align-items: center;
    gap: 16px;
  }

  .content {
    width: 100%;
    max-width: 1200px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    padding: 0 20px;
    box-sizing: border-box;

    .title-container {
      text-align: center;
      margin-bottom: 100px;

      h1 {
        margin: 0;
        font-size: 3.25rem;
        font-weight: 600;
        line-height: 1.3;
        letter-spacing: 2px;
      }

      .nowrap-title {
        white-space: nowrap;
      }
    }


    .login-container {
      display: flex;
      justify-content: center;
      align-items: center;
      width: 100%;
      max-width: 500px;

      .login-form {
        width: 100%;
        background: #fff;
        border-radius: 20px;
        box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
        backdrop-filter: blur(10px);
        border: 1px solid rgba(255, 255, 255, 0.2);
      }
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .page {
    .content {
      .title-section {
        .main-title {
          font-size: 32px;
          letter-spacing: 1px;
        }
      }

      .login-container {
        max-width: 90%;
      }
    }
  }
}

@media (max-width: 480px) {
  .page {
    .content {
      .title-section {
        .main-title {
          font-size: 24px;
        }
      }
    }
  }
}
</style>
